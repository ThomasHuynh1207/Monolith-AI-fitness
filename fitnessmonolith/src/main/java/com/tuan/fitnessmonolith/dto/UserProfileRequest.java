package com.tuan.fitnessmonolith.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileRequest {

    private Integer age;

    private String gender;

    private Double height;

    private Double weight;

    private String fitnessGoal;

    private String experienceLevel;

    private String activityLevel;
}