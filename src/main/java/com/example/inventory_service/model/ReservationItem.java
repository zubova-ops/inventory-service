package com.example.inventory_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "reservation_items")
public class ReservationItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private Integer reservationId;

    private Integer productId;

    @Column(name = "qty")
    @NotEmpty
    private int qty;

    public ReservationItem(Integer reservationId, Integer productId, int qty) {
        this.reservationId = reservationId;
        this.productId = productId;
        this.qty = qty;
    }
}
