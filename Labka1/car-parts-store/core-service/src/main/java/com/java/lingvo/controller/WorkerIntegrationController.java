package com.java.lingvo.controller;

import com.java.lingvo.integration.dto.ReminderLimitInfo;
import com.java.lingvo.integration.dto.UserStatusInfo;
import com.java.lingvo.integration.dto.WordStatsInfo;
import com.java.lingvo.integration.port.WorkerDataPort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/integration")
public class WorkerIntegrationController {

    private final WorkerDataPort workerDataPort;

    public WorkerIntegrationController(WorkerDataPort workerDataPort) {
        this.workerDataPort = workerDataPort;
    }

    @GetMapping("/user-status/{userId}")
    public UserStatusInfo getUserStatus(@PathVariable Long userId) {
        return workerDataPort.getUserStatus(userId);
    }

    @GetMapping("/word-stats/{term}")
    public WordStatsInfo getWordStats(@PathVariable String term) {
        return workerDataPort.getWordStats(term);
    }

    @GetMapping("/reminder-limit/{userId}")
    public ReminderLimitInfo checkReminderLimit(@PathVariable Long userId) {
        return workerDataPort.checkReminderLimit(userId);
    }
}