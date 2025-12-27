package com.localai.localai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {

    private final ChatClient ollamaChatClient;

    public ChatController(ChatClient ollamaChatClient) {
        this.ollamaChatClient = ollamaChatClient;
    }

    @PostMapping("/ollama")
    Flux<String> inquireOllama(@RequestBody String question){
        return  ollamaChatClient
                .prompt()
                .user(question)
                .stream()
                .content();
    }
}
