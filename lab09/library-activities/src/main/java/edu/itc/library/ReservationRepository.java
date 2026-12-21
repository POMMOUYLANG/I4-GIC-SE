package edu.itc.library;

import java.util.Optional;

public interface ReservationRepository {
    Optional<Reservation> oldestFor(String bookTitle);
}
