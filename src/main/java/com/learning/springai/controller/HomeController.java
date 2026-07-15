package com.learning.springai.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
public class HomeController {

    @Value("${spring.profiles.active:ollama}")
    private String activeProfile;

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("project", "Spring AI Learning");
        info.put("activeProfile", activeProfile);
        info.put("lessons", List.of(
                Map.of("lesson", 1, "concept", "ChatClient basics", "endpoint", "GET /api/chat?message=..."),
                Map.of("lesson", 2, "concept", "System prompts / roles", "endpoint", "POST /api/chat/role"),
                Map.of("lesson", 3, "concept", "Conversation history", "endpoint", "POST /api/chat/history"),
                Map.of("lesson", 4, "concept", "Prompt templates", "endpoint", "POST /api/prompts/study-buddy"),
                Map.of("lesson", 5, "concept", "Embeddings & similarity", "endpoint", "POST /api/embeddings/similarity")
        ));
        return info;
    }
}
