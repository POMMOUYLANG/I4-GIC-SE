package edu.itc.library.loan;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class Loan {
    @Id @GeneratedValue private Long id;
    @ManyToOne private Member member;
    @ManyToOne private Copy copy;
    private LocalDate dueDate;

    protected Loan() { }

    public Loan(Member member, Copy copy, LocalDate dueDate) {
        this.member = member;
        this.copy = copy;
        this.dueDate = dueDate;
    }

    public Long getId() { return id; }
    public Member getMember() { return member; }
    public Copy getCopy() { return copy; }
    public LocalDate getDueDate() { return dueDate; }
}
