package com.learning.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Lesson 4: Prompt templates — reusable prompts with placeholders.
 * Templates can live in classpath files (prompts/*.st) or be inline strings.
 */
@Service
public class PromptService {

    private final ChatClient chatClient;

    @Value("classpath:prompts/study-buddy.st")
    private Resource studyBuddyTemplate;

    public PromptService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String askStudyBuddy(String topic, String question) {
        PromptTemplate template = new PromptTemplate(studyBuddyTemplate);
        String rendered = template.render(Map.of(
                "topic", topic,
                "question", question
        ));

        return chatClient.prompt()
                .user(rendered)
                .call()
                .content();
    }

    /**
     * Inline template — no external file needed.
     */
    public String summarize(String text) {
        return chatClient.prompt()
                .user(u -> u.text("Summarize the following in 3 bullet points:\n\n{text}")
                        .param("text", text))
                .call()
                .content();
    }
}
