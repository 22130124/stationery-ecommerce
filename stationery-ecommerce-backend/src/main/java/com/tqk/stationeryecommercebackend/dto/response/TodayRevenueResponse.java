package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

@Data
public class TodayRevenueResponse {
    private long todayRevenue;
    private double percentChange;
}
