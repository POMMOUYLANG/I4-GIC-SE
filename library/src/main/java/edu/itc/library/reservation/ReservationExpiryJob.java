package edu.itc.library.reservation;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

@Component
public class ReservationExpiryJob {
    private final ReservationRepository reservations;
    private final ReservationService service;
    private final Clock clock;

    public ReservationExpiryJob(ReservationRepository reservations,
                                ReservationService service,
                                Clock clock) {
        this.reservations = reservations;
        this.service = service;
        this.clock = clock;
    }

    @Scheduled(fixedDelay = 60_000)
    public void expireOverdue() {
        Instant cutoff = Instant.now(clock).minus(Duration.ofHours(48));
        for (Reservation r : reservations.findNotifiedBefore(cutoff)) {
            service.expire(r.getId());
        }
    }
}
