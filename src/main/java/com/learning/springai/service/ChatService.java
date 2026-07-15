package com.learning.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * Lesson 1: Basic ChatClient usage.
 * ChatClient.prompt() -> user message -> call() -> content()
 */
@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String simpleChat(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    /**
     * Lesson 2: Override the system prompt per request.
     * System messages shape model behavior (tone, role, constraints).
     */
    public String chatWithRole(String role, String message) {
        return chatClient.prompt()
                .system("You are a " + role + ". Answer briefly and clearly.")
                .user(message)
                .call()
                .content();
    }

    /**
     * Lesson 3: Multi-turn conversation using message history.
     * Pass prior user/assistant turns so the model keeps context.
     */
    public String chatWithHistory(String message, String history) {
        return chatClient.prompt()
                .user(u -> u.text("""
                        Previous conversation:
                        {history}

                        New message: {message}
                        """)
                        .param("history", history)
                        .param("message", message))
                .call()
                .content();
    }
}
