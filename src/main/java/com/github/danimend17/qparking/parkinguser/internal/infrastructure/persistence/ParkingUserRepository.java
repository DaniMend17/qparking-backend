package com.github.danimend17.qparking.parkinguser.internal.infrastructure.persistence;

import com.github.danimend17.qparking.parkinguser.internal.domain.ParkingUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingUserRepository extends JpaRepository<ParkingUser, Long> {

    boolean existsByUserIdAndParkingId(Long userId, Long parkingId);

}
