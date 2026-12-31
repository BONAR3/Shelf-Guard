package com.bonar.Shelf_Guard.service.serviceInterface;

import com.bonar.Shelf_Guard.dto.proxy.ProductProxy;
import com.bonar.Shelf_Guard.dto.request.CreateProductRequest;
import com.bonar.Shelf_Guard.dto.request.UpdateProductRequest;
import com.bonar.Shelf_Guard.dto.response.ApiResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ApiResponse<String> createProduct(CreateProductRequest product);
    ApiResponse<String> updateProduct(UpdateProductRequest payload);
    ApiResponse<String> deactivateProduct(UUID productId);
    ApiResponse<String> reactivateProduct(UUID productId);
    ApiResponse<ProductProxy> getProductById(UUID productId);
    ApiResponse<List<ProductProxy>> getAvailableProductsByBusinessId(UUID businessId);
    ApiResponse<List<ProductProxy>> getOutOfStockByBusinessId(UUID businessId);

    ApiResponse<List<ProductProxy>> getUnactiveProductByBusinessId(UUID businessId);
}
