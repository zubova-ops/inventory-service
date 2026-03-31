package com.example.inventory_service.repository;

import com.example.inventory_service.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Integer> {

    @Query("UPDATE Stock s SET s.reservedQty = s.reservedQty + :qty,  " +
            "s.availableQty = s.availableQty - :qty " +
            "WHERE s.availableQty >= :qty AND s.productId = :productId")
    int reservedProduct(int productId, int qty);

    Optional<Stock> findStockByProductId(Integer productId);
}
