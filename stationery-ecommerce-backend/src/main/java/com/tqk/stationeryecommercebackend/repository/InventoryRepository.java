package com.tqk.stationeryecommercebackend.repository;

import com.tqk.stationeryecommercebackend.model.Inventory;
import com.tqk.stationeryecommercebackend.model.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
    Inventory findByProductVariant(ProductVariant productVariant);

    @Query(value = """
                SELECT i.stock
                FROM inventory i
                WHERE variant_id = :variantId
                FOR UPDATE
            """, nativeQuery = true)
    Integer findStockForUpdate(@Param("variantId") Integer variantId);

    @Modifying
    @Query(value = """
                UPDATE inventory
                SET stock = stock - :quantity
                WHERE variant_id = :variantId
                AND stock >= :quantity
            """, nativeQuery = true)
    void decreaseStock(@Param("variantId") Integer variantId,@Param("quantity") Integer quantity);

    @Modifying
    @Query(value = """
                UPDATE inventory
                SET stock = stock + :quantity
                WHERE variant_id = :variantId
            """, nativeQuery = true)
    void increaseStock(@Param("variantId") Integer variantId,@Param("quantity") Integer quantity);
}