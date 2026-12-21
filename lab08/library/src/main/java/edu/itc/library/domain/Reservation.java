package edu.itc.library.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Reservation {
    @Id
    private UUID id;

    @ManyToOne(optional = false)
    private Book book;

    @ManyToOne(optional = false)
    private Member holder;

    private Instant placedAt;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status = ReservationStatus.WAITING;

    protected Reservation() {}

    public Reservation(UUID id, Book book, Member holder, Instant placedAt) {
        this.id = id;
        this.book = book;
        this.holder = holder;
        this.placedAt = placedAt;
    }

    public void markNotified() {
        this.status = ReservationStatus.NOTIFIED;
    }

    public UUID id() { return id; }
    public Book book() { return book; }
    public Member holder() { return holder; }
    public Instant placedAt() { return placedAt; }
    public ReservationStatus status() { return status; }
}
