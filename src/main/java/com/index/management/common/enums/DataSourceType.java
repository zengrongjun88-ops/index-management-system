package com.index.management.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据源类型枚举
 *
 * @author System
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum DataSourceType {

    /**
     * MySQL数据库
     */
    MYSQL("MySQL", "com.mysql.cj.jdbc.Driver"),

    /**
     * PostgreSQL数据库
     */
    POSTGRESQL("PostgreSQL", "org.postgresql.Driver"),

    /**
     * Oracle数据库
     */
    ORACLE("Oracle", "oracle.jdbc.driver.OracleDriver"),

    /**
     * Hive数据仓库
     */
    HIVE("Hive", "org.apache.hive.jdbc.HiveDriver"),

    /**
     * Apache Doris
     */
    DORIS("Doris", "com.mysql.cj.jdbc.Driver"),

    /**
     * ClickHouse
     */
    CLICKHOUSE("ClickHouse", "com.clickhouse.jdbc.ClickHouseDriver"),

    /**
     * StarRocks
     */
    STARROCKS("StarRocks", "com.mysql.cj.jdbc.Driver");

    private final String name;
    private final String driverClass;

    /**
     * 根据name获取枚举
     */
    public static DataSourceType fromName(String name) {
        for (DataSourceType type : values()) {
            if (type.getName().equalsIgnoreCase(name)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid data source type: " + name);
    }
}
