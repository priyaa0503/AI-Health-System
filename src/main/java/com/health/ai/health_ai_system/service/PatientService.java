package com.health.ai.health_ai_system.service;

import com.health.ai.health_ai_system.model.Patient;
import com.health.ai.health_ai_system.repository.PatientRepository;
import org.springframework.stereotype.Service;
@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient getPatientById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public Patient updatePatient(String id, Patient updated) {

        Patient patient = getPatientById(id);

        patient.setName(updated.getName());
        patient.setEmail(updated.getEmail());

        if (updated.getPassword() != null) {
            patient.setPassword(updated.getPassword());
        }

        return repository.save(patient);
    }
}
