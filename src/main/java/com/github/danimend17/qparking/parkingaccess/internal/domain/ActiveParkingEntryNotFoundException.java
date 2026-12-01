package com.github.danimend17.qparking.parkingaccess.internal.domain;

public class ActiveParkingEntryNotFoundException extends RuntimeException {
    public ActiveParkingEntryNotFoundException(Long userId, Long parkingId) {
        super("User with id: " + userId + " does not have an active entry in parking with id: " + parkingId);
    }
}
