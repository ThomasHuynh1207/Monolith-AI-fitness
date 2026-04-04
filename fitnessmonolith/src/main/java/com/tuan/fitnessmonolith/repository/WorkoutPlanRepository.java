package com.tuan.fitnessmonolith.repository;

import com.tuan.fitnessmonolith.entity.WorkoutPlan;
import com.tuan.fitnessmonolith.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {

    List<WorkoutPlan> findByUserId(Long userId); // Dùng cho GET,POST Workouts

    Optional<WorkoutPlan> findByIdAndUser(Long id, User user);
}

