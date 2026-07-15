package com.learning.springai.controller;

import com.learning.springai.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST endpoints for Lesson 1–3: ChatClient basics.
 *
 * Try:
 *   curl "http://localhost:8080/api/chat?message=What+is+Spring+AI"
 *   curl -X POST http://localhost:8080/api/chat/role -H "Content-Type: application/json" \
 *        -d '{"role":"Java expert","message":"Explain dependency injection"}'
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping
    public Map<String, String> chat(@RequestParam String message) {
        return Map.of("response", chatService.simpleChat(message));
    }

    @PostMapping("/role")
    public Map<String, String> chatWithRole(@RequestBody RoleRequest request) {
        return Map.of("response", chatService.chatWithRole(request.role(), request.message()));
    }

    @PostMapping("/history")
    public Map<String, String> chatWithHistory(@RequestBody HistoryRequest request) {
        return Map.of("response", chatService.chatWithHistory(request.message(), request.history()));
    }

    public record RoleRequest(String role, String message) {}

    public record HistoryRequest(String message, String history) {}
}
