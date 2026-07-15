package com.learning.springai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring AI auto-configures a ChatModel bean based on your active profile
 * (Ollama or OpenAI). ChatClient is the high-level API you use in services.
 */
@Configuration
public class AiConfig {

    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder
                .defaultSystem("You are a helpful assistant for learning Spring AI.")
                .build();
    }
}
