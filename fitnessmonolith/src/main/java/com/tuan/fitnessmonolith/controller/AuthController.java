package com.tuan.fitnessmonolith.controller;

import com.tuan.fitnessmonolith.dto.LoginRequest;
import com.tuan.fitnessmonolith.dto.RegisterRequest;
import com.tuan.fitnessmonolith.entity.User;
import com.tuan.fitnessmonolith.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}