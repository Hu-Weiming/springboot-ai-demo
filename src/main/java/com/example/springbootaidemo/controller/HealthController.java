package com.example.springbootaidemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class HealthController {

    private final Instant startTime = Instant.now();

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "uptime", java.time.Duration.between(startTime, Instant.now()).toString(),
            "timestamp", Instant.now().toString()
        );
    }
}
