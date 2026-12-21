package edu.itc.library.imports;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.*;

class BookImporterTest {
    private final Path csv = Path.of("src/test/resources/books.csv");

    @Test
    void importsValidRowsAndSkipsInvalidOnes() throws Exception {
        var repo = new InMemoryBookRepository();
        var importer = new BookImporter(repo, new RecordParser());

        var s = importer.importFrom(csv, () -> false);

        assertEquals(new ImportSummary(8, 2, List.of("row 4: missing ISBN", "row 9: negative price")), s);
        assertTrue(repo.committed);
        assertFalse(repo.rolledBack);
    }

    @Test
    void cancelsAfterFourRows() throws Exception {
        var repo = new InMemoryBookRepository();
        var importer = new BookImporter(repo, new RecordParser());
        int[] n = {0};
        BooleanSupplier cancel = () -> ++n[0] > 4;

        var s = importer.importFrom(csv, cancel);

        assertEquals(4, s.imported());
        assertEquals(0, s.skipped());
        assertTrue(repo.rolledBack);
        assertFalse(repo.committed);
    }

    static class InMemoryBookRepository implements BookRepository {
        final List<Book> saved = new ArrayList<>();
        boolean committed;
        boolean rolledBack;

        @Override public void beginBatch() {}
        @Override public void save(Book book) { saved.add(book); }
        @Override public void commitBatch() { committed = true; }
        @Override public void rollbackBatch() { rolledBack = true; saved.clear(); }
    }
}
