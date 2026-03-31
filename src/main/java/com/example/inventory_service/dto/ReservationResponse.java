package com.example.inventory_service.dto;

import com.example.inventory_service.model.ReservationItem;
import com.example.inventory_service.model.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponse {
    private Integer id;
    private Integer orderId;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer reservationId;
    private List<ReservationItem> reservationItemList;

}
