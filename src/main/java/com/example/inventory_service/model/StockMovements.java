package com.example.inventory_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "stock_movements")
public class StockMovements {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer productId;

    @Column(name = "movement_type")
    @NotEmpty
    private MovementType movementType;

    @Column(name = "qty")
    @NotEmpty
    private int qty;

    private Integer orderId;

    @Column(name = "status")
    @NotEmpty
    private Status status;

    @Column(name = "created_at")
    @NotEmpty
    private LocalDateTime createdAt;

    @Column(name = "comment")
    @NotEmpty
    private String comment;

    public StockMovements(Integer productId, MovementType movementType, int qty,
                          Integer orderId, Status status, LocalDateTime createdAt, String comment) {
        this.productId = productId;
        this.movementType = movementType;
        this.qty = qty;
        this.orderId = orderId;
        this.status = status;
        this.createdAt = createdAt;
        this.comment = comment;
    }
}
