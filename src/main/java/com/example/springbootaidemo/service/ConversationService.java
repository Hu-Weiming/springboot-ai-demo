package com.example.springbootaidemo.service;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ConversationService {

    private final ChatClient chatClient;
    private final Map<String, List<Message>> conversations = new ConcurrentHashMap<>();

    public ConversationService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(String conversationId, String userMessage) {
        List<Message> history = conversations.computeIfAbsent(conversationId, k -> {
            List<Message> msgs = new ArrayList<>();
            msgs.add(new SystemMessage("You are a helpful assistant. Maintain context from the conversation."));
            return msgs;
        });

        history.add(new UserMessage(userMessage));

        // Keep only last 20 messages to avoid token limits
        List<Message> truncated = history.size() > 20
            ? history.subList(history.size() - 20, history.size())
            : history;

        ChatResponse response = chatClient.call(new Prompt(truncated));
        String assistantReply = response.getResult().getOutput().getContent();

        history.add(new AssistantMessage(assistantReply));
        return assistantReply;
    }

    public void clearConversation(String conversationId) {
        conversations.remove(conversationId);
    }
}
