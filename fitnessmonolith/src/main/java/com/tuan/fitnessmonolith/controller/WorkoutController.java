package com.tuan.fitnessmonolith.controller;

import com.tuan.fitnessmonolith.service.WorkoutService;
import com.tuan.fitnessmonolith.dto.WorkoutPlanRequest;
import com.tuan.fitnessmonolith.dto.WorkoutPlanResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @PostMapping("/{userId}")
    public ResponseEntity<WorkoutPlanResponse> createWorkout(
            @PathVariable Long userId,
            @RequestBody @Valid WorkoutPlanRequest request
    ){
        WorkoutPlanResponse response = workoutService.createWorkout(userId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<WorkoutPlanResponse>> getWorkouts(
            @PathVariable Long userId
    ){
        return ResponseEntity.ok(workoutService.getUserWorkouts(userId));
    }
}