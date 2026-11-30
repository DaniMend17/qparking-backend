package com.github.danimend17.qparking.parkinguser;


public interface ParkingUserService {

    void assignUserParkingRole(Long userId, Long parkingId, Long parkingRoleId);

    boolean hasAParkingRole(Long userId, Long parkingId);



}
