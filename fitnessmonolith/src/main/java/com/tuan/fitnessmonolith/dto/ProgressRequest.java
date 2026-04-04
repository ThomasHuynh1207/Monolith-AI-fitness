package com.tuan.fitnessmonolith.dto;

import lombok.Data;

@Data
public class ProgressRequest {

    private Double weight;

    private Double bodyFat;

    private Integer caloriesBurned;

    private Integer workoutMinutes;

}