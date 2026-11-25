package com.github.danimend17.qparking.parkingrole.internal.request;

public class DuplicatedParkingRoleApplicationException extends RuntimeException {
    public DuplicatedParkingRoleApplicationException() {
        super("The user already has a pending application for this parking role");
    }
}
