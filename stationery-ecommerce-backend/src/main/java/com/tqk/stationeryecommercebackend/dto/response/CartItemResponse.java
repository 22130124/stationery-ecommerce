package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

@Data
public class CartItemResponse {
    private Integer id;
    private Integer productId;
    private Integer variantId;
    private ProductResponse product;
    private Double finalPrice;
    private int quantity;
}
