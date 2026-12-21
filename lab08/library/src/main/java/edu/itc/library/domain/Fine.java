package edu.itc.library.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Fine {
    @Id
    private UUID id;

    @OneToOne(optional = false)
    @JoinColumn(unique = true)
    private Loan loan;

    @Embedded
    private Money amount;
    private LocalDate issuedOn;
    private boolean paid;

    protected Fine() {}

    public Fine(UUID id, Loan loan, Money amount, LocalDate issuedOn) {
        this.id = id;
        this.loan = loan;
        this.amount = amount;
        this.issuedOn = issuedOn;
    }

    public void markPaid() {
        paid = true;
    }

    public UUID id() { return id; }
    public Loan loan() { return loan; }
    public Money amount() { return amount; }
    public LocalDate issuedOn() { return issuedOn; }
    public boolean paid() { return paid; }
}
