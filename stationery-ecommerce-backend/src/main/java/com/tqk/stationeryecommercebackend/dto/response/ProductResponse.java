package com.tqk.stationeryecommercebackend.dto.response;

import com.tqk.stationeryecommercebackend.model.Product;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class ProductResponse {
    private Integer id;
    private String code;
    private String name;
    private String description;
    private CategoryResponse category;
    private SupplierResponse supplier;
    private BrandResponse brand;
    private String origin;
    private String slug;
    private double rating;
    private Product.ProductStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<ProductVariantResponse> variants = new ArrayList<>();
    private ProductVariantResponse defaultVariant;
    private ProductImageResponse defaultImage;
    private int totalStock;
}
