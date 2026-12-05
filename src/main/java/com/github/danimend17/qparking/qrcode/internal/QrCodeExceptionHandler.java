package com.github.danimend17.qparking.qrcode.internal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = QrCodeController.class)
public class QrCodeExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGeneral(Exception e) {
        final ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error");
        problemDetail.setTitle("Internal error");
        return problemDetail;
    }

}
