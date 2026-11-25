package com.github.danimend17.qparking.parkingrole.internal.request;

public class ParkingRoleApplicationNotFoundException extends RuntimeException {
    public ParkingRoleApplicationNotFoundException() {
        super("Role application not found");
    }
}
