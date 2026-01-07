package com.health.ai.health_ai_system.dto;

public class ChatRequest {

    private String symptoms;

    public ChatRequest() {}

    public ChatRequest(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }
}
