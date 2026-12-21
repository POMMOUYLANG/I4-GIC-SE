package edu.itc.library.reservation;

import edu.itc.library.loan.Copy;
import edu.itc.library.loan.CopyStatus;
import edu.itc.library.notification.NotificationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationExpiryJobTest {
    @Mock ReservationRepository reservations;
    @Mock NotificationService notifications;
    Clock clock = Clock.fixed(Instant.parse("2026-09-28T10:00:00Z"), ZoneOffset.UTC);

    @Test
    void expiresReservationOlderThan48hAndNotifiesNext() {
        var copy = new Copy("C-100", CopyStatus.ON_HOLD);
        var old  = Reservation.notified(1L, copy, Instant.parse("2026-09-26T09:00:00Z"));
        var next = Reservation.waiting(2L, copy);
        when(reservations.findNotifiedBefore(Instant.parse("2026-09-26T10:00:00Z"))).thenReturn(List.of(old));
        when(reservations.findById(1L)).thenReturn(Optional.of(old));
        when(reservations.findNextWaiting(copy)).thenReturn(Optional.of(next));

        var service = new ReservationService(reservations, notifications, clock);
        new ReservationExpiryJob(reservations, service, clock).expireOverdue();

        assertThat(old.getStatus()).isEqualTo(ReservationStatus.EXPIRED);
        verify(notifications).notifyAvailable(next);
    }
}
