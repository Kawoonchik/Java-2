package com.java.lingvo.integration.http;

import com.java.lingvo.integration.dto.*;
import com.java.lingvo.integration.exception.*;
import com.java.lingvo.integration.port.WorkerDataPort;
import feign.FeignException;
import java.util.function.Supplier;

public class HttpWorkerDataAdapter implements WorkerDataPort {

    private final WorkerFeignClient feignClient;

    public HttpWorkerDataAdapter(WorkerFeignClient feignClient) {
        this.feignClient = feignClient;
    }

    @Override
    public UserStatusInfo getUserStatus(Long userId) {
        return executeSafe(() -> feignClient.getUserStatus(userId));
    }

    @Override
    public WordStatsInfo getWordStats(String term) {
        return executeSafe(() -> feignClient.getWordStats(term));
    }

    @Override
    public ReminderLimitInfo checkReminderLimit(Long userId) {
        return executeSafe(() -> feignClient.checkReminderLimit(userId));
    }

    // 9
    private <T> T executeSafe(Supplier<T> call) {
        try {
            return call.get();
        } catch (FeignException.NotFound e) {
            throw new WorkerDataNotFoundException("Дані не знайдено у worker-service (HTTP 404)");
        } catch (Exception e) {
            throw new WorkerServiceUnavailableException("worker-service недоступний (Тайм-аут або 503)", e);
        }
    }
}