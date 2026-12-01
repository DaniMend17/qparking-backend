package com.github.danimend17.qparking.parkinguser;


import java.util.Optional;

public interface ParkingUserService {

    void assignUserParkingRole(Long userId, Long parkingId, Long parkingRoleId);

    boolean hasAParkingRole(Long userId, Long parkingId);

    Optional<ParkingUserSummaryDto> getParkingUserSummary(Long userId, Long parkingId);

}
