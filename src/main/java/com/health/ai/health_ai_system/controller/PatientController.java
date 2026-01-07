package com.health.ai.health_ai_system.controller;

import com.health.ai.health_ai_system.model.Patient;
import com.health.ai.health_ai_system.service.PatientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // ✅ GET patient by MongoDB ID (String)
    @GetMapping("/{id}")
    public Patient getPatient(@PathVariable String id) {
        return patientService.getPatientById(id);
    }
}
