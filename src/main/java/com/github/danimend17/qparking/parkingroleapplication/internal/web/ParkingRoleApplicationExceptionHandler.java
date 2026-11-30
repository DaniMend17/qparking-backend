package com.github.danimend17.qparking.parkingroleapplication.internal.web;

import com.github.danimend17.qparking.parkingroleapplication.internal.domain.DuplicatedParkingRoleApplicationException;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.InvalidParkingRoleAssignmentException;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.ParkingRoleApplicationNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = ParkingRoleApplicationController.class)
public class ParkingRoleApplicationExceptionHandler {

    @ExceptionHandler(DuplicatedParkingRoleApplicationException.class)
    public ProblemDetail duplicatedApplicationRoleHandler(DuplicatedParkingRoleApplicationException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                e.getMessage());
        problemDetail.setTitle("Duplicated role application error");
        return problemDetail;
    }

    @ExceptionHandler(InvalidParkingRoleAssignmentException.class)
    public ProblemDetail invalidParkingRoleAssignmentHandler(InvalidParkingRoleAssignmentException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                e.getMessage());
        problemDetail.setTitle("Duplicated role application error");
        return problemDetail;
    }

    @ExceptionHandler(ParkingRoleApplicationNotFoundException.class)
    public ProblemDetail parkingRoleApplicationNotFoundHandler(ParkingRoleApplicationNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                e.getMessage());
        problemDetail.setTitle("Parking role application not found error");
        return problemDetail;
    }

}
