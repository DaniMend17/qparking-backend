package com.github.danimend17.qparking.parkingrole.internal.specialuser;


public interface UserParkingRoleService {

    void assignUserParkingRole(Long userId, Long parkingId, Long parkingRoleId);

    boolean hasAParkingRole(Long userId, Long parkingId);

}
