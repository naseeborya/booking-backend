package com.example.Booking.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Booking.dto.LoginRequest;
import com.example.Booking.dto.RegisterRequest;
import com.example.Booking.entity.Role;
import com.example.Booking.entity.User;
import com.example.Booking.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
      private final PasswordEncoder passwordEncoder; 

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {

          User user = User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .phone(request.getPhone())
            .password(request.getPassword())
            // use role from request if provided, default to CUSTOMER
            .role(request.getRole() != null ? request.getRole() : Role.CUSTOMER)
            .build();

        return userService.createUser(user);
    }

      @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        User user = userService.getUserByEmail(request.getEmail());

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }




}
