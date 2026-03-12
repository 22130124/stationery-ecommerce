package com.tqk.stationeryecommercebackend.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class AddOrderRequest {
    private List<AddOrderItemRequest> orderItems;
}
