package com.github.danimend17.qparking.parkingrole.internal.request;

public record ParkingRoleApplicationRequest(
        String parkingName,
        String phoneNumber,
        String roleName
) {
}
