package com.tuan.fitnessmonolith.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer age;

    private String gender;

    private Double height;

    private Double weight;

    private String fitnessGoal;

    private String activityLevel;

    private String experienceLevel;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}