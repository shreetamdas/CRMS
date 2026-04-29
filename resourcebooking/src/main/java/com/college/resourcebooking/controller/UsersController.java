package com.college.resourcebooking.controller;

import com.college.resourcebooking.entity.Users;
import com.college.resourcebooking.requests.LoginRequest;
import com.college.resourcebooking.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class UsersController {

    @Autowired
    UserService userService;

    // =========================
    // ADD USER
    // =========================
    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestBody Users user) {
        try {
            Users newUser = userService.addUser(user);
            return ResponseEntity.ok(newUser);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // =========================
    // LOGIN USER
    // =========================
    @PostMapping("/loginUser")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        try {
            Users user = userService.loginUser(request);
            return ResponseEntity.ok(user);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(e.getMessage()); // ✅ sends "Invalid credentials"
        }
    }
}