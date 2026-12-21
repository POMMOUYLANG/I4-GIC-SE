package edu.itc.library.repository;

import edu.itc.library.domain.Fine;
import edu.itc.library.domain.FineRepository;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFineRepository extends JpaRepository<Fine, UUID>, FineRepository {
}
