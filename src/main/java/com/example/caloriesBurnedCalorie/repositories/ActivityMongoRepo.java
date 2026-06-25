package com.example.caloriesBurnedCalorie.repositories;

import com.example.caloriesBurnedCalorie.dto.ActivityMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityMongoRepo extends MongoRepository<ActivityMongo, String> {
}
