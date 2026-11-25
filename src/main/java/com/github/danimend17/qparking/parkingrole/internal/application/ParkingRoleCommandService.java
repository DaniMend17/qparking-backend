package com.github.danimend17.qparking.parkingrole.internal.application;

import com.github.danimend17.qparking.parkingrole.ParkingRoleDto;
import com.github.danimend17.qparking.parkingrole.internal.web.ParkingRoleRequest;

public interface ParkingRoleCommandService {

    ParkingRoleDto createParkingRole(ParkingRoleRequest request);

    ParkingRoleDto updateParkingRole(Long parkingRoleId, ParkingRoleRequest request);

    void deleteParkingRole(Long parkingRoleId);

}
