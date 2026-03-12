package com.tqk.stationeryecommercebackend.dto.request;

import lombok.Data;

@Data
public class AvatarUpdateRequest {
    private String avatarUrl;
    private String avatarPublicId;
}
