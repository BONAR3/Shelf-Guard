package com.bonar.Shelf_Guard.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "product")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "business_id", nullable = false)
    private Business business;

    @Column(nullable = false)
    private String name;

    private String sku; // optional barcode/stock-keeping unit, useful once you add scanning

//    @Column(nullable = false, precision = 12, scale = 2)
//    private BigDecimal costPrice; // what the business pays to acquire it

    @Column(nullable = false)
    private boolean active; // soft-disable a discontinued product instead of deleting it

    private int stockQuantity; // useful for inventory tracking

    private boolean available; // Shows if stock is available or hide products that are out of stock

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
