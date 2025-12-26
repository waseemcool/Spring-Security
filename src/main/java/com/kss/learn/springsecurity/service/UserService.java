package com.kss.learn.springsecurity.service;

import com.kss.learn.springsecurity.dto.RegisterUserRequest;
import com.kss.learn.springsecurity.dto.UserResponse;
import com.kss.learn.springsecurity.entity.User;
import com.kss.learn.springsecurity.repository.UserDetailsRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserDetailsRepo userDetailsRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserDetailsRepo userDetailsRepo, PasswordEncoder passwordEncoder) {
        this.userDetailsRepo = userDetailsRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterUserRequest registerUserRequest) {
        //TODO - Check if user already registered
        if(userDetailsRepo.findByUsername(registerUserRequest.getUsername()).isPresent()) {
            throw new RuntimeException("User already registered");
        }

        //TODO - Set the request details to User object and Encode the Password
        User user = new User();
        user.setUsername(registerUserRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        user.setRole(registerUserRequest.getRole());

        //TODO - Save the User
        User savedUser = userDetailsRepo.save(user);
        return new UserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole().name());
    }
}