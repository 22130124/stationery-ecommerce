package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

@Data
public class TodayOrdersResponse {
    private long todayOrders;
    private double percentChange;
}
