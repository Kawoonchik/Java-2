package com.java.lingvo.integration.grpc;

import com.java.lingvo.common.grpc.*;
import com.java.lingvo.integration.dto.ReminderLimitInfo;
import com.java.lingvo.integration.dto.UserStatusInfo;
import com.java.lingvo.integration.dto.WordStatsInfo;
import com.java.lingvo.integration.exception.WorkerDataNotFoundException;
import com.java.lingvo.integration.exception.WorkerServiceUnavailableException;
import com.java.lingvo.integration.port.WorkerDataPort;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import jakarta.annotation.PreDestroy;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class GrpcWorkerDataAdapter implements WorkerDataPort {

    private final ManagedChannel channel;
    private final WorkerGrpcServiceGrpc.WorkerGrpcServiceBlockingStub blockingStub;
    private final long deadlineMs;

    public GrpcWorkerDataAdapter(String host, int port, long deadlineMs) {
        this.channel = ManagedChannelBuilder.forAddress(host, port)
                .usePlaintext()
                .build();
        this.blockingStub = WorkerGrpcServiceGrpc.newBlockingStub(channel);
        this.deadlineMs = deadlineMs;
    }

    @Override
    public UserStatusInfo getUserStatus(Long userId) {
        return executeSafe(() -> {
            UserStatusRequest request = UserStatusRequest.newBuilder()
                    .setUserId(userId)
                    .build();
            UserStatusResponse response = stubWithDeadline().getUserStatus(request);
            return new UserStatusInfo(response.getIsPremium(), response.getStatusName());
        });
    }

    @Override
    public WordStatsInfo getWordStats(String term) {
        return executeSafe(() -> {
            WordStatsRequest request = WordStatsRequest.newBuilder()
                    .setTerm(term)
                    .build();
            WordStatsResponse response = stubWithDeadline().getWordStats(request);
            return new WordStatsInfo(response.getLearnedCount(), response.getSuccessRate());
        });
    }

    @Override
    public ReminderLimitInfo checkReminderLimit(Long userId) {
        return executeSafe(() -> {
            ReminderLimitRequest request = ReminderLimitRequest.newBuilder()
                    .setUserId(userId)
                    .build();
            ReminderLimitResponse response = stubWithDeadline().checkReminderLimit(request);
            return new ReminderLimitInfo(response.getCanAddMore(), response.getCurrentCount());
        });
    }

    //  5  8
    private WorkerGrpcServiceGrpc.WorkerGrpcServiceBlockingStub stubWithDeadline() {
        return blockingStub.withDeadlineAfter(deadlineMs, TimeUnit.MILLISECONDS);
    }

    //  9)
    private <T> T executeSafe(Supplier<T> call) {
        try {
            return call.get();
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                throw new WorkerDataNotFoundException("Дані не знайдено у worker-service (gRPC NOT_FOUND)");
            }
            throw new WorkerServiceUnavailableException(
                    "worker-service недоступний через gRPC (статус: " + e.getStatus().getCode() + ")", e);
        } catch (Exception e) {
            throw new WorkerServiceUnavailableException("Помилка виклику gRPC до worker-service", e);
        }
    }

    @PreDestroy
    public void shutdown() {
        if (channel != null && !channel.isShutdown()) {
            channel.shutdown();
        }
    }
}