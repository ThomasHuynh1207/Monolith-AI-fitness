package com.tuan.fitnessmonolith.service;

import com.tuan.fitnessmonolith.dto.ProgressRequest;
import com.tuan.fitnessmonolith.dto.ProgressResponse;
import com.tuan.fitnessmonolith.entity.ProgressLog;
import com.tuan.fitnessmonolith.entity.User;
import com.tuan.fitnessmonolith.repository.ProgressLogRepository;
import com.tuan.fitnessmonolith.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final ProgressLogRepository progressRepository;
    private final UserRepository userRepository;

    public ProgressResponse saveProgress(Long userId, ProgressRequest request){

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ProgressLog progress = ProgressLog.builder()
                .weight(request.getWeight())
                .bodyFat(request.getBodyFat())
                .user(user)
                .build();

        progressRepository.save(progress);

        return ProgressResponse.builder()
                .weight(progress.getWeight())
                .bodyFat(progress.getBodyFat())
                .build();
    }
}