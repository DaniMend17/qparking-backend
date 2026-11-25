package com.github.danimend17.qparking.parkingaccess.internal;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ActiveEntryRepository extends JpaRepository<ActiveEntry, Long> {
}
