package com.example.caloriesBurnedCalorie.services;

import com.example.caloriesBurnedCalorie.dto.ActivityMongo;
import com.example.caloriesBurnedCalorie.dto.ActivityRequest;
import com.example.caloriesBurnedCalorie.entity.ListOfActivities;
import com.example.caloriesBurnedCalorie.exceptions.ActivityAlreadyExistException;
import com.example.caloriesBurnedCalorie.exceptions.ActivityNotFoundException;
import com.example.caloriesBurnedCalorie.repositories.ActivityMongoRepo;
import com.example.caloriesBurnedCalorie.repositories.ActivityRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class ActivityService {

    private final ActivityRepo activityRepo;
    private final ActivityMongoRepo activityMongoRepo;

    public void addActivity (ActivityRequest request) {

        if (activityRepo.findByNameActivity(request.getNameActivity()).isPresent()) {
            throw new ActivityAlreadyExistException("Food already exists");
        }

        ListOfActivities foods = ListOfActivities.builder()
                .nameActivity(request.getNameActivity())
                .unitType(request.getUnitType())
                .calories(request.getCalories())
                .build();

        ActivityMongo mongoDoc = new ActivityMongo();
        mongoDoc.setId(UUID.randomUUID().toString());
        mongoDoc.setNameActivity(request.getNameActivity());
        mongoDoc.setUnitType(request.getUnitType());
        mongoDoc.setCalories(request.getCalories());
        activityMongoRepo.save(mongoDoc);
        activityRepo.save(foods);
    }

    public ListOfActivities getActivities(String name) {
        return activityRepo.findByNameActivity(name)
                .orElseThrow(() -> new ActivityNotFoundException("Activity not found: " + name));
    }
}
