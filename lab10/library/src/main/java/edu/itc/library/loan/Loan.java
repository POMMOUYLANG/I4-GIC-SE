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
    private LocalDate dueDate;

    protected Loan() { }

    public Loan(Member member, LocalDate dueDate) {
        this.member = member;
        this.dueDate = dueDate;
    }

    public Long getId() { return id; }
    public Member getMember() { return member; }
    public LocalDate getDueDate() { return dueDate; }
}
