package com.tqk.stationeryecommercebackend.exception.profile;

import lombok.Getter;

@Getter
public enum ExceptionCode {
    PHONE_ALREADY_EXISTS("Số điện thoại đã được sử dụng"),
    PROFILE_NOT_FOUND("Hồ sơ người dùng không tồn tại"),
    INTERNAL_ERROR("Có lỗi xảy ra, vui lòng thử lại sau");

    private final String defaultMessage;

    ExceptionCode(String defaultMessage) {
        this.defaultMessage = defaultMessage;
    }
}

