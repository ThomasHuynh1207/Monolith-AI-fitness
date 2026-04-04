package com.tuan.fitnessmonolith.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class ProgressResponse {

    private Double weight;

    private Double bodyFat;

    private Integer caloriesBurned;

    private Integer workoutMinutes;

    private LocalDate logDate;

}