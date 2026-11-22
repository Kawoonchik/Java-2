package com.java.lingvo.integration.port;

import com.java.lingvo.integration.dto.ReminderLimitInfo;
import com.java.lingvo.integration.dto.UserStatusInfo;
import com.java.lingvo.integration.dto.WordStatsInfo;

public interface WorkerDataPort {
    UserStatusInfo getUserStatus(Long userId);
    WordStatsInfo getWordStats(String term);
    ReminderLimitInfo checkReminderLimit(Long userId);
}