package com.java.lingvo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/worker-data")
public class WorkerDataController {

    @GetMapping("/user-status/{userId}")
    public ResponseEntity<?> getUserStatus(@PathVariable Long userId) {
        if (userId == 999) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("isPremium", true, "statusName", "Gold"));
    }

    @GetMapping("/word-stats/{term}")
    public ResponseEntity<?> getWordStats(@PathVariable String term) {
        if (term.equals("unknown")) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("learnedCount", 42, "successRate", 0.95));
    }

    @GetMapping("/reminder-limit/{userId}")
    public ResponseEntity<?> checkReminderLimit(@PathVariable Long userId) {
        if (userId == 999) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(Map.of("canAddMore", true, "currentCount", 3));
    }
}