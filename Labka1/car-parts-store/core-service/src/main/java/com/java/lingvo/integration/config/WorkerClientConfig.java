package com.java.lingvo.integration.config;

import com.java.lingvo.integration.grpc.GrpcWorkerDataAdapter;
import com.java.lingvo.integration.http.HttpWorkerDataAdapter;
import com.java.lingvo.integration.http.WorkerFeignClient;
import com.java.lingvo.integration.port.WorkerDataPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WorkerClientConfig {

    private static final Logger log = LoggerFactory.getLogger(WorkerClientConfig.class);

    @Bean("delegateWorkerDataPort")
    public WorkerDataPort delegateWorkerDataPort(
            @Value("${lingvo.worker.client.type}") String clientType,
            @Value("${lingvo.worker.grpc.host}") String grpcHost,
            @Value("${lingvo.worker.grpc.port}") int grpcPort,
            @Value("${lingvo.worker.grpc.deadline-ms}") long grpcDeadlineMs,
            WorkerFeignClient feignClient) {

        if (clientType == null || clientType.isBlank()) {
            throw new IllegalArgumentException("Властивість 'lingvo.worker.client.type' не може бути порожньою!");
        }

        return switch (clientType.trim().toLowerCase()) {
            case "http" -> {
                log.info("🔌 Активовано HTTP (Feign) адаптер для зв'язку з worker-service");
                yield new HttpWorkerDataAdapter(feignClient);
            }
            case "grpc" -> {
                log.info("⚡ Активовано gRPC адаптер для зв'язку з worker-service ({}:{}, deadline={}ms)",
                        grpcHost, grpcPort, grpcDeadlineMs);
                yield new GrpcWorkerDataAdapter(grpcHost, grpcPort, grpcDeadlineMs);
            }
            default -> throw new IllegalArgumentException(
                    "Невідомий тип клієнта worker-service: '" + clientType + "'. Допустимі значення: http або grpc");
        };
    }
}