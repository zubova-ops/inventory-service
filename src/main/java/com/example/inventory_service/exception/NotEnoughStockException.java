package com.example.inventory_service.exception;

public class NotEnoughStockException extends RuntimeException{
    public NotEnoughStockException(int productId) {
        super("Недостаточно остатка по productId= " + productId);
    }
}
