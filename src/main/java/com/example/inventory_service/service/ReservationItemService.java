package com.example.inventory_service.service;

import com.example.inventory_service.exception.EmptyRequestException;
import com.example.inventory_service.model.ReservationItem;
import com.example.inventory_service.repository.ReservationItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationItemService {
    private final ReservationItemRepository reservationItemRepository;


    public void create(ReservationItem reservationItem) {
        if (reservationItem == null) throw new EmptyRequestException("Данные должны присутствовать");
        reservationItemRepository.save(reservationItem);
    }

    public List<ReservationItem> getReservationItemsForAnReservationId(int reservationId) {
        return reservationItemRepository.getReservationItemsForAnReservationId(reservationId);
    }


}
