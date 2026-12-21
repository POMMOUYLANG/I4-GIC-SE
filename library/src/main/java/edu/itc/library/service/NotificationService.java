package edu.itc.library.service;

import edu.itc.library.domain.*;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final List<NotificationChannel> channels;
    private final ReservationRepository reservations;

    public NotificationService(List<NotificationChannel> channels, ReservationRepository reservations) {
        if (channels.isEmpty()) {
            throw new IllegalStateException("at least one NotificationChannel required");
        }
        this.channels = List.copyOf(channels);
        this.reservations = reservations;
    }

    public void notify(Member to, Notification notification) {
        channels.stream()
                .filter(c -> c.supports(to.preference()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("no channel for " + to.preference()))
                .send(to, notification);
    }

    public void notifyNextReservation(Copy returned) {
        reservations.findFirstWaitingFor(returned.barcode()).ifPresent(r -> {
            r.markNotified();
            notify(r.holder(), new Notification(
                    "Your reservation is ready",
                    "Copy " + returned.barcode() + " is waiting for you at the desk."));
        });
    }
}
