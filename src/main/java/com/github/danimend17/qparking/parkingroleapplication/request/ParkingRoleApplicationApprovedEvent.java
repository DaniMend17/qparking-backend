package com.github.danimend17.qparking.parkingroleapplication.request;

public record ParkingRoleApplicationApprovedEvent(
        Long userId,
        Long parkingId,
        Long parkingRoleId
) {
}
