package com.tqk.stationeryecommercebackend.dto.request;

import lombok.Data;

@Data
public class UpdateInventoryRequest {
    private Integer variantId;
    private Integer quantity;
}
