package com.github.rlimapro.jwtspringsecurity.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponse;

import java.net.URI;
import java.time.OffsetDateTime;

public class EmailAlreadyExistsException extends RuntimeException implements ErrorResponse {

    public EmailAlreadyExistsException(String message) { super(message); }

    @Override
    public HttpStatusCode getStatusCode() {
        return HttpStatus.BAD_REQUEST;
    }

    @Override
    public ProblemDetail getBody() {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(getStatusCode(), getMessage());
        problemDetail.setType(URI.create("/api/v1/errors/email-already-exists"));
        problemDetail.setTitle("Email Already Exists");
        problemDetail.setProperty("timestamp", OffsetDateTime.now());
        return problemDetail;
    }
}
