package com.learning.springai.controller;

import com.learning.springai.service.EmbeddingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST endpoints for Lesson 5: Embeddings & similarity.
 *
 * Try:
 *   curl -X POST http://localhost:8080/api/embeddings/similarity \
 *        -H "Content-Type: application/json" \
 *        -d '{"text1":"Spring Boot REST API","text2":"Building web services with Spring"}'
 */
@RestController
@RequestMapping("/api/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public Map<String, Object> embed(@RequestBody EmbedRequest request) {
        List<Double> vector = embeddingService.embed(request.text());
        return Map.of(
                "dimensions", vector.size(),
                "preview", vector.subList(0, Math.min(5, vector.size()))
        );
    }

    @PostMapping("/similarity")
    public Map<String, Object> similarity(@RequestBody SimilarityRequest request) {
        double score = embeddingService.similarity(request.text1(), request.text2());
        return Map.of(
                "similarity", score,
                "interpretation", score > 0.8 ? "very similar" : score > 0.5 ? "somewhat similar" : "different"
        );
    }

    public record EmbedRequest(String text) {}

    public record SimilarityRequest(String text1, String text2) {}
}
