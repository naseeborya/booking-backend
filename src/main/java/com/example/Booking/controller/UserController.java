package com.example.Booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.Booking.entity.User;
import com.example.Booking.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // GET /api/users → list all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // GET /api/users/{id} → get one user
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // PUT /api/users/{id} → update all fields
    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User updatedUser
    ) {
        return userService.updateUser(id, updatedUser);
    }

    // PATCH /api/users/{id} → update some fields
    @PatchMapping("/{id}")
    public User patchUser(
            @PathVariable Long id,
            @RequestBody User updatedUser
    ) {
        return userService.patchUser(id, updatedUser);
    }

    // DELETE /api/users/{id} → delete user
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
