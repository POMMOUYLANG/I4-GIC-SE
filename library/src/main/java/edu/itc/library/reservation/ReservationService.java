package edu.itc.library.reservation;

import edu.itc.library.notification.NotificationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

@Service
public class ReservationService {
    private final ReservationRepository reservations;
    private final NotificationService notifications;
    private final Clock clock;

    public ReservationService(ReservationRepository reservations,
                              NotificationService notifications,
                              Clock clock) {
        this.reservations = reservations;
        this.notifications = notifications;
        this.clock = clock;
    }

    @Transactional
    public void expire(Long id) {
        Reservation r = reservations.findById(id).orElseThrow();
        r.expire();
        reservations.findNextWaiting(r.getCopy()).ifPresent(next -> {
            next.markNotified(Instant.now(clock).plus(Duration.ofHours(48)));
            notifications.notifyAvailable(next);
        });
    }
}
