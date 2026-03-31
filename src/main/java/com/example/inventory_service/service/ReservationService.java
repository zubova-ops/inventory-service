package com.example.inventory_service.service;

import com.example.inventory_service.model.Reservation;
import com.example.inventory_service.model.Status;
import com.example.inventory_service.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository repository;

    @Transactional
    public int reserved(int orderId, Status status) {
        Reservation reservation = new Reservation();
        reservation.setOrderId(orderId);
        reservation.setStatus(status);
        reservation.setCreatedAt(LocalDateTime.now());
        reservation.setUpdatedAt(LocalDateTime.now());
        return repository.save(reservation).getId();
    }

    public Reservation getReservationForAnOrderId(int orderId) {
        return repository.getReservationForAnOrderId(orderId);
    }
}
