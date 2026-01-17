package com.index.management.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 时间周期枚举
 *
 * @author System
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum TimePeriod {

    /**
     * 最近1天
     */
    LAST_1D("last_1d", "最近1天", "dt = CURRENT_DATE"),

    /**
     * 最近7天
     */
    LAST_7D("last_7d", "最近7天", "dt >= DATE_SUB(CURRENT_DATE, INTERVAL 7 DAY)"),

    /**
     * 最近30天
     */
    LAST_30D("last_30d", "最近30天", "dt >= DATE_SUB(CURRENT_DATE, INTERVAL 30 DAY)"),

    /**
     * 自然周（本周一至今）
     */
    NATURAL_WEEK("natural_week", "自然周", "dt >= DATE_SUB(CURRENT_DATE, INTERVAL DAYOFWEEK(CURRENT_DATE) - 2 DAY)"),

    /**
     * 自然月（本月1号至今）
     */
    NATURAL_MONTH("natural_month", "自然月", "dt >= DATE_FORMAT(CURRENT_DATE, '%Y-%m-01')"),

    /**
     * 自然季度
     */
    NATURAL_QUARTER("natural_quarter", "自然季度", "dt >= DATE_FORMAT(DATE_SUB(CURRENT_DATE, INTERVAL (QUARTER(CURRENT_DATE) - 1) * 3 MONTH), '%Y-%m-01')"),

    /**
     * 自然年
     */
    NATURAL_YEAR("natural_year", "自然年", "dt >= DATE_FORMAT(CURRENT_DATE, '%Y-01-01')");

    private final String code;
    private final String description;
    private final String sqlCondition;

    /**
     * 根据code获取枚举
     */
    public static TimePeriod fromCode(String code) {
        for (TimePeriod period : values()) {
            if (period.getCode().equals(code)) {
                return period;
            }
        }
        throw new IllegalArgumentException("Invalid time period code: " + code);
    }
}
