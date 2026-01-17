package com.index.management.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 指标状态枚举
 *
 * @author System
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum MetricStatus {

    /**
     * 草稿
     */
    DRAFT("draft", "草稿"),

    /**
     * 待审核
     */
    PENDING("pending", "待审核"),

    /**
     * 已发布
     */
    PUBLISHED("published", "已发布"),

    /**
     * 已下线
     */
    OFFLINE("offline", "已下线");

    private final String code;
    private final String description;

    /**
     * 根据code获取枚举
     */
    public static MetricStatus fromCode(String code) {
        for (MetricStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid metric status code: " + code);
    }
}
