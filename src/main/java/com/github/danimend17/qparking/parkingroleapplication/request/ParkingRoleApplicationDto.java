package com.github.danimend17.qparking.parkingroleapplication.request;

public record ParkingRoleApplicationDto(
        Long applicationId,
        String username,
        String phoneNumber,
        String parkingRoleName,
        RoleApplicationStatus applicationStatus
) {
}
