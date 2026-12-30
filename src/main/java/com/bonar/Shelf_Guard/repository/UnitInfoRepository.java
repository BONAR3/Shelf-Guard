package com.bonar.Shelf_Guard.repository;

import com.bonar.Shelf_Guard.dto.proxy.ProductProxy;
import com.bonar.Shelf_Guard.entities.Product;
import com.bonar.Shelf_Guard.entities.UnitInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface UnitInfoRepository extends JpaRepository<UnitInfo, UUID> {
        Optional<UnitInfo> findByProduct(Product product);

        @Query("SELECT new com.bonar.Shelf_Guard.dto.proxy.ProductProxy(" +
                "p.id, p.name, p.sku, u.singleUnitName, u.bundleUnitName, u.singleUnitBasePrice, " +
                "u.bundleBasePrice, p.stockQuantity, p.available, p.active) " +
                "FROM Product p JOIN UnitInfo u ON p.id = u.product.id " +
                "WHERE p.business.id = :businessId AND p.active = :active")
        List<ProductProxy> findByProduct_BusinessIdAndProduct_Active(UUID businessId, boolean active);

        @Query("SELECT new com.bonar.Shelf_Guard.dto.proxy.ProductProxy(" +
                "p.id, p.name, p.sku, u.singleUnitName, u.bundleUnitName, u.singleUnitBasePrice, " +
                "u.bundleBasePrice, p.stockQuantity, p.available, p.active) " +
                "FROM Product p JOIN UnitInfo u ON p.id = u.product.id " +
                "WHERE p.id = :productId")
        Optional<ProductProxy> findByProduct_Id(UUID productId);

        @Query("SELECT new com.bonar.Shelf_Guard.dto.proxy.ProductProxy(" +
                "p.id, p.name, p.sku, u.singleUnitName, u.bundleUnitName, u.singleUnitBasePrice, " +
                "u.bundleBasePrice, p.stockQuantity, p.available, p.active) " +
                "FROM Product p JOIN UnitInfo u ON p.id = u.product.id " +
                "WHERE p.id = :businessId AND p.available = :available")
        List<ProductProxy> findByProduct_BusinessIdAndProduct_Available(UUID businessId, boolean available);
}

