package com.github.danimend17.qparking.accessreader.internal.web;

import com.github.danimend17.qparking.accessreader.internal.domain.DuplicatedReaderNameException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = AccessReaderController.class)
public class AccessReaderExceptionHandler {

    @ExceptionHandler(DuplicatedReaderNameException.class)
    public ProblemDetail duplicatedReaderNameHandler(DuplicatedReaderNameException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problemDetail.setTitle("Duplicated reader name error");
        return problemDetail;
    }

}
