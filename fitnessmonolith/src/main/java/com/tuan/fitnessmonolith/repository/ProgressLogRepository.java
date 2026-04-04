package com.tuan.fitnessmonolith.repository;

import com.tuan.fitnessmonolith.entity.ProgressLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long> {

    List<ProgressLog> findByUserId(Long userId);

}

//Dùng cho DashBoard Chart, Weight tracking