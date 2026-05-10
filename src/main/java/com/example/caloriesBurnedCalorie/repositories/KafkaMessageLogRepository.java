package com.example.caloriesBurnedCalorie.repositories;

import com.example.caloriesBurnedCalorie.entity.KafkaMessageLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KafkaMessageLogRepository extends JpaRepository<KafkaMessageLogEntity, Long> {
    List<KafkaMessageLogEntity> findByStatus(String status);
}
