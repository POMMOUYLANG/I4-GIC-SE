package edu.itc.library.repository;

import edu.itc.library.domain.Reservation;
import edu.itc.library.domain.ReservationRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JpaReservationRepository extends JpaRepository<Reservation, UUID>, ReservationRepository {
    @Query("""
           select r from Reservation r join r.book b join b.copies c
           where c.barcode = :barcode
             and r.status = edu.itc.library.domain.ReservationStatus.WAITING
           order by r.placedAt""")
    List<Reservation> waitingFor(@Param("barcode") String barcode, Pageable page);

    @Override
    default Optional<Reservation> findFirstWaitingFor(String barcode) {
        return waitingFor(barcode, PageRequest.of(0, 1)).stream().findFirst();
    }
}
