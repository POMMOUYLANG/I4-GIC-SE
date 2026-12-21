package edu.itc.library.domain;

import java.util.Optional;
import java.util.UUID;

public interface FineRepository {
    Optional<Fine> findById(UUID id);
    Fine save(Fine fine);
}
