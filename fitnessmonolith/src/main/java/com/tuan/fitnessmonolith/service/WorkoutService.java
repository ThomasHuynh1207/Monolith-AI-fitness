package com.tuan.fitnessmonolith.service;

import com.tuan.fitnessmonolith.dto.WorkoutPlanRequest;
import com.tuan.fitnessmonolith.dto.WorkoutPlanResponse;
import com.tuan.fitnessmonolith.entity.User;
import com.tuan.fitnessmonolith.entity.WorkoutPlan;
import com.tuan.fitnessmonolith.repository.UserRepository;
import com.tuan.fitnessmonolith.repository.WorkoutPlanRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutPlanRepository workoutPlanRepository;
    private final UserRepository userRepository;

    public WorkoutPlanResponse createWorkout(Long userId, WorkoutPlanRequest request){

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        WorkoutPlan workout = WorkoutPlan.builder()
                .title(request.getTitle())
                .planContent(request.getPlanContent())
                .goal(request.getGoal())
                .user(user)
                .createdAt(LocalDateTime.now())
                .build();

        workoutPlanRepository.save(workout);

        return WorkoutPlanResponse.builder()
                .id(workout.getId())
                .title(workout.getTitle())
                .goal(workout.getGoal())
                .planContent(workout.getPlanContent())
                .createdAt(workout.getCreatedAt())
                .build();
    }

    public List<WorkoutPlanResponse> getUserWorkouts(Long userId){


        
    return workoutPlanRepository.findByUserId(userId)
            .stream()
            .map(workout -> WorkoutPlanResponse.builder()
                    .id(workout.getId())
                    .title(workout.getTitle())
                    .goal(workout.getGoal())
                    .planContent(workout.getPlanContent())
                    .createdAt(workout.getCreatedAt())
                    .build())
            .collect(Collectors.toList());

    }

}