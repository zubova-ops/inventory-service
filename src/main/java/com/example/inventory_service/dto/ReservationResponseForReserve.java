package com.example.inventory_service.dto;

import com.example.inventory_service.model.Status;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationResponseForReserve {
    private Integer id;
    private int orderId;
    private Status status;
}
