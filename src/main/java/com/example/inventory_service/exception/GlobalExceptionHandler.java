package com.example.inventory_service.exception;

import com.example.inventory_service.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotEnoughStockException.class)
    public ResponseEntity<ApiErrorResponse> handleNotEnoughStock(NotEnoughStockException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiErrorResponse.builder()
                        .code("NOT_ENOUGH_STOCK")
                        .message(exception.getMessage())
                        .build());
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalStock(ProductNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiErrorResponse.builder()
                        .code("PRODUCT_NOT_FOUND")
                        .message(exception.getMessage())
                        .build());
    }

    @ExceptionHandler(EmptyRequestException.class)
    public ResponseEntity<ApiErrorResponse> handleEmptyRequest(EmptyRequestException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiErrorResponse.builder()
                        .code("VALIDATION_ERROR")
                        .message(exception.getMessage())
                        .build());
    }

    @ExceptionHandler(ReservationNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleReservationNotFound(ReservationNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiErrorResponse.builder()
                        .code("RESERVATION_NOT_FOUND")
                        .message(exception.getMessage())
                        .build());


    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleOrderNotFound(OrderNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiErrorResponse.builder()
                        .code("ORDER_NOT_FOUND")
                        .message(exception.getMessage())
                        .build());
    }

    @ExceptionHandler(InternalErrorException.class)
    public ResponseEntity<ApiErrorResponse> handleInternalError(InternalErrorException exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiErrorResponse.builder()
                        .code("INTERNAL_ERROR")
                        .message(exception.getMessage())
                        .build());
    }

    @ExceptionHandler(ReservationStatusException.class)
    public ResponseEntity<ApiErrorResponse> handleReservationStatus(ReservationStatusException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiErrorResponse.builder()
                        .code("RESERVATION_STATUS_INVALID")
                        .message(exception.getMessage())
                        .build());
    }
}
