package edu.itc.library.reservation;

import edu.itc.library.loan.Copy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    Optional<Reservation> findActiveByCopy(Copy copy);

    @Query("select r from Reservation r where r.copy = :copy and r.status = 'WAITING' order by r.id asc")
    Optional<Reservation> findNextWaiting(@Param("copy") Copy copy);

    @Query("select r from Reservation r where r.status = 'NOTIFIED' and r.expiresAt < :cutoff")
    List<Reservation> findNotifiedBefore(@Param("cutoff") Instant cutoff);
}
