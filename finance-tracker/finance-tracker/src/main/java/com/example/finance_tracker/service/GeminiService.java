package com.example.finance_tracker.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient = WebClient.create();

    public String getFinancialInsights(String data) {

        String prompt =
                "Analyze the following financial transactions and provide only 3 short financial insights in under 80 words total. " +
                        "Keep the response concise, professional, and easy to read. " +
                        "Do not explain calculations. " +
                        "Do not use bullet points. " +
                        "Focus on unusual spending patterns, savings suggestions, and category trends.\n\n"
                        + data;

        String requestBody = """
        {
          "contents": [{
            "parts": [{
              "text": "%s"
            }]
          }]
        }
        """.formatted(prompt);

        String response = webClient.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        int start = response.indexOf("\"text\": \"") + 9;
        int end = response.indexOf("\"", start);

        return response.substring(start, end);
    }
}