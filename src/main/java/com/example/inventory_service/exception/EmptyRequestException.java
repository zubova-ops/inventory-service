package com.example.inventory_service.exception;

public class EmptyRequestException extends RuntimeException{
    public EmptyRequestException(String message) {
        super(message);
    }
}
