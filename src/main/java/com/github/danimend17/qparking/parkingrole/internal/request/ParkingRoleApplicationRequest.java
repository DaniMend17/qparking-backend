package com.github.danimend17.qparking.parkingrole.internal.request;

public record ParkingRoleApplicationRequest(
        Long parkingId,
        String phoneNumber,
        String roleName
) {
}
