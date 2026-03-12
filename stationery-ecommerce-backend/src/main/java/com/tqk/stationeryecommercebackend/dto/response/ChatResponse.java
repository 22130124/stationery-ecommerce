package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class ChatResponse {
    private String message;
    private List<ProductResponse> products;
    private boolean related;
}
