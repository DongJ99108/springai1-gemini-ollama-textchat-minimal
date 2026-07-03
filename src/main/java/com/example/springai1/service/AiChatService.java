package com.example.springai1.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

@Service
public class AiChatService {

    private final Map<String, ChatClient> chatClients;

    public AiChatService(Map<String, ChatModel> chatModels) {
        Map<String, ChatClient> clients = new LinkedHashMap<>();

        chatModels.forEach((beanName, chatModel) -> {
            String provider = detectProvider(beanName, chatModel);
            if (provider != null && !clients.containsKey(provider)) {
                clients.put(provider, ChatClient.builder(chatModel).build());
            }
        });

        this.chatClients = Collections.unmodifiableMap(clients);
    }

    public String ask(String provider, String message) {
        if (message == null || message.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "message는 필수입니다.");
        }

        return client(provider)
                .prompt()
                .system("당신은 초보자를 가르치는 한국어 IT 강사입니다. 핵심만 쉽고 정확하게 답변하세요.")
                .user(message)
                .call()
                .content();
    }

    public Set<String> availableProviders() {
        return chatClients.keySet();
    }

    public String normalizeProvider(String provider) {
        if (provider == null || provider.isBlank()) {
            return "gemini";
        }

        String value = provider.toLowerCase(Locale.ROOT).replace("_", "-");
        return switch (value) {
            case "gemini", "google", "google-genai", "genai" -> "gemini";
            case "ollama", "local" -> "ollama";
            default -> value;
        };
    }

    private ChatClient client(String provider) {
        String key = normalizeProvider(provider);
        ChatClient chatClient = chatClients.get(key);

        if (chatClient == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "지원하지 않는 provider입니다. gemini 또는 ollama를 사용하세요. 현재 등록: " + chatClients.keySet()
            );
        }

        return chatClient;
    }

    private String detectProvider(String beanName, ChatModel chatModel) {
        String text = (beanName + " " + chatModel.getClass().getName()).toLowerCase(Locale.ROOT);

        if (text.contains("google") || text.contains("genai") || text.contains("gemini")) {
            return "gemini";
        }
        if (text.contains("ollama")) {
            return "ollama";
        }
        return null;
    }
}
