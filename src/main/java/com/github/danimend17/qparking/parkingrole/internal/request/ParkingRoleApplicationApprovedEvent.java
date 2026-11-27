package com.github.danimend17.qparking.parkingrole.internal.request;

public record ParkingRoleApplicationApprovedEvent(
        Long userId,
        Long parkingId,
        Long parkingRoleId
) {
}
