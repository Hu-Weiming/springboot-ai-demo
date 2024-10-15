package com.example.springbootaidemo.dto;

public record ChatRequest(
    String message,
    String systemPrompt,
    Double temperature,
    Integer maxTokens
) {
    public ChatRequest(String message) {
        this(message, null, null, null);
    }
}
