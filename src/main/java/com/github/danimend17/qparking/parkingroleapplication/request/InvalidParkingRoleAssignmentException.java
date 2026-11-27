package com.github.danimend17.qparking.parkingroleapplication.request;

public class InvalidParkingRoleAssignmentException extends RuntimeException {
    public InvalidParkingRoleAssignmentException() {
        super("The user already has a role assign in parking");
    }
}
