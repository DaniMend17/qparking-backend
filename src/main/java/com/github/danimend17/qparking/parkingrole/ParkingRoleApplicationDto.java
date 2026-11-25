package com.github.danimend17.qparking.parkingrole;

public record ParkingRoleApplicationDto(
        Long applicationId,
        String username,
        String phoneNumber,
        String parkingRoleName
) {
}
