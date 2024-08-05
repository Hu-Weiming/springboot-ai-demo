package com.example.springbootaidemo.service;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PromptService {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/summarize.st")
    private Resource summarizePrompt;

    public PromptService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String summarize(String text, int maxSentences) {
        PromptTemplate template = new PromptTemplate(summarizePrompt);
        Prompt prompt = template.create(Map.of(
            "text", text,
            "maxSentences", String.valueOf(maxSentences)
        ));
        ChatResponse response = chatClient.call(prompt);
        return response.getResult().getOutput().getContent();
    }
}
