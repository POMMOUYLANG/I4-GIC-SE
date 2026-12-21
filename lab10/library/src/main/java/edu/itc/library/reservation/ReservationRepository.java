package edu.itc.library.reservation;

import edu.itc.library.loan.Copy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    Optional<Reservation> findActiveByCopy(Copy copy);
}
