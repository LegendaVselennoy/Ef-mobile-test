package com.example.bankcards.entity.enumerate;

public enum CardStatus {
    ACTIVE, BLOCKED, EXPIRED;

    public boolean isOperational() {
        return this == ACTIVE;
    }
}