package com.health.ai.health_ai_system.service;

import com.health.ai.health_ai_system.dto.ChatRequest;
import com.health.ai.health_ai_system.dto.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public ChatResponse analyzeSymptoms(ChatRequest request) {

        String symptoms = request.getSymptoms().toLowerCase();

        if (symptoms.contains("fever") && symptoms.contains("cough")) {
            return new ChatResponse(
                    "Flu / Viral Infection",
                    "Drink fluids, take rest, consult a doctor if fever persists."
            );
        }

        if (symptoms.contains("chest pain")) {
            return new ChatResponse(
                    "Heart-related issue",
                    "Seek immediate medical attention."
            );
        }

        if (symptoms.contains("headache") && symptoms.contains("nausea")) {
            return new ChatResponse(
                    "Migraine",
                    "Avoid bright light, take prescribed pain relief."
            );
        }

        return new ChatResponse(
                "Unknown condition",
                "Please consult a doctor for accurate diagnosis."
        );
    }
}
