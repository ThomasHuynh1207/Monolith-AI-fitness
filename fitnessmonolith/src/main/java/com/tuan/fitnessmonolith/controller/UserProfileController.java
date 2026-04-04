package com.tuan.fitnessmonolith.controller;

import com.tuan.fitnessmonolith.dto.UserProfileResponse;
import com.tuan.fitnessmonolith.dto.UserProfileRequest;
import com.tuan.fitnessmonolith.service.UserProfileService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService profileService;

    @PostMapping("/{userId}")
    public UserProfileResponse createProfile(
            @PathVariable Long userId,
            @RequestBody UserProfileRequest request
    ){
        return profileService.createProfile(userId, request);
    }

    @GetMapping("/{userId}")
    public UserProfileResponse getProfile(@PathVariable Long userId) {
        return profileService.getProfileByUserId(userId);
    }
}
