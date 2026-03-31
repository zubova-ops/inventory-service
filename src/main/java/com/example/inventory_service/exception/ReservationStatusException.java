package com.example.inventory_service.exception;

public class ReservationStatusException extends RuntimeException {
    public ReservationStatusException(String message) {
        super(message);
    }
}
