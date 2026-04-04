package com.tuan.fitnessmonolith.service;

import com.tuan.fitnessmonolith.dto.LoginRequest;
import com.tuan.fitnessmonolith.dto.RegisterRequest;
import com.tuan.fitnessmonolith.entity.User;
import com.tuan.fitnessmonolith.repository.UserRepository;
import com.tuan.fitnessmonolith.security.JwtUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // ======================
    // REGISTER
    // ======================

    public User register(RegisterRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        return userRepository.save(user);
    }

    // ======================
    // LOGIN
    // ======================

    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }

    // ======================
    // GET USER BY ID
    // ======================

    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ======================
    // GET ALL USERS
    // ======================

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    // ======================
    // DELETE USER
    // ======================

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
}