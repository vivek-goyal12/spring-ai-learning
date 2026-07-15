package com.learning.springai.controller;

import com.learning.springai.service.PromptService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST endpoints for Lesson 4: Prompt templates.
 *
 * Try:
 *   curl -X POST http://localhost:8080/api/prompts/study-buddy \
 *        -H "Content-Type: application/json" \
 *        -d '{"topic":"ChatClient","question":"How do I send a system message?"}'
 */
@RestController
@RequestMapping("/api/prompts")
public class PromptController {

    private final PromptService promptService;

    public PromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    @PostMapping("/study-buddy")
    public Map<String, String> studyBuddy(@RequestBody StudyBuddyRequest request) {
        return Map.of("response", promptService.askStudyBuddy(request.topic(), request.question()));
    }

    @PostMapping("/summarize")
    public Map<String, String> summarize(@RequestBody SummarizeRequest request) {
        return Map.of("response", promptService.summarize(request.text()));
    }

    public record StudyBuddyRequest(String topic, String question) {}

    public record SummarizeRequest(String text) {}
}
