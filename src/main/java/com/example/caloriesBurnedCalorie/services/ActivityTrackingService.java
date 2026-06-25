package com.example.caloriesBurnedCalorie.services;

import com.example.caloriesBurnedCalorie.dto.*;
import com.example.caloriesBurnedCalorie.entity.ActivityCalories;
import com.example.caloriesBurnedCalorie.entity.KafkaMessageLogEntity;
import com.example.caloriesBurnedCalorie.entity.ListOfActivities;
import com.example.caloriesBurnedCalorie.enums.Status;
import com.example.caloriesBurnedCalorie.exceptions.ActivityNotFoundException;
import com.example.caloriesBurnedCalorie.exceptions.UserNotFoundException;
import com.example.caloriesBurnedCalorie.kafka.UserProducer;
import com.example.caloriesBurnedCalorie.repositories.ActivityCaloriesRepo;
import com.example.caloriesBurnedCalorie.repositories.ActivityRepo;
import com.example.caloriesBurnedCalorie.repositories.CalorieMongoRepo;
import com.example.caloriesBurnedCalorie.repositories.KafkaMessageLogRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static com.example.caloriesBurnedCalorie.enums.UnitType.METERS;

@Service
@AllArgsConstructor
@Slf4j
@Transactional
public class ActivityTrackingService {

    private ActivityCaloriesRepo activityCaloriesRepo;
    private ActivityRepo activityRepo;
    private UserCache userCache;
    private final UserProducer userProducer;
    private final KafkaMessageLogRepository kafkaMessageLogRepo;
    private final ObjectMapper objectMapper;
    private final CalorieMongoRepo calorieMongoRepo;

    @Transactional
    public CalorieDifferenceResponse addCaloriesAndGetDifference(Long userId, ActivityIntakeBatchRequest request) throws JsonProcessingException {
        UserDTO user = userCache.get(userId);

        if (user == null) {
            throw new RuntimeException("User not found in cache (Kafka not received yet)");
        }

        ActivityCalories activityCalories = getOrCreateDailyRecord(userId);

        for (ActivityIntakeRequest item : request.getItems()) {
            ListOfActivities product = activityRepo.findByNameActivity(item.getNameActivity())
                    .orElseThrow(() -> new ActivityNotFoundException("Product not found: " + item.getNameActivity()));
            int quantity = Optional.ofNullable(item.getQuantity()).orElse(0);
            validateQuantity(product, quantity);
            double result;
            if (product.getUnitType().equals(METERS)) {
                result = product.getCalories() * user.getWeight() * quantity;
            } else {
                result = product.getCalories() * quantity;
            }
            activityCalories.setCalories(activityCalories.getCalories() + result);
        }
        activityCaloriesRepo.save(activityCalories);
        DailyCaloriesMongo mongoDoc = new DailyCaloriesMongo();
        mongoDoc.setId(UUID.randomUUID().toString());
        mongoDoc.setUserId(user.getUserId());
        mongoDoc.setDate(LocalDate.now());
        mongoDoc.setCalories(activityCalories.getCalories());
        calorieMongoRepo.save(mongoDoc);
        userProducer.send(buildEvent (userId, activityCalories));
        return buildFullResponse (activityCalories);
    }

    private ActivityCalories getOrCreateDailyRecord(Long userId) {
        LocalDate today = LocalDate.now();
        return activityCaloriesRepo.findByUserIdAndDate(userId, today) .orElseGet(() -> createDailyRecord(userId, today));
    }

    private ActivityCalories createDailyRecord(Long userId, LocalDate date) {
        ActivityCalories calories = ActivityCalories.builder()
                .userId(userId)
                .calories(0.0)
                .date(date)
                .build();
        activityCaloriesRepo.save(calories);
        return calories;
    }

    private CalorieDifferenceResponse buildFullResponse (ActivityCalories activityCalories) {
        return CalorieDifferenceResponse.builder()
                .calories(activityCalories.getCalories())
                .date(activityCalories.getDate())
                .build();
    }
    private void validateQuantity(ListOfActivities product, int quantity) {
        if (!product.getUnitType().isValid(quantity)) {
            throw new IllegalArgumentException("Invalid quantity for " + product.getUnitType());
        }
    }

    private ActivityEvent buildEvent(Long userId, ActivityCalories activityCalories) {
        ActivityEvent activityEvent = ActivityEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .timestamp(LocalDateTime.now())
                .userId(userId)
                .calories(activityCalories.getCalories())
                .version(1)
                .status(Status.ACTIVE)
                .build();
        KafkaMessageLogEntity logEntity = new KafkaMessageLogEntity();
        logEntity.setMessageKey(userId.toString());
        logEntity.setPayload(convertToJson(activityEvent));
        logEntity.setStatus("PENDING");
        logEntity.setSentAt(LocalDateTime.now());
        logEntity.setUpdatedAt(LocalDateTime.now());
        kafkaMessageLogRepo.save(logEntity);
        return activityEvent;
    }

    private String convertToJson(ActivityEvent dto) {
        try {
            return objectMapper.writeValueAsString(dto);
        } catch (Exception e) {
            throw new RuntimeException("JSON serialization error", e);
        }
    }

    public ActivityCalories getDailyCalories(Long userId, LocalDate date) {
        return activityCaloriesRepo.findByUserIdAndDate(userId,date)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
    }
}
