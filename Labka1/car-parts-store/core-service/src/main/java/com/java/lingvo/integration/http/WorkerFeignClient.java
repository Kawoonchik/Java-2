package com.java.lingvo.integration.http;

import com.java.lingvo.integration.dto.ReminderLimitInfo;
import com.java.lingvo.integration.dto.UserStatusInfo;
import com.java.lingvo.integration.dto.WordStatsInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "worker-client", url = "${lingvo.worker.http.url:http://localhost:8082}")
public interface WorkerFeignClient {

    @GetMapping("/api/worker-data/user-status/{userId}")
    UserStatusInfo getUserStatus(@PathVariable("userId") Long userId);

    @GetMapping("/api/worker-data/word-stats/{term}")
    WordStatsInfo getWordStats(@PathVariable("term") String term);

    @GetMapping("/api/worker-data/reminder-limit/{userId}")
    ReminderLimitInfo checkReminderLimit(@PathVariable("userId") Long userId);
}