package com.example.inventory_service.repository;

import com.example.inventory_service.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    @Query("FROM Reservation r WHERE r.orderId = :orderId")
    Reservation getReservationForAnOrderId(int orderId);
}
