package edu.itc.library.imports;

import java.math.BigDecimal;

public class RecordParser {
    public Record parse(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 3) {
            throw new InvalidRecordException("expected 3 columns");
        }
        String isbn = parts[0].trim();
        String title = parts[1].trim();
        BigDecimal price;
        try {
            price = new BigDecimal(parts[2].trim());
        } catch (NumberFormatException e) {
            throw new InvalidRecordException("invalid price");
        }
        return new Record(isbn, title, price);
    }
}
