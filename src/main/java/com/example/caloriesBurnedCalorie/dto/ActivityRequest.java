package com.example.caloriesBurnedCalorie.dto;

import com.example.caloriesBurnedCalorie.enums.UnitType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class ActivityRequest {
    private String nameActivity;
    private UnitType unitType;
    private Double calories;
}
