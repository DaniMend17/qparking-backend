package com.github.danimend17.qparking;

import com.github.danimend17.qparking.accessqrcode.AccessQrCodeNotFoundException;
import com.github.danimend17.qparking.accessreader.ReaderNotFoundException;
import com.github.danimend17.qparking.parking.ParkingNotFoundException;
import com.github.danimend17.qparking.parking.ParkingNotFoundForUserException;
import com.github.danimend17.qparking.parkingrole.ParkingRoleNotFoundException;
import com.github.danimend17.qparking.qrcode.QrCodeGeneratorException;
import com.github.danimend17.qparking.role.RoleNameNotFoundException;
import com.github.danimend17.qparking.role.RoleNotFoundException;
import com.github.danimend17.qparking.user.InsufficientUserCreditException;
import com.github.danimend17.qparking.user.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ProblemDetail userNotFoundHandler(UserNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("User not founded");
        return problemDetail;
    }

    @ExceptionHandler(InsufficientUserCreditException.class)
    public ProblemDetail insufficientUserCreditHandler(InsufficientUserCreditException e) {
        final ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(HttpStatus.PAYMENT_REQUIRED, e.getMessage());
        problemDetail.setTitle("Insufficient user credit error");
        return problemDetail;
    }

    @ExceptionHandler(ParkingNotFoundException.class)
    public ProblemDetail parkingNotFoundHandler(ParkingNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Parking not founded");
        return problemDetail;
    }

    @ExceptionHandler(ParkingNotFoundForUserException.class)
    public ProblemDetail parkingNotFoundForUserHandler(ParkingNotFoundForUserException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Parking not found for user error");
        return problemDetail;
    }

    @ExceptionHandler(RoleNotFoundException.class)
    public ProblemDetail roleNotFoundHandler(RoleNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Role not found error");
        return problemDetail;
    }

    @ExceptionHandler(RoleNameNotFoundException.class)
    public ProblemDetail roleNameNotFoundHandler(RoleNameNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Role name not found error");
        return problemDetail;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail validationHandler(MethodArgumentNotValidException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_CONTENT);
        problemDetail.setTitle("Request fields validation error");

        List<String> errors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();
        problemDetail.setProperty("errors", errors);
        return problemDetail;
    }

    @ExceptionHandler(ParkingRoleNotFoundException.class)
    public ProblemDetail parkingRoleNotFoundHandler(ParkingRoleNotFoundException e) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Parking role not found error");
        return problemDetail;
    }

    @ExceptionHandler(ReaderNotFoundException.class)
    public ProblemDetail readerNotFoundHandler(ReaderNotFoundException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Reader not found error");
        return problemDetail;
    }

    @ExceptionHandler(QrCodeGeneratorException.class)
    public ProblemDetail qrCodeGeneratorHandler(QrCodeGeneratorException e) {
        final ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        problemDetail.setTitle("Qr code generator error");
        return problemDetail;
    }

    @ExceptionHandler(AccessQrCodeNotFoundException.class)
    public ProblemDetail accessQrCodeNotFoundHandler(AccessQrCodeNotFoundException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problemDetail.setTitle("Access QR code not found error");
        return problemDetail;
    }


}
