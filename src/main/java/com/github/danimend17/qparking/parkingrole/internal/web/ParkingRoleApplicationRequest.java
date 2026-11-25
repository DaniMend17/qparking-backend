package com.github.danimend17.qparking.parkingrole.internal.web;

public record ParkingRoleApplicationRequest(
        Long parkingId,
        String phoneNumber,
        String roleName
) {
}
