package com.github.danimend17.qparking.parkingrole.internal.specialuser;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingUserRepository extends JpaRepository<ParkingUser, Long> {

    boolean existsByUserIdAndParkingId(Long userId, Long parkingId);

}
