package com.bonar.Shelf_Guard.service.implementation;

import com.bonar.Shelf_Guard.dto.proxy.ProductProxy;
import com.bonar.Shelf_Guard.dto.request.CreateProductRequest;
import com.bonar.Shelf_Guard.dto.request.UpdateProductRequest;
import com.bonar.Shelf_Guard.dto.response.ApiResponse;
import com.bonar.Shelf_Guard.entities.*;
import com.bonar.Shelf_Guard.exceptions.BadRequestException;
import com.bonar.Shelf_Guard.repository.BusinessRepository;
import com.bonar.Shelf_Guard.repository.ProductRepository;
import com.bonar.Shelf_Guard.repository.UnitInfoRepository;
import com.bonar.Shelf_Guard.service.serviceInterface.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UnitInfoRepository unitInfoRepository;
    private final BusinessRepository businessRepository;

    @Override
    public ApiResponse<String> createProduct(CreateProductRequest product) {
        boolean available = product.stockQuantityInSingleUnits() > 0;
        Business business = businessRepository.findById(product.businessId())
                .orElseThrow(() -> new BadRequestException("Business not found."));

        Optional<Product> existingProduct = productRepository.findByName(product.productName());

        if(existingProduct.isPresent())
            throw new BadRequestException("Product with name '" + product.productName() + "' already exists.");

        Product newProduct = Product.builder()
                .business(business)
                .name(product.productName())
                .sku(product.sku())
                .active(true)
                .stockQuantity(product.stockQuantityInSingleUnits())
                .available(available)
                .build();
        Product savedProduct = productRepository.save(newProduct);

        UnitInfo unitInfo = UnitInfo.builder()
                .product(savedProduct)
                .singleUnitName(product.singleUnitName())
                .singleUnitBasePrice(product.singleUnitBasePrice())
                .bundleUnitName(product.bundleUnitName())
                .bundleUnitQuantity(product.bundleUnitQuantity())
                .bundleBasePrice(product.bundleBasePrice())
                .build();
        unitInfoRepository.save(unitInfo);

        return ApiResponse.<String>builder()
                .statusCode(HttpStatus.CREATED)
                .message("SUCCESS")
                .data("Product created successfully.")
                .build();
    }

    @Override
    public ApiResponse<String> updateProduct(UpdateProductRequest payload) {

        Product product = productRepository.findById(payload.productId())
                .orElseThrow(() -> new BadRequestException("Product not found."));

        if(!product.isActive())
            throw new BadRequestException("Reactive product before updating.");

        product.setName(payload.productName());
        product.setSku(payload.sku());
        product.setStockQuantity(payload.stockQuantityInSingleUnits());
        product.setAvailable(payload.stockQuantityInSingleUnits() > 0);
        product.setUpdatedAt(Instant.now());
        productRepository.save(product);

        UnitInfo unitInfo = unitInfoRepository.findByProduct(product)
                .orElseThrow(() -> new BadRequestException("Unit info not found for the product."));

        unitInfo.setSingleUnitName(payload.singleUnitName());
        unitInfo.setSingleUnitBasePrice(payload.singleUnitBasePrice());
        unitInfo.setBundleUnitName(payload.bundleUnitName());
        unitInfo.setBundleUnitQuantity(payload.bundleUnitQuantity());
        unitInfo.setBundleBasePrice(payload.bundleBasePrice());
        unitInfoRepository.save(unitInfo);

        return ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data("Product updated successfully.")
                .build();
    }

    @Override
    public ApiResponse<String> deactivateProduct(UUID productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new BadRequestException("Product not found."));

        if(!product.isActive())
            throw new BadRequestException("Product is already deactivated.");

        product.setActive(false);
        productRepository.save(product);

        return ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data("Product deactivated successfully.")
                .build();
    }

    @Override
    public ApiResponse<String> reactivateProduct(UUID productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new BadRequestException("Product not found."));

        if(product.isActive())
            throw new BadRequestException("Product is already active.");

        product.setActive(true);
        productRepository.save(product);

        return ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data("Product reactivated successfully.")
                .build();
    }

    @Override
    public ApiResponse<ProductProxy> getProductById(UUID productId) {

       ProductProxy product = unitInfoRepository.findByProduct_Id(productId)
                .orElseThrow(() -> new BadRequestException("Product not found."));

        return ApiResponse.<ProductProxy>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data(product)
                .build();
    }

    @Override
    public ApiResponse<List<ProductProxy>> getAvailableProductsByBusinessId(UUID businessId) {
        List<ProductProxy> products = unitInfoRepository.findByProduct_BusinessIdAndProduct_Available(businessId, true);

        if (products.isEmpty()) throw
                new BadRequestException("No available products found for the business.");

        return ApiResponse.<List<ProductProxy>>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data(products)
                .build();
    }

    @Override
    public ApiResponse<List<ProductProxy>> getOutOfStockByBusinessId(UUID businessId) {
        List<ProductProxy> products = unitInfoRepository.findByProduct_BusinessIdAndProduct_Available(businessId, false);

        if (products.isEmpty()) throw
                new BadRequestException("No out-of-stock products found for the business.");

        return ApiResponse.<List<ProductProxy>>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data(products)
                .build();
    }

    @Override
    public ApiResponse<List<ProductProxy>> getUnactiveProductByBusinessId(UUID businessId) {

        List<ProductProxy> products = unitInfoRepository.findByProduct_BusinessIdAndProduct_Active(businessId, false);

        if (products.isEmpty()) throw
                new BadRequestException("No unactive products found for the business.");

        return ApiResponse.<List<ProductProxy>>builder()
                .statusCode(HttpStatus.OK)
                .message("SUCCESS")
                .data(products)
                .build();
    }
}
