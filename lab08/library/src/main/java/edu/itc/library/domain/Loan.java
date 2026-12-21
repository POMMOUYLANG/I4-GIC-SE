package edu.itc.library.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private final Member member;
    private final Copy copy;
    private final LocalDate borrowedOn;
    private final LocalDate dueOn;
    private LocalDate returnedOn;

    public Loan(Member member, Copy copy, LocalDate borrowedOn, LocalDate dueOn) {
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

    public Member member() {
        return member;
    }

    public Copy copy() {
        return copy;
    }

    public LocalDate borrowedOn() {
        return borrowedOn;
    }

    public LocalDate dueOn() {
        return dueOn;
    }

    public LocalDate returnedOn() {
        return returnedOn;
    }
}
