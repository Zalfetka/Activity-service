package com.example.caloriesBurnedCalorie.repositories;

import com.example.caloriesBurnedCalorie.entity.ListOfActivities;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActivityRepo extends JpaRepository<ListOfActivities, Long> {
    Optional<ListOfActivities> findByNameActivity (String nameActivity);
}
