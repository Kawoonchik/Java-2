package com.java.lingvo.idempotency;

public record IdempotencyRecord(int status, Object body) {}