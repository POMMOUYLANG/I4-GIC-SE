package edu.itc.library.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Entity
public class Loan {
    @Id
    private UUID id;

    @ManyToOne(optional = false)
    private Member member;

    @ManyToOne(optional = false)
    private Copy copy;

    @ManyToOne
    private Librarian issuedBy;

    private LocalDate borrowedOn;
    private LocalDate dueOn;
    private LocalDate returnedOn;

    protected Loan() {}

    Loan(UUID id, Member member, Copy copy, LocalDate borrowedOn, LocalDate dueOn) {
        this.id = id;
        this.member = member;
        this.copy = copy;
        this.borrowedOn = borrowedOn;
        this.dueOn = dueOn;
    }

    public boolean isOverdue(LocalDate today) {
        return returnedOn == null && today.isAfter(dueOn);
    }

    public long daysLate(LocalDate today) {
        return ChronoUnit.DAYS.between(dueOn, today);
    }

    public void close(LocalDate today) {
        returnedOn = today;
        copy.markAvailable();
    }

    public UUID id() { return id; }
    public Member member() { return member; }
    public Copy copy() { return copy; }
    public LocalDate borrowedOn() { return borrowedOn; }
    public LocalDate dueOn() { return dueOn; }
    public LocalDate returnedOn() { return returnedOn; }
}
