package com.example.caloriesBurnedCalorie.repositories;

import com.example.caloriesBurnedCalorie.entity.ActivityCalories;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ActivityCaloriesRepo extends JpaRepository<ActivityCalories, Long> {
    Optional<ActivityCalories> findByUserId (Long userId);
    Optional<ActivityCalories> findByUserIdAndDate (Long userId, LocalDate date);
}
