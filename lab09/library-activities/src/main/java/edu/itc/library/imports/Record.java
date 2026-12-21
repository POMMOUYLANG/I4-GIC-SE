package edu.itc.library.imports;

import java.math.BigDecimal;

public record Record(String isbn, String title, BigDecimal price) {
    public void validate() {
        if (isbn == null || isbn.isBlank()) {
            throw new InvalidRecordException("missing ISBN");
        }
        if (price == null || price.signum() < 0) {
            throw new InvalidRecordException("negative price");
        }
    }

    public Book toBook() {
        return new Book(isbn, title, price);
    }
}
