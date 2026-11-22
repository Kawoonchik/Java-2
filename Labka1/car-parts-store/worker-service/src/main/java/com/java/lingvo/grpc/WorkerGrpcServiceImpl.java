package com.java.lingvo.grpc;

import com.java.lingvo.common.grpc.*;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class WorkerGrpcServiceImpl extends WorkerGrpcServiceGrpc.WorkerGrpcServiceImplBase {

    @Override
    public void getUserStatus(UserStatusRequest request, StreamObserver<UserStatusResponse> responseObserver) {
        if (request.getUserId() == 999) {
            // 4
            responseObserver.onError(Status.NOT_FOUND.withDescription("Користувача не знайдено").asRuntimeException());
            return;
        }

        UserStatusResponse response = UserStatusResponse.newBuilder()
                .setIsPremium(true)
                .setStatusName("Gold")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getWordStats(WordStatsRequest request, StreamObserver<WordStatsResponse> responseObserver) {
        if (request.getTerm().equals("unknown")) {
            responseObserver.onError(Status.NOT_FOUND.withDescription("Слово не знайдено").asRuntimeException());
            return;
        }

        WordStatsResponse response = WordStatsResponse.newBuilder()
                .setLearnedCount(42)
                .setSuccessRate(0.95)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void checkReminderLimit(ReminderLimitRequest request, StreamObserver<ReminderLimitResponse> responseObserver) {
        if (request.getUserId() == 999) {
            responseObserver.onError(Status.NOT_FOUND.withDescription("Користувача не знайдено").asRuntimeException());
            return;
        }

        ReminderLimitResponse response = ReminderLimitResponse.newBuilder()
                .setCanAddMore(true)
                .setCurrentCount(3)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}