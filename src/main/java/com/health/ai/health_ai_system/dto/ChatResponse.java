package com.health.ai.health_ai_system.dto;

public class ChatResponse {

    private String possibleDisease;
    private String advice;

    public ChatResponse() {}

    public ChatResponse(String possibleDisease, String advice) {
        this.possibleDisease = possibleDisease;
        this.advice = advice;
    }

    public String getPossibleDisease() {
        return possibleDisease;
    }

    public void setPossibleDisease(String possibleDisease) {
        this.possibleDisease = possibleDisease;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }
}
