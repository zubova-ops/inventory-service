package com.example.inventory_service.controller;

import com.example.inventory_service.dto.ReservationRequest;
import com.example.inventory_service.dto.ReservationResponse;
import com.example.inventory_service.dto.ReservationResponseForReserve;
import com.example.inventory_service.service.StockService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
public class ReservationController {
    private final StockService stockService;

    @Autowired
    public ReservationController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("internal/reservations")
    public ReservationResponseForReserve reserveProductForOrder(@RequestBody @Valid ReservationRequest request) {
        return stockService.reserveProductForOrder(request);
    }

    @GetMapping("/internal/reservations/{orderId}")
    public ReservationResponse getReservationForAnOrderId(@PathVariable @Valid int orderId) {
        return stockService.getReservationForAnOrderId(orderId);
    }

    @PostMapping("/internal/reservations/{orderId}/confirm")
    public void confirmTheReserve(@PathVariable @Valid int orderId) {
        stockService.confirmTheReserve(orderId);
    }

    @PostMapping("/internal/reservations/{orderId}/release")
    public void releaseReserve(@PathVariable @Valid int orderId) {
        stockService.releaseReserve(orderId);
    }
}
