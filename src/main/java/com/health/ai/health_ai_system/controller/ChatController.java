package com.health.ai.health_ai_system.controller;

import com.health.ai.health_ai_system.dto.ChatRequest;
import com.health.ai.health_ai_system.dto.ChatResponse;
import com.health.ai.health_ai_system.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/ask")
    public ResponseEntity<ChatResponse> askAI(@RequestBody ChatRequest request) {
        return ResponseEntity.ok(chatService.analyzeSymptoms(request));
    }
}
