package com.github.danimend17.qparking.parkingroleapplication;

public record ParkingRoleApplicationApprovedEvent(
        Long userId,
        Long parkingId,
        Long parkingRoleId
) {
}
