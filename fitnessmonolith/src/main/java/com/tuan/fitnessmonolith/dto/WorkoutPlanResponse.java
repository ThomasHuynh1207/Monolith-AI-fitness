package com.tuan.fitnessmonolith.dto;

import lombok.Builder;
import lombok.Data;


import java.time.LocalDateTime;

@Data
@Builder
public class WorkoutPlanResponse {

    private Long id;
    private String title;
    private String planContent;
    private String goal;
    private LocalDateTime createdAt;
}