package com.example.manajemensampah.controller;

import com.example.manajemensampah.service.MistralService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ChatbotController {

    private final MistralService mistralService;

    public ChatbotController(MistralService mistralService) {
        this.mistralService = mistralService;
    }

    @PostMapping("/api/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> payload) {
        String question = payload.get("message");
        String answer = mistralService.askMistral(question);

        Map<String, String> response = new HashMap<>();
        response.put("reply", answer); // ⬅️ INI KUNCINYA
        return response;
    }
}
