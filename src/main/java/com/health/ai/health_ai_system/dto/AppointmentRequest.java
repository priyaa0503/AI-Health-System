package com.health.ai.health_ai_system.dto;

import java.time.LocalDate;

public class AppointmentRequest {

    private String doctorName;
    private LocalDate appointmentDate;

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
}
