package com.tuan.fitnessmonolith.service;

import com.tuan.fitnessmonolith.dto.UserProfileRequest;
import com.tuan.fitnessmonolith.dto.UserProfileResponse;
import com.tuan.fitnessmonolith.entity.User;
import com.tuan.fitnessmonolith.entity.UserProfile;
import com.tuan.fitnessmonolith.repository.UserProfileRepository;
import com.tuan.fitnessmonolith.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserRepository userRepository;
    private final UserProfileRepository profileRepository;

    public UserProfileResponse createProfile(Long userId, UserProfileRequest request){

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfile profile = UserProfile.builder()
                .age(request.getAge())
                .height(request.getHeight())
                .weight(request.getWeight())
                .fitnessGoal(request.getFitnessGoal())
                .activityLevel(request.getActivityLevel())
                .experienceLevel(request.getExperienceLevel())
                .gender(request.getGender())
                .user(user)
                .build();

        profileRepository.save(profile);

        return UserProfileResponse.builder()
                .age(profile.getAge())
                .height(profile.getHeight())
                .weight(profile.getWeight())
                .fitnessGoal(profile.getFitnessGoal())
                .activityLevel(profile.getActivityLevel())
                .experienceLevel(profile.getExperienceLevel())
                .gender(profile.getGender())
                .build();
    }

    public UserProfileResponse getProfileByUserId(Long userId){
        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User profile not found"));

        return UserProfileResponse.builder()
                .age(profile.getAge())
                .height(profile.getHeight())
                .weight(profile.getWeight())
                .fitnessGoal(profile.getFitnessGoal())
                .activityLevel(profile.getActivityLevel())
                .experienceLevel(profile.getExperienceLevel())
                .gender(profile.getGender())
                .build();
    }
}
