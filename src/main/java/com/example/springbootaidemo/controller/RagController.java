package com.example.springbootaidemo.controller;

import com.example.springbootaidemo.rag.RagService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/ingest")
    public Map<String, String> ingest(@RequestBody Map<String, String> request) {
        String text = request.get("text");
        ragService.ingestText(text);
        return Map.of("status", "ingested");
    }

    @PostMapping("/query")
    public Map<String, String> query(@RequestBody Map<String, String> request) {
        String question = request.get("question");
        String answer = ragService.query(question);
        return Map.of("answer", answer);
    }
}
