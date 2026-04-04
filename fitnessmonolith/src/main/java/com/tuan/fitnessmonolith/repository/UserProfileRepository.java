package com.tuan.fitnessmonolith.repository;

import com.tuan.fitnessmonolith.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByUserId(Long userId);

}
// Dùng cho profile page, Onboarding