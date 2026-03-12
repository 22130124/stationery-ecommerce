package com.tqk.stationeryecommercebackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RevenuePointResponse {
    private String label;
    private long revenue;
}
