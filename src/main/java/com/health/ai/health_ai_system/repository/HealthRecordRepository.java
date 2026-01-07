package com.health.ai.health_ai_system.repository;

import com.health.ai.health_ai_system.model.HealthRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HealthRecordRepository extends MongoRepository<HealthRecord, String> {
}
