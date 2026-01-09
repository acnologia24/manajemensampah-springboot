package com.example.manajemensampah.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MistralService {

    @Value("${mistral.api.key}")
    private String apiKey;

    @Value("${mistral.api.url}")
    private String apiUrl;

    private final WebClient webClient = WebClient.create();

    public String askMistral(String question) {

        Map<String, Object> body = new HashMap<>();
        body.put("model", "mistral-small-latest");
        body.put("messages", List.of(
                Map.of("role", "system", "content", "Kamu adalah chatbot manajemen sampah."),
                Map.of("role", "user", "content", question)
        ));

        return webClient.post()
                .uri(apiUrl)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    var choices = (List<Map<String, Object>>) response.get("choices");
                    var message = (Map<String, Object>) choices.get(0).get("message");
                    return message.get("content").toString();
                })
                .block();
    }
}
