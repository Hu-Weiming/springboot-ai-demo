package com.example.springbootaidemo.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class EmbeddingServiceTest {

    @Test
    void cosineSimilarityShouldReturnOneForIdenticalVectors() {
        EmbeddingService service = new EmbeddingService(null);
        List<Double> vec = List.of(1.0, 2.0, 3.0);
        double similarity = service.cosineSimilarity(vec, vec);
        assertThat(similarity).isCloseTo(1.0, within(0.0001));
    }

    @Test
    void cosineSimilarityShouldReturnZeroForOrthogonalVectors() {
        EmbeddingService service = new EmbeddingService(null);
        List<Double> vec1 = List.of(1.0, 0.0);
        List<Double> vec2 = List.of(0.0, 1.0);
        double similarity = service.cosineSimilarity(vec1, vec2);
        assertThat(similarity).isCloseTo(0.0, within(0.0001));
    }
}
