package com.example.caloriesBurnedCalorie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableKafka
@EnableScheduling
@SpringBootApplication
public class CaloriesBurnedCalorieApplication {

	public static void main(String[] args) {
		SpringApplication.run(CaloriesBurnedCalorieApplication.class, args);
	}

}
