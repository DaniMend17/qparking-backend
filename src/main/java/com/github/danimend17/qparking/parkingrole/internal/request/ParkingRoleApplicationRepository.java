package com.github.danimend17.qparking.parkingrole.internal.request;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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


}
