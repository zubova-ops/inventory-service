package com.example.inventory_service.service;

import com.example.inventory_service.dto.StockMovementsRequest;
import com.example.inventory_service.exception.EmptyRequestException;
import com.example.inventory_service.model.MovementType;
import com.example.inventory_service.model.StockMovements;
import com.example.inventory_service.repository.StockMovementsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class StockMovementsService {
    private final StockMovementsRepository repository;

    @Autowired
    public StockMovementsService(StockMovementsRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void createWithRequest(StockMovementsRequest request) {
        StockMovements stockMovements = new StockMovements();
        stockMovements.setProductId(request.getProductId());
        stockMovements.setMovementType(MovementType.INBOUND);
        stockMovements.setQty(request.getQty());
        stockMovements.setComment(request.getComment());
        stockMovements.setCreatedAt(LocalDateTime.now());
        repository.save(stockMovements);
    }

    public void create(StockMovements stockMovements) {
        if (stockMovements == null) throw new EmptyRequestException("Данные должны присутствовать");
        repository.save(stockMovements);
    }
}
