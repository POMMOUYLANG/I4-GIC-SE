package edu.itc.library.domain;

public record Isbn(String value) {
    public Isbn {
        if (value == null || !value.replace("-", "").matches("\\d{9}[\\dX]|\\d{13}")) {
            throw new IllegalArgumentException("invalid ISBN: " + value);
        }
    }
}
