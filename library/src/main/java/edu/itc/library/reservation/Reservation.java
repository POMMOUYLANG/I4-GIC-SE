package edu.itc.library.reservation;

import edu.itc.library.loan.Copy;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.Instant;

@Entity
public class Reservation {
    @Id @GeneratedValue private Long id;
    @ManyToOne private Copy copy;
    @Enumerated(EnumType.STRING) private ReservationStatus status = ReservationStatus.WAITING;
    private Instant expiresAt;

    protected Reservation() { }

    public Reservation(Copy copy) {
        this.copy = copy;
    }

    public static Reservation notified(Long id, Copy copy, Instant expiresAt) {
        var r = new Reservation(copy);
        r.id = id;
        r.status = ReservationStatus.NOTIFIED;
        r.expiresAt = expiresAt;
        return r;
    }

    public static Reservation waiting(Long id, Copy copy) {
        var r = new Reservation(copy);
        r.id = id;
        r.status = ReservationStatus.WAITING;
        return r;
    }

    public void markNotified(Instant expiresAt) {
        this.status = ReservationStatus.NOTIFIED;
        this.expiresAt = expiresAt;
    }

    public void expire() {
        this.status = ReservationStatus.EXPIRED;
    }

    public Long getId() { return id; }
    public Copy getCopy() { return copy; }
    public ReservationStatus getStatus() { return status; }
    public Instant getExpiresAt() { return expiresAt; }
}
