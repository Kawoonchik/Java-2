package com.java.lingvo.integration.exception;

public class WorkerCircuitOpenException extends RuntimeException {
    public WorkerCircuitOpenException(String message) {
        super(message);
    }
}