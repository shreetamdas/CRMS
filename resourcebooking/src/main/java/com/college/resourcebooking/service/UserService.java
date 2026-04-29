package com.college.resourcebooking.service;

import com.college.resourcebooking.entity.Role;
import com.college.resourcebooking.entity.Users;
import com.college.resourcebooking.repository.UsersRepo;
import com.college.resourcebooking.requests.LoginRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UsersRepo usersRepo;

    // =========================
    // REGISTER USER
    // =========================
    public Users addUser(Users user) {

        // ❌ Prevent admin registration
        if (user.getRole() == Role.ADMIN) {
            throw new RuntimeException("Admin cannot register");
        }

        // ❌ Prevent duplicate email
        if (usersRepo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // ✅ Save new user
        return usersRepo.save(user);
    }

    // =========================
    // LOGIN USER
    // =========================
    public Users loginUser(LoginRequest loginRequest) {

        Optional<Users> userOpt = usersRepo.findByEmail(loginRequest.getEmail());

        // ❌ If user not found → same message
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Invalid Credentials");
        }

        Users user = userOpt.get();

        // ❌ Check password + role together
        if (!user.getPassword().equals(loginRequest.getPassword()) ||
                !user.getRole().equals(loginRequest.getRole())) {

            throw new RuntimeException("Invalid Credentials");
        }

        // ✅ SUCCESS
        return user;
    }
}