package edu.itc.library.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Book {
    @Id
    private String isbn;
    private String title;

    @ElementCollection
    private List<String> authors = new ArrayList<>();

    private int publishedYear;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "book_isbn", nullable = false)
    private List<Copy> copies = new ArrayList<>();

    protected Book() {}

    public Book(String isbn, String title) {
        this.isbn = new Isbn(isbn).value();
        this.title = title;
    }

    public Copy addCopy(String barcode, String shelf) {
        Copy c = new Copy(barcode, shelf);
        copies.add(c);
        return c;
    }

    public List<Copy> copies() {
        return List.copyOf(copies);
    }

    public long availableCopies() {
        return copies.stream().filter(c -> c.status() == CopyStatus.AVAILABLE).count();
    }

    public String isbn() { return isbn; }
    public String title() { return title; }
    public int publishedYear() { return publishedYear; }
}
