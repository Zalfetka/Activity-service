package com.example.caloriesBurnedCalorie.dto;

import com.example.caloriesBurnedCalorie.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityEvent {
    private String eventId;
    private LocalDateTime timestamp;
    private Long userId;
    private Double calories;
    private Integer version;
    private Status status;
}
