package com.java.lingvo.integration.resilience;

import com.java.lingvo.integration.dto.ReminderLimitInfo;
import com.java.lingvo.integration.dto.UserStatusInfo;
import com.java.lingvo.integration.dto.WordStatsInfo;
import com.java.lingvo.integration.exception.WorkerCircuitOpenException;
import com.java.lingvo.integration.port.WorkerDataPort;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ResilientWorkerDataDecorator implements WorkerDataPort {

    private final WorkerDataPort delegate;

    public ResilientWorkerDataDecorator(@Qualifier("delegateWorkerDataPort") WorkerDataPort delegate) {
        this.delegate = delegate;
    }

    @Override
    @Retry(name = "workerService")
    @CircuitBreaker(name = "workerService", fallbackMethod = "userStatusFallback")
    public UserStatusInfo getUserStatus(Long userId) {
        return delegate.getUserStatus(userId);
    }

    @Override
    @Retry(name = "workerService")
    @CircuitBreaker(name = "workerService", fallbackMethod = "wordStatsFallback")
    public WordStatsInfo getWordStats(String term) {
        return delegate.getWordStats(term);
    }

    @Override
    @Retry(name = "workerService")
    @CircuitBreaker(name = "workerService", fallbackMethod = "reminderLimitFallback")
    public ReminderLimitInfo checkReminderLimit(Long userId) {
        return delegate.checkReminderLimit(userId);
    }

    private UserStatusInfo userStatusFallback(Long userId, CallNotPermittedException ex) {
        throw new WorkerCircuitOpenException(
                "Автоматичний вимикач розімкнений: виклик getUserStatus(" + userId + ") відхилено без звернення до worker-service");
    }

    private WordStatsInfo wordStatsFallback(String term, CallNotPermittedException ex) {
        throw new WorkerCircuitOpenException(
                "Автоматичний вимикач розімкнений: виклик getWordStats('" + term + "') відхилено без звернення до worker-service");
    }

    private ReminderLimitInfo reminderLimitFallback(Long userId, CallNotPermittedException ex) {
        throw new WorkerCircuitOpenException(
                "Автоматичний вимикач розімкнений: виклик checkReminderLimit(" + userId + ") відхилено без звернення до worker-service");
    }
}