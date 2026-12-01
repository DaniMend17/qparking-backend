package com.github.danimend17.qparking.parkingaccess.internal.domain;

public class DuplicateActiveParkingEntryException extends RuntimeException {
    public DuplicateActiveParkingEntryException(Long userId, Long parkingId) {
        super("User with id: " + userId + " already has an active entry in parking: " + parkingId);
    }
}
