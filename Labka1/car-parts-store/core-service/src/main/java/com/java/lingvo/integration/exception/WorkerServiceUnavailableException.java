package com.java.lingvo.integration.exception;

public class WorkerServiceUnavailableException extends RuntimeException {
    public WorkerServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}