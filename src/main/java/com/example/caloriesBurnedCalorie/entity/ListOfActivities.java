package com.example.caloriesBurnedCalorie.entity;

import com.example.caloriesBurnedCalorie.enums.UnitType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "activity")
@Builder
public class ListOfActivities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String nameActivity;
    @Column
    @Enumerated(EnumType.STRING)
    private UnitType unitType;
    @Column
    private Double calories;
}