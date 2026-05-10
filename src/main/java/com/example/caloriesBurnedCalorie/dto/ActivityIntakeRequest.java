package com.example.caloriesBurnedCalorie.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityIntakeRequest {
    private String nameActivity;
    @NotNull(message = "grams is required")
    @Min(value = 1, message = "Minimum is 1")
    @Max(value = 20000, message = "Maximum is 20000")
    private Integer quantity;
}
