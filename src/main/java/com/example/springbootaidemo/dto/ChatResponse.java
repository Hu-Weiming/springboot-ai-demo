package com.example.springbootaidemo.dto;

import java.time.Instant;

public record ChatResponse(
    String response,
    String model,
    int tokensUsed,
    Instant timestamp
) {
    public static ChatResponse of(String response, String model, int tokensUsed) {
        return new ChatResponse(response, model, tokensUsed, Instant.now());
    }
}
