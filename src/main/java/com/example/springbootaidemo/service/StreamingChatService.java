package com.example.springbootaidemo.service;

import org.springframework.ai.chat.StreamingChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class StreamingChatService {

    private final StreamingChatClient streamingChatClient;

    public StreamingChatService(StreamingChatClient streamingChatClient) {
        this.streamingChatClient = streamingChatClient;
    }

    public Flux<String> streamChat(String message) {
        return streamingChatClient.stream(new Prompt(message))
                .map(response -> response.getResult().getOutput().getContent())
                .filter(content -> content != null && !content.isEmpty());
    }
}
