package com.example.caloriesBurnedCalorie.repositories;

import com.example.caloriesBurnedCalorie.dto.DailyCaloriesMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CalorieMongoRepo extends MongoRepository<DailyCaloriesMongo, String> {
}
