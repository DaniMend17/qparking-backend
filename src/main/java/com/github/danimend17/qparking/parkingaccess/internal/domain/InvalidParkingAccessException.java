package com.github.danimend17.qparking.parkingaccess.internal.domain;

public class InvalidParkingAccessException extends RuntimeException {
    public InvalidParkingAccessException(String message) {
        super(message);
    }
}
