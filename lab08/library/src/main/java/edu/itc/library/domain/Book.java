package edu.itc.library.domain;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private final Isbn isbn;
    private final String title;
    private final List<Copy> copies = new ArrayList<>();

    public Book(Isbn isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    public Copy addCopy(String barcode, String shelf) {
        Copy copy = new Copy(barcode, shelf);
        copies.add(copy);
        return copy;
    }

    public Isbn isbn() {
        return isbn;
    }

    public String title() {
        return title;
    }

    public List<Copy> copies() {
        return List.copyOf(copies);
    }
}
