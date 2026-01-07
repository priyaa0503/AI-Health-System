package com.health.ai.health_ai_system.repository;

import com.health.ai.health_ai_system.model.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AppointmentRepository
        extends MongoRepository<Appointment, String> {

    List<Appointment> findByPatientId(String patientId);
}
