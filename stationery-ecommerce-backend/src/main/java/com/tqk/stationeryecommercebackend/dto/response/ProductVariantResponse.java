package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductVariantResponse {
    private Integer id;
    private String name;
    private Double basePrice;
    private Double discountPrice;
    private boolean activeStatus;
    private boolean defaultStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<ProductImageResponse> images;
    private List<ProductVariantColorResponse> colors;
    private Integer stock;
    private ProductImageResponse defaultImage;
}
