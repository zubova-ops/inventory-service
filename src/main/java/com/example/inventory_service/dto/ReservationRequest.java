package com.example.inventory_service.dto;

import com.example.inventory_service.model.ReservationItem;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequest {
    private Integer orderId;
    private List<ReservationItemRequest> reservationItems;

    @Getter
    @AllArgsConstructor
    public static class ReservationItemRequest{
        private Integer productId;
        @Min(1)
        private Integer qty;
    }
}
