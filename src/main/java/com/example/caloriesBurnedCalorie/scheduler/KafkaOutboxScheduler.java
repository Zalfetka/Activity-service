package com.example.caloriesBurnedCalorie.scheduler;

import com.example.caloriesBurnedCalorie.dto.ActivityEvent;
import com.example.caloriesBurnedCalorie.entity.KafkaMessageLogEntity;
import com.example.caloriesBurnedCalorie.kafka.UserProducer;
import com.example.caloriesBurnedCalorie.repositories.KafkaMessageLogRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class KafkaOutboxScheduler {

    private final KafkaMessageLogRepository repository;
    private final UserProducer userProducer;
    private final ObjectMapper objectMapper;

    @Transactional
    @Scheduled(fixedDelay = 5000)
    public void processOutbox() {
        List<KafkaMessageLogEntity> messages = repository.findByStatus("PENDING");
        for (KafkaMessageLogEntity message : messages) {
            try {
                ActivityEvent dto = convertFromJson(message.getPayload());
                userProducer.send(dto);
                message.setStatus("SENT");
            } catch (Exception e) {
                message.setStatus("FAILED");
            }
            message.setUpdatedAt(LocalDateTime.now());
        }
        repository.saveAll(messages);
    }

    private ActivityEvent convertFromJson(String json) {
        try {
            return objectMapper.readValue(json, ActivityEvent.class);
        } catch (Exception e) {
            throw new RuntimeException("JSON deserialization error", e);
        }
    }
}
