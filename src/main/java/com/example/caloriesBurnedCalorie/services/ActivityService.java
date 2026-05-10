package com.example.caloriesBurnedCalorie.services;

import com.example.caloriesBurnedCalorie.dto.ActivityRequest;
import com.example.caloriesBurnedCalorie.entity.ListOfActivities;
import com.example.caloriesBurnedCalorie.exceptions.ActivityAlreadyExistException;
import com.example.caloriesBurnedCalorie.repositories.ActivityRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ActivityService {

    private ActivityRepo activityRepo;

    public void addFood (ActivityRequest request) {

        if (activityRepo.findByNameActivity(request.getNameActivity()).isPresent()) {
            throw new ActivityAlreadyExistException("Food already exists");
        }

        ListOfActivities foods = ListOfActivities.builder()
                .nameActivity(request.getNameActivity())
                .unitType(request.getUnitType())
                .calories(request.getCalories())
                .build();
        activityRepo.save(foods);
    }
}
