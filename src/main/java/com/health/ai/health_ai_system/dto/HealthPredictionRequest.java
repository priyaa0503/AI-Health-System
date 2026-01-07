package com.health.ai.health_ai_system.dto;

public class HealthPredictionRequest {

    private int age;
    private double bmi;
    private int bloodPressure;
    private int glucoseLevel;
    private boolean smoker;

    public HealthPredictionRequest() {}

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getBmi() { return bmi; }
    public void setBmi(double bmi) { this.bmi = bmi; }

    public int getBloodPressure() { return bloodPressure; }
    public void setBloodPressure(int bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public int getGlucoseLevel() { return glucoseLevel; }
    public void setGlucoseLevel(int glucoseLevel) {
        this.glucoseLevel = glucoseLevel;
    }

    public boolean isSmoker() { return smoker; }
    public void setSmoker(boolean smoker) { this.smoker = smoker; }
}
