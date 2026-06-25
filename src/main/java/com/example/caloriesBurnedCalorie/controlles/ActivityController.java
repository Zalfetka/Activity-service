package com.example.caloriesBurnedCalorie.controlles;

import com.example.caloriesBurnedCalorie.dto.ActivityIntakeBatchRequest;
import com.example.caloriesBurnedCalorie.dto.ActivityRequest;
import com.example.caloriesBurnedCalorie.dto.CalorieDifferenceResponse;
import com.example.caloriesBurnedCalorie.entity.ActivityCalories;
import com.example.caloriesBurnedCalorie.entity.ListOfActivities;
import com.example.caloriesBurnedCalorie.repositories.ActivityRepo;
import com.example.caloriesBurnedCalorie.services.ActivityService;
import com.example.caloriesBurnedCalorie.services.ActivityTrackingService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;
    private final ActivityTrackingService activityTrackingService;

    @PostMapping("/add")
    public ResponseEntity<Void> addFood (@RequestBody @Valid ActivityRequest request) {
        activityService.addActivity(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/calculate/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public CalorieDifferenceResponse calorieDifferenceResponse (@PathVariable Long userId, @Valid @RequestBody ActivityIntakeBatchRequest request) throws JsonProcessingException {
        return activityTrackingService.addCaloriesAndGetDifference(userId, request);
    }

    @GetMapping("/get")
    public ListOfActivities findFood(@RequestParam String name) {
        return activityService.getActivities(name);
    }

    @GetMapping("/calories/get")
    public ActivityCalories getDailyCalories(Long userId, LocalDate date) {
        return activityTrackingService.getDailyCalories(userId, date);
    }
}
