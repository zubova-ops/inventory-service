package com.example.inventory_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "stocks")
public class Stock {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer productId;

    @Column(name = "available_qty")
    @NotEmpty
    private int availableQty;

    @Column(name = "reserved_qty")
    @NotEmpty
    private int reservedQty;

    @Column(name = "version")
    @NotEmpty
    private int version;

    @Column(name = "updated_at")
    @NotEmpty
    private LocalDateTime updatedAt;

    public Stock(Integer productId, int availableQty, int reservedQty, int version, LocalDateTime updatedAt) {
        this.productId = productId;
        this.availableQty = availableQty;
        this.reservedQty = reservedQty;
        this.version = version;
        this.updatedAt = updatedAt;
    }

    public Stock() {
    }
}
