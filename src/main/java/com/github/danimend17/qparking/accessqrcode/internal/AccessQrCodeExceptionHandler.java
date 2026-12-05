package com.github.danimend17.qparking.accessqrcode.internal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = AccessQrCodeController.class)
public class AccessQrCodeExceptionHandler {

    @ExceptionHandler(DuplicateAccessQrCodeException.class)
    public ProblemDetail duplicatedReaderNameHandler(DuplicateAccessQrCodeException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problemDetail.setTitle("Duplicate access qr code error");
        return problemDetail;
    }


}
