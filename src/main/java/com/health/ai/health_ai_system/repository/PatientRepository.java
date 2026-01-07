package com.health.ai.health_ai_system.repository;

import com.health.ai.health_ai_system.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PatientRepository extends MongoRepository<Patient, String> {

    Optional<Patient> findByEmail(String email);

    boolean existsByEmail(String email);
}
