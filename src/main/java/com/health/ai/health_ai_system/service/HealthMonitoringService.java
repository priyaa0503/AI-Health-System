package com.health.ai.health_ai_system.service;

import com.health.ai.health_ai_system.model.HealthRecord;
import com.health.ai.health_ai_system.repository.HealthRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HealthMonitoringService {

    @Autowired
    private HealthRecordRepository repository;

    public HealthRecord save(HealthRecord record) {
        return repository.save(record);
    }
}
