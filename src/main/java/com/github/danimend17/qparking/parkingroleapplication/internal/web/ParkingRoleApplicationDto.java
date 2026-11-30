package com.github.danimend17.qparking.parkingroleapplication.internal.web;

import com.github.danimend17.qparking.parkingroleapplication.internal.domain.RoleApplicationStatus;

public record ParkingRoleApplicationDto(
        Long applicationId,
        String username,
        String phoneNumber,
        String parkingRoleName,
        RoleApplicationStatus applicationStatus
) {
}
