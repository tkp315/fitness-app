package com.fitness.userservice.userservices;

import org.springframework.stereotype.Service;

import com.fitness.userservice.UserRepository;
import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.models.User;


import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository repository;

    public UserResponse register(RegisterRequest request) {
        User user = new User();

        if (repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User with this email already exists!");
        }

        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setAge(request.getAge());
        user.setPassword(request.getPassword());
        // String encryptedPassword = PasswordUtil.hashPassword(request.getPassword());
        // user.setPassword(encryptedPassword);

        User savedUser = repository.save(user);
        UserResponse userResponse = new UserResponse();

        userResponse.setId(savedUser.getId());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setName(savedUser.getName());
        userResponse.setRole(savedUser.getRole());
        userResponse.setAge(savedUser.getAge());

        return userResponse;
    }

    public UserResponse getProfile(String userId) {
        if (userId == null) {
            throw new RuntimeException("User id not found");
        }
        User user = repository.findById(userId).orElse(null);
        UserResponse userResponse = new UserResponse();

        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setName(user.getName());
        userResponse.setRole(user.getRole());
        userResponse.setAge(user.getAge());

        return userResponse;

    }
}
