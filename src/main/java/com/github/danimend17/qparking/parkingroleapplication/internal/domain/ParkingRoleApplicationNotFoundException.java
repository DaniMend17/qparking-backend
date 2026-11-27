package com.github.danimend17.qparking.parkingroleapplication.internal.domain;

public class ParkingRoleApplicationNotFoundException extends RuntimeException {
    public ParkingRoleApplicationNotFoundException() {
        super("Role application not found");
    }
}
