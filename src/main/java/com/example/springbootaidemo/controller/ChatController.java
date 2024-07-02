package com.example.springbootaidemo.controller;

import com.example.springbootaidemo.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        String response = chatService.chat(message);
        return Map.of("response", response);
    }

    @PostMapping("/with-system")
    public Map<String, String> chatWithSystem(@RequestBody Map<String, String> request) {
        String system = request.get("system");
        String message = request.get("message");
        String response = chatService.chatWithSystemPrompt(system, message);
        return Map.of("response", response);
    }
}
