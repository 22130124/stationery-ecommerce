package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

@Data
public class OrderDetailResponse {
    private OrderResponse order;
    private ProfileResponse profile;
}
