package com.github.danimend17.qparking.parkingaccess.internal.infrastructure.persistence;

import com.github.danimend17.qparking.parkingaccess.internal.domain.ActiveEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActiveEntryRepository extends JpaRepository<ActiveEntry, Long> {

    boolean existsByUserIdAndParkingId(Long userId, Long parkingId);

    Optional<ActiveEntry> findByUserIdAndParkingId(Long userId, Long parkingId);


}
