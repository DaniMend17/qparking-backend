package com.github.danimend17.qparking.parkingtransaction.internal;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingTransactionRepository extends JpaRepository<ParkingTransaction, Long> {
}
