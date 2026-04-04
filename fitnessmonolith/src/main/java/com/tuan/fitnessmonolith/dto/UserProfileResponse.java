package com.tuan.fitnessmonolith.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileResponse {

    private Integer age;

    private String gender;

    private Double height;

    private Double weight;

    private String fitnessGoal;

    private String activityLevel;

    private String experienceLevel;

}