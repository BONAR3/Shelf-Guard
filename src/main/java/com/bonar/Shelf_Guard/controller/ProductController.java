package com.bonar.Shelf_Guard.controller;

import com.bonar.Shelf_Guard.dto.proxy.ProductProxy;
import com.bonar.Shelf_Guard.dto.request.CreateProductRequest;
import com.bonar.Shelf_Guard.dto.request.UpdateProductRequest;
import com.bonar.Shelf_Guard.dto.response.ApiResponse;
import com.bonar.Shelf_Guard.service.serviceInterface.ProductService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/create")
    public ApiResponse<String> createProduct(@RequestBody CreateProductRequest payload) {
        return productService.createProduct(payload);
    }

    @PutMapping("/update")
    public ApiResponse<String> updateProduct(@RequestBody UpdateProductRequest payload) {
        return productService.updateProduct(payload);
    }

    @PatchMapping("/deactivate/{productId}")
    public ApiResponse<String> deactivateProduct(@PathVariable UUID productId) {
        return productService.deactivateProduct(productId);
    }

    @PatchMapping("/reactivate/{productId}")
    public ApiResponse<String> reactivateProduct(@PathVariable UUID productId) {
        return productService.reactivateProduct(productId);
    }

    @GetMapping("/get/{productId}")
    public ApiResponse<ProductProxy> getProductById(@PathVariable UUID productId) {
        return productService.getProductById(productId);
    }

    @GetMapping("/get/available/{businessId}")
    public ApiResponse<List<ProductProxy>> getAvailableProductsByBusinessId(@PathVariable UUID businessId) {
        return productService.getAvailableProductsByBusinessId(businessId);
    }

    @GetMapping("/get/out-of-stock/{businessId}")
    public ApiResponse<List<ProductProxy>> getOutOfStockProductsByBusinessId(@PathVariable UUID businessId) {
        return productService.getOutOfStockByBusinessId(businessId);
    }

    @GetMapping("/get/all-unactive/{businessId}")
    public ApiResponse<List<ProductProxy>> getUnactiveProductsByBusinessId(@PathVariable UUID businessId) {
        return productService.getUnactiveProductByBusinessId(businessId);
    }

}
