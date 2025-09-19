package com.example.bankcards.exception;

public class RequestNotFountException extends RuntimeException{
    public RequestNotFountException(String message) {
        super(message);
    }
}