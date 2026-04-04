package com.tuan.fitnessmonolith.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiChatService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String askAI(String userEmail, String userMessage) {
        String url = apiUrl + "?key=" + apiKey;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> part = new HashMap<>();
        part.put("text", userMessage);

        Map<String, Object> content = new HashMap<>();
        content.put("parts", List.of(part));

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("contents", List.of(content));

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            Map<String, Object> response = restTemplate.postForObject(url, entity, Map.class);
            return parseGeminiResponse(response);
        } catch (org.springframework.web.client.HttpClientErrorException e) {
            return "Rất tiếc, hệ thống AI hiện không hoạt động. Vui lòng kiểm tra Gemini key + endpoint. (" + e.getStatusCode() + ")";
        } catch (Exception ex) {
            return "Rất tiếc, hệ thống AI hiện không hoạt động. Vui lòng thử lại sau. (" + ex.getMessage() + ")";
        }
    }

    @SuppressWarnings("unchecked")
    private String parseGeminiResponse(Map<String, Object> response) {
        if (response == null) return "Rất tiếc, AI không trả về câu trả lời. Vui lòng thử lại.";

        try {
            List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.get("candidates");
            if (candidates != null && !candidates.isEmpty()) {
                Map<String, Object> candidate = candidates.get(0);
                Map<String, Object> content = (Map<String, Object>) candidate.get("content");
                if (content != null) {
                    List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
                    if (parts != null && !parts.isEmpty()) {
                        Map<String, Object> part = parts.get(0);
                        return (String) part.get("text");
                    }
                }
            }
        } catch (Exception e) {
            return "Rất tiếc, không thể phân tích phản hồi từ AI. Vui lòng thử lại.";
        }

        return "Rất tiếc, AI không trả về câu trả lời. Vui lòng thử lại.";
    }
}
