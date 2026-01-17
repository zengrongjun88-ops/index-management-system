package com.index.management.util;

import com.index.management.common.enums.TimePeriod;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * SQL构建工具类
 * 用于派生指标SQL自动生成
 *
 * @author System
 * @since 1.0.0
 */
public class SqlBuilderUtil {

    /**
     * 构建派生指标SQL
     *
     * @param technicalCaliber      原子指标技术口径（计算逻辑）
     * @param sourceTableFullName   来源表全名（database.table）
     * @param businessConditions    业务限定（JSON格式）
     * @param timePeriodCode        时间周期编码
     * @param statisticalDimensions 统计维度（逗号分隔）
     * @return 完整SQL
     */
    public static String buildDerivedMetricSql(
            String technicalCaliber,
            String sourceTableFullName,
            String businessConditions,
            String timePeriodCode,
            String statisticalDimensions
    ) {
        StringBuilder sql = new StringBuilder();

        // 1. SELECT子句
        sql.append("SELECT\n");
        if (StringUtils.isNotBlank(statisticalDimensions)) {
            String[] dimensions = statisticalDimensions.split(",");
            for (String dimension : dimensions) {
                sql.append("  ").append(dimension.trim()).append(",\n");
            }
        }
        sql.append("  ").append(technicalCaliber).append(" AS metric_value\n");

        // 2. FROM子句
        sql.append("FROM ").append(sourceTableFullName).append("\n");

        // 3. WHERE子句
        List<String> whereConditions = new ArrayList<>();

        // 3.1 业务限定条件
        if (StringUtils.isNotBlank(businessConditions)) {
            Map<String, String> conditions = JsonUtil.parseMap(businessConditions);
            if (conditions != null && !conditions.isEmpty()) {
                for (Map.Entry<String, String> entry : conditions.entrySet()) {
                    whereConditions.add(entry.getKey() + " = '" + entry.getValue() + "'");
                }
            }
        }

        // 3.2 时间周期条件
        if (StringUtils.isNotBlank(timePeriodCode)) {
            String timeCondition = buildTimeCondition(timePeriodCode);
            if (StringUtils.isNotBlank(timeCondition)) {
                whereConditions.add(timeCondition);
            }
        }

        if (!whereConditions.isEmpty()) {
            sql.append("WHERE ").append(String.join("\n  AND ", whereConditions)).append("\n");
        }

        // 4. GROUP BY子句
        if (StringUtils.isNotBlank(statisticalDimensions)) {
            sql.append("GROUP BY ").append(statisticalDimensions);
        }

        return sql.toString();
    }

    /**
     * 构建时间周期条件
     *
     * @param timePeriodCode 时间周期编码
     * @return SQL WHERE条件
     */
    public static String buildTimeCondition(String timePeriodCode) {
        try {
            TimePeriod timePeriod = TimePeriod.fromCode(timePeriodCode);
            return timePeriod.getSqlCondition();
        } catch (IllegalArgumentException e) {
            return "";
        }
    }

    /**
     * 校验SQL语法（基础校验）
     *
     * @param sql SQL语句
     * @return 是否合法
     */
    public static boolean validateSql(String sql) {
        if (StringUtils.isBlank(sql)) {
            return false;
        }

        String upperSql = sql.trim().toUpperCase();

        // 必须包含SELECT
        if (!upperSql.contains("SELECT")) {
            return false;
        }

        // 禁止DELETE、DROP、TRUNCATE等危险操作
        if (upperSql.contains("DELETE") ||
                upperSql.contains("DROP") ||
                upperSql.contains("TRUNCATE") ||
                upperSql.contains("ALTER") ||
                upperSql.contains("INSERT") ||
                upperSql.contains("UPDATE")) {
            return false;
        }

        // 禁止分号（防止SQL注入）
        if (sql.contains(";")) {
            return false;
        }

        return true;
    }

    /**
     * 格式化SQL（美化输出）
     *
     * @param sql SQL语句
     * @return 格式化后的SQL
     */
    public static String formatSql(String sql) {
        if (StringUtils.isBlank(sql)) {
            return sql;
        }

        return sql.trim()
                .replaceAll("\\s+", " ")
                .replace("SELECT", "\nSELECT\n  ")
                .replace(",", ",\n  ")
                .replace("FROM", "\nFROM")
                .replace("WHERE", "\nWHERE\n  ")
                .replace("AND", "\n  AND")
                .replace("GROUP BY", "\nGROUP BY")
                .replace("ORDER BY", "\nORDER BY")
                .trim();
    }
}
