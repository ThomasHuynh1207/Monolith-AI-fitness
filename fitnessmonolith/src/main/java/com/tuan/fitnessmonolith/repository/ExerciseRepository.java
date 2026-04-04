package com.tuan.fitnessmonolith.repository;

import com.tuan.fitnessmonolith.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    List<Exercise> findByMuscleGroup(String muscleGroup);

}

// Dùng cho excercise Library