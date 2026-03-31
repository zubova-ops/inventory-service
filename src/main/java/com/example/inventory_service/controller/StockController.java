package com.example.inventory_service.controller;

import com.example.inventory_service.dto.StockMovementsRequest;
import com.example.inventory_service.dto.StockResponse;
import com.example.inventory_service.service.StockService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
public class StockController {
    private final StockService stockService;

    @Autowired
    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("/stocks/inbound")
    public void productComeToTheStock(@RequestBody @Valid StockMovementsRequest request) {
        stockService.productComeToTheStock(request);
    }

    @GetMapping("/stocks/{productId}")
    public StockResponse getAvailableProductById(@PathVariable Integer productId) {
        return stockService.getAvailableProductById(productId);
    }

    @GetMapping("/stocks/{productIds}")
    public List<StockResponse> getAvailableProductByIds(@PathVariable List<Integer> productIds) {
        return stockService.getAvailableProductByIds(productIds);
    }
}
