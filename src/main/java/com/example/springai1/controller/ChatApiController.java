package com.example.springai1.controller;

import com.example.springai1.dto.ChatRequest;
import com.example.springai1.dto.ChatResponse;
import com.example.springai1.service.AiChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class ChatApiController {

    private final AiChatService aiChatService;

    public ChatApiController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String provider = aiChatService.normalizeProvider(request.provider());
        String answer = aiChatService.ask(provider, request.message());
        return new ChatResponse(provider, answer);
    }

    @GetMapping("/providers")
    public Map<String, Set<String>> providers() {
        return Map.of("providers", aiChatService.availableProviders());
    }
}
