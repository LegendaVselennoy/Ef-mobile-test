package com.example.bankcards.exception;

public class InvalidTokenTypeException extends RuntimeException{
    public InvalidTokenTypeException(String message) {
        super(message);
    }
}