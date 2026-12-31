package com.bonar.Shelf_Guard.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateProductRequest(@NotNull UUID productId,
                                   String productName,
                                   String sku,
                                   int stockQuantityInSingleUnits,
                                   String singleUnitName,
                                   BigDecimal singleUnitBasePrice,
                                   String bundleUnitName,
                                   int bundleUnitQuantity,
                                   BigDecimal bundleBasePrice) {
}
