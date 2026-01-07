package com.health.ai.health_ai_system.dto;

public class HealthPredictionResponse {

    private String riskLevel;
    private String predictedCondition;
    private String advice;

    public HealthPredictionResponse() {}

    public HealthPredictionResponse(String riskLevel,
                                    String predictedCondition,
                                    String advice) {
        this.riskLevel = riskLevel;
        this.predictedCondition = predictedCondition;
        this.advice = advice;
    }

    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }

    public String getPredictedCondition() { return predictedCondition; }
    public void setPredictedCondition(String predictedCondition) {
        this.predictedCondition = predictedCondition;
    }

    public String getAdvice() { return advice; }
    public void setAdvice(String advice) { this.advice = advice; }
}
