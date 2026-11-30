package com.github.danimend17.qparking.parkingroleapplication.internal.infrastructure.persistence;

import com.github.danimend17.qparking.parkingroleapplication.internal.domain.ParkingRoleApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ParkingRoleApplicationRepository extends JpaRepository<ParkingRoleApplication, Long> {

    @Query("""
                    SELECT COUNT(pa) > 0
                    FROM ParkingRoleApplication pa
                    WHERE pa.parkingId = :parkingId
                        AND pa.userId = :userId
                        AND pa.parkingRoleId = :parkingRoleId
                        AND pa.applicationStatus = PENDING
            """)
    boolean existsPendingApplication(
            @Param("parkingId") Long parkingId,
            @Param("userId") Long userId,
            @Param("parkingRoleId") Long parkingRoleId
    );

    @Query("""
                FROM ParkingRoleApplication p
                WHERE p.applicationId = :applicationId
                    AND p.parkingId = :parkingId
                    AND p.applicationStatus = PENDING
            """)
    Optional<ParkingRoleApplication> findPendingApplication(
            @Param("applicationId") Long applicationId,
            @Param("parkingId") Long parkingId
    );

    Page<ParkingRoleApplication> findAllByParkingId(Long parkingId, Pageable pageable);


}
