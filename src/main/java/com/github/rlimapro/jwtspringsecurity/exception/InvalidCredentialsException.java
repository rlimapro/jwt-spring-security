package com.github.rlimapro.jwtspringsecurity.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponse;

import java.net.URI;
import java.time.OffsetDateTime;

public class InvalidCredentialsException extends RuntimeException implements ErrorResponse {

    public InvalidCredentialsException(String message) { super(message); }

    @Override
    public HttpStatusCode getStatusCode() {
        return HttpStatus.UNAUTHORIZED;
    }

    @Override
    public ProblemDetail getBody() {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(getStatusCode(), getMessage());
        problemDetail.setType(URI.create("/api/v1/errors/invalid-credentials"));
        problemDetail.setTitle("Invalid Credentials");
        problemDetail.setProperty("timestamp", OffsetDateTime.now());
        return problemDetail;
    }
}
