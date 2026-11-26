package com.github.danimend17.qparking.parkingrole.internal.request;

public record AssignUserParkingRoleEvent(
        Long userId,
        Long parkingId,
        Long parkingRoleId
) {
}
