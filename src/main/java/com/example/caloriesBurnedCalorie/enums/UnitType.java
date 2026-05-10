package com.example.caloriesBurnedCalorie.enums;

import lombok.Getter;

@Getter
public enum UnitType {
    METERS {
        public boolean isValid(int quantity) {
            return quantity <= 20000; }
    },
    REPS {
        public boolean isValid(int quantity) {
            return quantity <= 300; }
    };

    public abstract boolean isValid(int quantity);
}
