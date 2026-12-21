package edu.itc.library.domain;

import java.util.Optional;

public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findFirstWaitingFor(String barcode);
}
