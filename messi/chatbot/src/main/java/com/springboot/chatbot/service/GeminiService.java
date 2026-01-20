package com.springboot.chatbot.service;

import com.springboot.chatbot.dto.GeminiRequest;
import com.springboot.chatbot.dto.GeminiResponse;
import com.springboot.chatbot.dto.PromptRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class GeminiService {

    private final RestClient restClient;

    public GeminiService(RestClient restClient) {
        this.restClient = restClient;
    }

    @Value("${gemini.api.key}")
    private String apiKey;

    public String getChatResponse(PromptRequest promptRequest) {

        GeminiRequest request = new GeminiRequest(
                List.of(
                        new GeminiRequest.Content(
                                List.of(
                                        new GeminiRequest.Part(promptRequest.prompt())
                                )
                        )
                )
        );

        GeminiResponse response = restClient.post()
                .uri(apiUrl + "?key=AIzaSyCnZAEJaiQAllJCdz5BXI4lCMc2G5D8IVw" + apiKey) // Khass i-koun had l-format: URL?key=YOUR_KEY
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);

        return response
                .candidates()
                .get(0)
                .content()
                .parts()
                .get(0)
                .text();
    }
}
