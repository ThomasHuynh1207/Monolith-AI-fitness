package com.tuan.fitnessmonolith.controller;

import com.tuan.fitnessmonolith.dto.ProgressRequest;
import com.tuan.fitnessmonolith.dto.ProgressResponse;
import com.tuan.fitnessmonolith.service.ProgressService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PostMapping("/{userId}")
    public ProgressResponse saveProgress(
            @PathVariable Long userId,
            @RequestBody ProgressRequest request
    ){
        return progressService.saveProgress(userId, request);
    }
}