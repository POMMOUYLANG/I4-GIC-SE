package edu.itc.library.domain;

public record Email(String address) {
    public Email {
        if (address == null || !address.matches("^[^@\\s]+@[^@\\s]+$")) {
            throw new IllegalArgumentException("invalid e-mail: " + address);
        }
    }
}
