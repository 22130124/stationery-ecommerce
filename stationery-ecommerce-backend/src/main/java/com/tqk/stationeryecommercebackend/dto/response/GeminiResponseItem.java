package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class GeminiResponseItem {
    private Integer brandId;
    private List<String> colors;
    private Integer priceMin;
    private Integer priceMax;
    private List<String> extras;
    private Integer categoryId;
}
