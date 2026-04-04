package com.tuan.fitnessmonolith.controller;

import com.tuan.fitnessmonolith.dto.ChatRequest;
import com.tuan.fitnessmonolith.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final AiChatService aiChatService;

    @PostMapping
    public String chat(@RequestBody ChatRequest request, Principal principal){
        String userEmail = principal != null ? principal.getName() : "anonymous";
        return aiChatService.askAI(userEmail, request.getMessage());
    }
}
