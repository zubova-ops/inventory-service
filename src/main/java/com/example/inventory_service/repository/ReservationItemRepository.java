package com.example.inventory_service.repository;

import com.example.inventory_service.model.ReservationItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationItemRepository extends JpaRepository<ReservationItem, Integer> {
    @Query("SELECT r.productId, r.qty FROM ReservationItem  r where r.id = :reservationId")
    List<ReservationItem> getReservationItemsForAnReservationId(int reservationId);
}
