package com.github.danimend17.qparking.parkingrole.internal.infrastructure.persistence;

import com.github.danimend17.qparking.parkingrole.ParkingRoleSummaryDto;
import com.github.danimend17.qparking.parkingrole.internal.domain.ParkingRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ParkingRoleRepository extends JpaRepository<ParkingRole, Long> {

    @Query("""
             SELECT COUNT(pr) > 0 FROM ParkingRole pr \s
                                     WHERE pr.parkingId = :parkingId AND pr.roleName = :roleName
            """)
    boolean roleNameExistsInParking(@Param("roleName") String roleName, @Param("parkingId") Long parkingId);

    Page<ParkingRole> findAllByParkingId(Long parkingId, Pageable pageable);

    @Query("""
            SELECT pr.roleName FROM ParkingRole pr
                         WHERE pr.parkingId = :parkingId
            """)
    Page<String> findAllRoleNamesByParkingId(@Param("parkingId") Long parkingId, Pageable pageable);


    Optional<ParkingRole> findByParkingIdAndParkingRoleId(Long parkingId, Long parkingRoleId);

    Optional<ParkingRole> findByParkingIdAndRoleName(Long parkingId, String roleName);

    @Query("""
                SELECT new com.github.danimend17.qparking.parkingrole.ParkingRoleSummaryDto(
                    pr.parkingRoleId,
                    pr.roleName
                ) FROM ParkingRole pr
                WHERE pr.parkingRoleId IN :parkingRoleIds
            """)
    List<ParkingRoleSummaryDto> findAllParkingRoleNamesWithIds(Collection<Long> parkingRoleIds);

}
