package com.tuan.fitnessmonolith.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class WorkoutPlanRequest {

    @NotBlank(message = "Plan content must not be empty")
    @Size(max = 5000, message = "Plan content must be less than 5000 characters")
    private String planContent;

    private String title;

    private String goal;
}