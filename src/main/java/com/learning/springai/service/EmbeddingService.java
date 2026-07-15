package com.learning.springai.service;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Lesson 5: Embeddings — convert text into numeric vectors.
 * Used for semantic search, RAG, and similarity comparison.
 *
 * Note: Ollama embedding support depends on the model. OpenAI profile
 * uses text-embedding-3-small. With Ollama, use a model that supports embeddings.
 */
@Service
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;

    public EmbeddingService(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    public List<Double> embed(String text) {
        float[] vector = embeddingModel.embed(text);
        return toDoubleList(vector);
    }

    public double similarity(String text1, String text2) {
        List<Double> v1 = embed(text1);
        List<Double> v2 = embed(text2);
        return cosineSimilarity(v1, v2);
    }

    private static List<Double> toDoubleList(float[] vector) {
        return java.util.stream.IntStream.range(0, vector.length)
                .mapToObj(i -> (double) vector[i])
                .toList();
    }

    private static double cosineSimilarity(List<Double> a, List<Double> b) {
        double dot = 0, normA = 0, normB = 0;
        for (int i = 0; i < a.size(); i++) {
            dot += a.get(i) * b.get(i);
            normA += a.get(i) * a.get(i);
            normB += b.get(i) * b.get(i);
        }
        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}
