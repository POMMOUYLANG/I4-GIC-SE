package edu.itc.library.reservation;

import edu.itc.library.loan.Copy;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.Instant;

@Entity
public class Reservation {
    @Id @GeneratedValue private Long id;
    @ManyToOne private Copy copy;
    private Instant expiresAt;

    protected Reservation() { }

    public Reservation(Copy copy) {
        this.copy = copy;
    }

    public Long getId() { return id; }
    public Copy getCopy() { return copy; }
    public Instant getExpiresAt() { return expiresAt; }
}
