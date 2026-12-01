package com.github.danimend17.qparking.parkingaccess.internal.web;

import com.github.danimend17.qparking.parkingaccess.internal.domain.ActiveParkingEntryNotFoundException;
import com.github.danimend17.qparking.parkingaccess.internal.domain.DuplicateActiveParkingEntryException;
import com.github.danimend17.qparking.parkingaccess.internal.domain.InvalidParkingAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = {
        ParkingAccessController.class,
        ParkingCheckoutController.class
})
public class ParkingAccessExceptionHandler {

    @ExceptionHandler(ActiveParkingEntryNotFoundException.class)
    public ProblemDetail activeParkingEntryNotFoudHandler(ActiveParkingEntryNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Active parking entry not found error");
        return problemDetail;
    }

    @ExceptionHandler(DuplicateActiveParkingEntryException.class)
    public ProblemDetail activeParkingEntryNotFoudHandler(DuplicateActiveParkingEntryException e) {
        final ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problemDetail.setTitle("Duplicated active entry error");
        return problemDetail;
    }

    @ExceptionHandler(InvalidParkingAccessException.class)
    public ProblemDetail invalidParkingAccessHandler(InvalidParkingAccessException e) {
        final ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problemDetail.setTitle("Invalid parking operation error");
        return problemDetail;
    }

}
