package com.github.danimend17.qparking.parkingrole;

import com.github.danimend17.qparking.shared.models.PageResult;

import java.util.Collection;
import java.util.List;

public interface ParkingRoleQueryService {

    PageResult<ParkingRoleDto> getAllParkingRoles(int pageNumber);

    ParkingRoleDto getParkingRoleById(Long parkingRoleId);

    PageResult<ParkingRoleDto> getParkingRolesByParkingId(Long parkingId, int pageNumber);

    PageResult<ParkingRoleDto> getUserParkingRoles(int pageNumber);

    PageResult<String> getRoleNamesByParkingId(Long parkingId, int pageNumber);

    ParkingRoleDto getParkingRoleByName(Long parkingId, String roleName);

    List<ParkingRoleSummaryDto> getAllParkingRoleNamesWithIds(Collection<Long> parkingRoleIds);

}
