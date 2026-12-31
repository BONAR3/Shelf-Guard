package com.bonar.Shelf_Guard.dto.proxy;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ProductProxy {
    private UUID id;
    private String name;
    private String sku;
    private String singleUnitName;
    private String bundleUnitName;
    private BigDecimal singleUnitBasePrice;
    private BigDecimal bundleBasePrice;
    private int stockQuantity;
    private boolean available;
    private boolean active;

    public ProductProxy(UUID id, String name, String sku, String singleUnitName, String bundleUnitName,
                        BigDecimal singleUnitBasePrice, BigDecimal bundleBasePrice, int stockQuantity,
                        boolean available, boolean active) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.singleUnitName = singleUnitName;
        this.bundleUnitName = bundleUnitName;
        this.singleUnitBasePrice = singleUnitBasePrice;
        this.bundleBasePrice = bundleBasePrice;
        this.stockQuantity = stockQuantity;
        this.available = available;
        this.active = active;
    }
}