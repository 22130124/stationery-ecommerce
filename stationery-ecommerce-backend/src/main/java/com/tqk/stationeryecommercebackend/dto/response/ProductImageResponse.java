package com.tqk.stationeryecommercebackend.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductImageResponse {
    private Integer id;
    private String url;
    private boolean defaultStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
