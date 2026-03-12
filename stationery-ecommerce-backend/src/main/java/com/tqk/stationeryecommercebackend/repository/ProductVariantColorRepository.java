package com.tqk.stationeryecommercebackend.repository;

import com.tqk.stationeryecommercebackend.model.ProductVariant;
import com.tqk.stationeryecommercebackend.model.ProductVariantColor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductVariantColorRepository extends JpaRepository<ProductVariantColor,Integer> {
    List<ProductVariantColor> findByVariant(ProductVariant existingVariant);
}
