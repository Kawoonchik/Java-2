package com.java.lingvo.integration.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalIntegrationExceptionHandler {

    public record ErrorResponse(String timestamp, int status, String error, String message) {}

    @ExceptionHandler(WorkerDataNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(WorkerDataNotFoundException ex) {
        ErrorResponse body = new ErrorResponse(
                Instant.now().toString(),
                404,
                "Not Found",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(WorkerServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleUnavailable(WorkerServiceUnavailableException ex) {
        ErrorResponse body = new ErrorResponse(
                Instant.now().toString(),
                503,
                "Service Unavailable",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
    }

    @ExceptionHandler(WorkerCircuitOpenException.class)
    public ResponseEntity<ErrorResponse> handleCircuitOpen(WorkerCircuitOpenException ex) {
        ErrorResponse body = new ErrorResponse(
                Instant.now().toString(),
                503,
                "Service Unavailable (Circuit Breaker Open)",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
    }
}