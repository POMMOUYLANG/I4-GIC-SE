package edu.itc.library.imports;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class BookImporter {
    private final BookRepository books;
    private final RecordParser parser;

    public BookImporter(BookRepository books, RecordParser parser) {
        this.books = books;
        this.parser = parser;
    }

    public ImportSummary importFrom(Path csv, BooleanSupplier cancelled) throws IOException {
        int imported = 0, skipped = 0;
        List<String> errors = new ArrayList<>();
        List<String> lines = Files.readAllLines(csv);               // Open CSV file -> File
        books.beginBatch();
        for (int i = 1; i < lines.size(); i++) {                    // «iterative» for each row (skip header)
            if (cancelled.getAsBoolean()) {                         // accept event: Cancel import
                books.rollbackBatch();                              // Roll back current batch
                return new ImportSummary(imported, skipped, List.copyOf(errors)); // flow final
            }
            try {
                Record rec = parser.parse(lines.get(i));            // Parse row -> Record
                rec.validate();                                     // Validate record
                Book book = rec.toBook();                           // Create book -> Book
                books.save(book);                                   // Save book
                imported++;
            } catch (InvalidRecordException e) {                    // exception handler
                skipped++;                                          // Record error and skip row
                errors.add("row " + i + ": " + e.getMessage());
            }
        }
        books.commitBatch();
        return new ImportSummary(imported, skipped, List.copyOf(errors)); // Write import summary
    }
}
