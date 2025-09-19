package com.example.bankcards.dto;

import com.example.bankcards.entity.enumerate.Role;

public record UserDto(
        Long id,
        String username,
        String email,
        Role role
) {}