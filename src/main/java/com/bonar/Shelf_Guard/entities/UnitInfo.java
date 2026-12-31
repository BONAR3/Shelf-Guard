package com.bonar.Shelf_Guard.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UnitInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private String singleUnitName;

    private final int singleUnitQuantity = 1;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal singleUnitBasePrice;

    private String bundleUnitName;

    private int bundleUnitQuantity;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal bundleBasePrice;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
