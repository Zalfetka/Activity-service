package com.example.caloriesBurnedCalorie.dto;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "daily_activity")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyCaloriesMongo {
    @Id
    private String id;
    private Long userId;
    private LocalDate date;
    private Double calories;

}
