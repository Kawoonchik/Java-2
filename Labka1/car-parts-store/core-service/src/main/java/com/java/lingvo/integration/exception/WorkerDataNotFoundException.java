package com.java.lingvo.integration.exception;

public class WorkerDataNotFoundException extends RuntimeException {
    public WorkerDataNotFoundException(String message) {
        super(message);
    }
}