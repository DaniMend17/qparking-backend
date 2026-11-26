package com.github.danimend17.qparking.parkingrole.internal.specialuser;


public interface UserParkingRoleService {

    void assignUserParkingRole(ParkingUser parkingUser);

    boolean hasAParkingRole(Long userId, Long parkingId);

}
