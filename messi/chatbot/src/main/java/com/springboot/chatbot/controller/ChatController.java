package com.springboot.chatbot.controller;

import com.springboot.chatbot.dto.PromptRequest;
import com.springboot.chatbot.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final GeminiService geminiService;

    public ChatController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping
    public String chat(@RequestBody PromptRequest promptRequest) {
        return geminiService.getChatResponse(promptRequest);
    }
}
