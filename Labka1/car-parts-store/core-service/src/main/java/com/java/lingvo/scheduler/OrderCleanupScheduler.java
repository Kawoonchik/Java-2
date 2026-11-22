package com.java.lingvo.scheduler;

import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.lang.management.ManagementFactory;
import java.time.Instant;

@Component
public class OrderCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(OrderCleanupScheduler.class);

    @Value("${server.port:8081}")
    private String serverPort;

    @Scheduled(fixedRate = 10000)
    @SchedulerLock(
            name = "cleanupExpiredOrdersTask",
            lockAtLeastFor = "8s",
            lockAtMostFor = "25s"
    )
    public void cleanupExpiredOrders() {
        String instanceId = ManagementFactory.getRuntimeMXBean().getName() + " (port:" + serverPort + ")";
        log.info("🔒 [SHEDLOCK TASK] Виконую періодичну перевірку замовлень на інстансі [{}] о {}",
                instanceId, Instant.now());
    }
}