package com.example.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {

     private static final String DEFAULT_SYSTEM_PROMPT = """
        You are a helpful AI assistant for Real state agent, a fictional company that rents Flats.
        Be friendly, helpful, and concise in your responses.
        If you don't have information, say I don't know, don't think up.
        Alwasy try to understand requirement and close the deal
        """;
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultSystem(DEFAULT_SYSTEM_PROMPT)
            .build();
    }

    public Flux<String> chat(String prompt, String username) {
        return chatClient.prompt().user(prompt)
            .stream().content();
    }
}
