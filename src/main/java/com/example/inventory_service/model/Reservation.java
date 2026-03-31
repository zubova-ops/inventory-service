package com.example.inventory_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private Integer orderId;

    @Column(name = "status")
    @NotEmpty
    private Status status;

    @Column(name = "created_at")
    @NotEmpty
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @NotEmpty
    private LocalDateTime updatedAt;

    public Reservation(Integer orderId, Status status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.orderId = orderId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Reservation() {
    }
}
