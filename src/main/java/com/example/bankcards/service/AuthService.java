package com.example.bankcards.service;

import com.example.bankcards.dto.LoginRequest;
import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.entity.User;
import jakarta.validation.Valid;

public interface AuthService {
    User login(@Valid LoginRequest request);
    User register(@Valid RegisterRequest request);
}