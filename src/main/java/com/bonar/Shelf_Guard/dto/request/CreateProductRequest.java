package com.bonar.Shelf_Guard.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateProductRequest(@NotNull UUID businessId,
                                   @NotEmpty String productName,
                                   String sku,
                                   @NotEmpty int stockQuantityInSingleUnits,
                                   @NotEmpty String singleUnitName,
                                   @NotEmpty BigDecimal singleUnitBasePrice,
                                   @NotEmpty String bundleUnitName,
                                   @NotEmpty int bundleUnitQuantity,
                                   @NotEmpty BigDecimal bundleBasePrice) {
}
