package com.example.caloriesBurnedCalorie.dto;

import com.example.caloriesBurnedCalorie.enums.UnitType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "activity_calories")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityMongo {
    private String id;
    private LocalDate date;
    private String nameActivity;
    private UnitType unitType;
    private Double calories;
}
