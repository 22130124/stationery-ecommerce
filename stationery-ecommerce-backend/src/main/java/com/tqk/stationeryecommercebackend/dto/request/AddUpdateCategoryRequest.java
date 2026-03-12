package com.tqk.stationeryecommercebackend.dto.request;

import lombok.Data;

@Data
public class AddUpdateCategoryRequest {
    private String name;
    private Integer parentId;
    private String slug;
    private String status;
}
