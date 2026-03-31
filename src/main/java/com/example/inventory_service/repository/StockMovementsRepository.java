package com.example.inventory_service.repository;

import com.example.inventory_service.model.StockMovements;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockMovementsRepository extends JpaRepository<StockMovements, Integer> {
}
