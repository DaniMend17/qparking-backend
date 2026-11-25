package com.github.danimend17.qparking.parkingrole.internal.request;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ParkingRoleApplicationExceptionHandler {

    @ExceptionHandler(DuplicatedParkingRoleApplicationException.class)
    public ProblemDetail duplicatedApplicationRoleHandler(DuplicatedParkingRoleApplicationException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "The user already has a pending application for this parking role");
        problemDetail.setTitle("Duplicated role application error");
        return problemDetail;
    }

    @ExceptionHandler(InvalidParkingRoleAssignment.class)
    public ProblemDetail invalidParkingRoleAssignmentHandler(InvalidParkingRoleAssignment e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "The user already has a role assign in parking");
        problemDetail.setTitle("Duplicated role application error");
        return problemDetail;
    }

}
