package com.example.bankcards.dto;

import com.example.bankcards.entity.enumerate.CardActionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CardActionRequestCreateDTO(
        @Size(max = 500, message = "User comment must not exceed 500 characters")
        @Pattern(
                regexp = "^[a-zA-Zа-яА-Я0-9 ,\\.\\-!?()\"'\\n\\r]*$",
                message = "User comment contains invalid characters"
        )
        String userComment,
        @NotNull(message = "Action type must be specified")
        CardActionType action
) {}