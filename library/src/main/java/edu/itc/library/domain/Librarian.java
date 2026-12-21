package edu.itc.library.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Librarian {
    @Id
    private String badgeNo;
    private String name;

    protected Librarian() {}

    public Librarian(String badgeNo, String name) {
        this.badgeNo = badgeNo;
        this.name = name;
    }

    public String badgeNo() { return badgeNo; }
    public String name() { return name; }
}
