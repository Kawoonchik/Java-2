package com.java.lingvo.idempotency;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class IdempotencyStore {

    private final Map<String, IdempotencyRecord> storage = new ConcurrentHashMap<>();

    private String buildCompositeKey(String userId, String idempotencyKey) {
        return userId + "::" + idempotencyKey;
    }

    public Optional<IdempotencyRecord> find(String userId, String idempotencyKey) {
        return Optional.ofNullable(storage.get(buildCompositeKey(userId, idempotencyKey)));
    }

    public void save(String userId, String idempotencyKey, int status, Object body) {
        // Вимога 2c: відповіді зі статусом 5xx не зберігаються
        if (status >= 500 && status < 600) {
            return;
        }
        storage.putIfAbsent(buildCompositeKey(userId, idempotencyKey), new IdempotencyRecord(status, body));
    }
}