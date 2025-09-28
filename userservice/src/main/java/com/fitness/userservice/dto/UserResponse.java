package com.fitness.userservice.dto;

import java.time.LocalDateTime;

import com.fitness.userservice.models.UserRole;

import lombok.Data;

@Data
public class UserResponse {
    private String id;
    private String name;
    private String password;

    private String email;
    private Integer age;

    private UserRole role = UserRole.USER;

    private LocalDateTime createdAt;

    private LocalDateTime upDateTime;

}
