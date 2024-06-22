package com.example.springbootaidemo.service;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(String message) {
        ChatResponse response = chatClient.call(new Prompt(message));
        return response.getResult().getOutput().getContent();
    }

    public String chatWithSystemPrompt(String systemMessage, String userMessage) {
        Prompt prompt = new Prompt(
            java.util.List.of(
                new org.springframework.ai.chat.messages.SystemMessage(systemMessage),
                new org.springframework.ai.chat.messages.UserMessage(userMessage)
            )
        );
        ChatResponse response = chatClient.call(prompt);
        return response.getResult().getOutput().getContent();
    }
}
