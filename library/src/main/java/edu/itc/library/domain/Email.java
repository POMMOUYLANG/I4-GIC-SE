package edu.itc.library.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public record Email(String address) {
    public Email {
        if (address == null || !address.matches("^[^@\\s]+@[^@\\s]+$")) {
            throw new IllegalArgumentException("invalid e-mail: " + address);
        }
    }
}
