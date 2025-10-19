package com.competition.platform.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(DataIntegrityViolationException ex, WebRequest request) {
        // We could make this check more specific, but for our case, this is sufficient.
        String errorMessage = "Username or Email already exists.";

        ErrorResponse errorResponse = new ErrorResponse(errorMessage);

        // Return a 400 Bad Request status code, which is more appropriate than 500.
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}