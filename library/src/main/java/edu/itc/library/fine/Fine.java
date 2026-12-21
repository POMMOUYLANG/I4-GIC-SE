package edu.itc.library.fine;

import edu.itc.library.loan.Loan;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
public class Fine {
    @Id @GeneratedValue private Long id;
    @ManyToOne(optional = false) private Loan loan;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING) private FineStatus status = FineStatus.OPEN;
    @Column(unique = true) private String paymentRef;

    protected Fine() { }

    public Fine(Loan loan, Money amount) {
        this.loan = Objects.requireNonNull(loan);
        this.amount = amount.value();
    }

    /** Idempotent: a retried webhook with the same ref does nothing. */
    public void markPaid(String ref) {
        if (status == FineStatus.PAID) {
            if (ref.equals(paymentRef)) return;
            throw new IllegalStateException("Fine " + id + " already paid with " + paymentRef);
        }
        this.paymentRef = ref;
        this.status = FineStatus.PAID;
    }

    public Long getId() { return id; }
    public Loan getLoan() { return loan; }
    public BigDecimal getAmount() { return amount; }
    public FineStatus getStatus() { return status; }
}
