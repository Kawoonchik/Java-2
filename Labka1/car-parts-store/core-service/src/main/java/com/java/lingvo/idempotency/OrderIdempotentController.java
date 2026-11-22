package com.java.lingvo.idempotency;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/orders")
public class OrderIdempotentController {

    private static final Logger log = LoggerFactory.getLogger(OrderIdempotentController.class);

    private final IdempotencyStore idempotencyStore;
    private final Map<String, OrderResponse> ordersDatabase = new ConcurrentHashMap<>();
    private final AtomicInteger createdCounter = new AtomicInteger(0);

    public record CreateOrderRequest(String partNumber, int quantity, boolean simulateServerError) {}
    public record OrderResponse(String orderId, String userId, String partNumber, int quantity, int totalCreatedCount, String createdAt) {}

    public OrderIdempotentController(IdempotencyStore idempotencyStore) {
        this.idempotencyStore = idempotencyStore;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey,
            @RequestHeader(value = "X-Mock-User", required = false) String mockUser,
            Authentication authentication,
            @RequestBody CreateOrderRequest request) {

        String userId = resolveUserId(authentication, mockUser);

        if (idempotencyKey != null && !idempotencyKey.isBlank()) {
            Optional<IdempotencyRecord> cached = idempotencyStore.find(userId, idempotencyKey);
            if (cached.isPresent()) {
                log.info("♻️ [IDEMPOTENCY HIT] Повертаємо збережену відповідь для user='{}', key='{}' без повторного створення",
                        userId, idempotencyKey);
                IdempotencyRecord record = cached.get();
                return ResponseEntity.status(record.status()).body(record.body());
            }
        }

        if (request.simulateServerError()) {
            log.warn("💥 [5XX ERROR] Помилка при створенні замовлення для user='{}', key='{}' — відповідь НЕ зберігається",
                    userId, idempotencyKey);
            int errorStatus = HttpStatus.INTERNAL_SERVER_ERROR.value();
            Map<String, Object> errorBody = Map.of(
                    "status", errorStatus,
                    "error", "Internal Server Error",
                    "message", "Тимчасовий збій під час оформлення замовлення"
            );
            if (idempotencyKey != null && !idempotencyKey.isBlank()) {
                idempotencyStore.save(userId, idempotencyKey, errorStatus, errorBody);
            }
            return ResponseEntity.status(errorStatus).body(errorBody);
        }

        String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        int currentTotal = createdCounter.incrementAndGet();
        OrderResponse createdOrder = new OrderResponse(
                orderId,
                userId,
                request.partNumber(),
                request.quantity(),
                currentTotal,
                Instant.now().toString()
        );
        ordersDatabase.put(orderId, createdOrder);

        log.info("✅ [ORDER CREATED] Створено нове замовлення {} (всього створено: {}) для user='{}', key='{}'",
                orderId, currentTotal, userId, idempotencyKey);

        if (idempotencyKey != null && !idempotencyKey.isBlank()) {
            idempotencyStore.save(userId, idempotencyKey, HttpStatus.CREATED.value(), createdOrder);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    private String resolveUserId(Authentication authentication, String mockUser) {
        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getName())) {
            return authentication.getName();
        }
        return (mockUser != null && !mockUser.isBlank()) ? mockUser : "default-user";
    }
}