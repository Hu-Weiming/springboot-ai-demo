package com.example.springbootaidemo.controller;

import com.example.springbootaidemo.service.EmbeddingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/embedding")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public Map<String, Object> embed(@RequestBody Map<String, String> request) {
        String text = request.get("text");
        List<Double> embedding = embeddingService.embed(text);
        return Map.of(
            "embedding", embedding,
            "dimensions", embedding.size()
        );
    }

    @PostMapping("/similarity")
    public Map<String, Double> similarity(@RequestBody Map<String, String> request) {
        String text1 = request.get("text1");
        String text2 = request.get("text2");
        List<Double> vec1 = embeddingService.embed(text1);
        List<Double> vec2 = embeddingService.embed(text2);
        double score = embeddingService.cosineSimilarity(vec1, vec2);
        return Map.of("similarity", score);
    }
}
