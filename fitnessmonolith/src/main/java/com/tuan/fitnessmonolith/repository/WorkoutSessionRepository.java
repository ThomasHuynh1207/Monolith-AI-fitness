package com.tuan.fitnessmonolith.repository;

import com.tuan.fitnessmonolith.entity.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

    List<WorkoutSession> findByUserId(Long userId);

}

// Dùng cho History workout, Calo Burned