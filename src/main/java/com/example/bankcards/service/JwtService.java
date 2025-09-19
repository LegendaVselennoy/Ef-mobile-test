package com.example.bankcards.service;

public interface JwtService {
    String refreshToken(String request);

    String generateAccessToken(Long user);

    String generateRefreshToken(Long user);
}