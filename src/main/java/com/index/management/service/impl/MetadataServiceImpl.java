package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.MetadataSyncDTO;
import com.index.management.dto.request.MetadataTableQueryDTO;
import com.index.management.entity.DataSource;
import com.index.management.entity.MetadataField;
import com.index.management.entity.MetadataTable;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.DataSourceMapper;
import com.index.management.mapper.MetadataFieldMapper;
import com.index.management.mapper.MetadataTableMapper;
import com.index.management.service.MetadataService;
import com.index.management.util.AesUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 元数据服务实现类
 *
 * 核心功能：元数据同步
 * 通过JDBC动态连接外部数据源，同步表和字段元数据
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class MetadataServiceImpl implements MetadataService {

    @Resource
    private DataSourceMapper dataSourceMapper;

    @Resource
    private MetadataTableMapper metadataTableMapper;

    @Resource
    private MetadataFieldMapper metadataFieldMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> syncMetadata(Long sourceId, MetadataSyncDTO syncDTO) {
        log.info("开始同步元数据, sourceId: {}, databases: {}", sourceId, syncDTO.getDatabases());

        // 查询数据源
        DataSource dataSource = dataSourceMapper.selectById(sourceId);
        if (dataSource == null) {
            throw new BusinessException(404, "数据源不存在, id: " + sourceId);
        }

        // 解密密码
        String plainPassword;
        try {
            plainPassword = AesUtil.decrypt(dataSource.getPassword());
        } catch (Exception e) {
            log.error("密码解密失败", e);
            throw new BusinessException(500, "密码解密失败: " + e.getMessage());
        }

        // 同步统计
        int totalTables = 0;
        int totalFields = 0;
        int skippedTables = 0;

        Connection conn = null;
        try {
            // 建立JDBC连接
            log.info("建立JDBC连接: {}", dataSource.getConnectionUrl());
            conn = DriverManager.getConnection(
                    dataSource.getConnectionUrl(),
                    dataSource.getUsername(),
                    plainPassword
            );

            // 遍历每个数据库
            for (String databaseName : syncDTO.getDatabases()) {
                log.info("开始同步数据库: {}", databaseName);

                // 获取表列表
                List<String> tableNames = getTableNames(conn, databaseName, dataSource.getSourceType());
                log.info("数据库 {} 共有 {} 张表", databaseName, tableNames.size());

                // 同步每张表
                for (String tableName : tableNames) {
                    // 表名过滤
                    if (StringUtils.hasText(syncDTO.getTableFilter())
                            && !matchPattern(tableName, syncDTO.getTableFilter())) {
                        log.debug("表 {} 不符合过滤条件，跳过", tableName);
                        skippedTables++;
                        continue;
                    }

                    try {
                        // 检查表是否已存在
                        MetadataTable existingTable = metadataTableMapper
                                .selectBySourceIdAndTableCode(sourceId, tableName);

                        if (existingTable != null && !syncDTO.getOverwrite()) {
                            log.debug("表 {} 已存在且未开启覆盖模式，跳过", tableName);
                            skippedTables++;
                            continue;
                        }

                        // 获取表的字段信息
                        List<FieldInfo> fields = getTableFields(conn, databaseName, tableName, dataSource.getSourceType());

                        // 保存或更新元数据表
                        MetadataTable metadataTable;
                        if (existingTable != null) {
                            // 更新现有表
                            metadataTable = existingTable;
                            metadataTable.setLastSyncTime(LocalDateTime.now());
                            metadataTableMapper.updateById(metadataTable);
                            // 删除旧字段
                            metadataFieldMapper.deleteByTableId(metadataTable.getId());
                            log.info("更新元数据表: {}", tableName);
                        } else {
                            // 创建新表
                            metadataTable = new MetadataTable();
                            metadataTable.setTableCode(tableName);
                            metadataTable.setTableName(tableName);
                            metadataTable.setSourceId(sourceId);
                            metadataTable.setDatabaseName(databaseName);
                            metadataTable.setLastSyncTime(LocalDateTime.now());
                            metadataTableMapper.insert(metadataTable);
                            log.info("创建元数据表: {}", tableName);
                        }

                        totalTables++;

                        // 保存字段信息
                        for (FieldInfo fieldInfo : fields) {
                            MetadataField metadataField = new MetadataField();
                            metadataField.setTableId(metadataTable.getId());
                            metadataField.setFieldName(fieldInfo.getFieldName());
                            metadataField.setFieldNameCn(fieldInfo.getFieldComment());
                            metadataField.setFieldType(fieldInfo.getFieldType());
                            metadataField.setFieldLength(fieldInfo.getFieldLength());
                            metadataField.setIsPrimaryKey(fieldInfo.getIsPrimaryKey() ? 1 : 0);
                            metadataField.setIsPartition(0);
                            metadataField.setIsNullable(fieldInfo.getIsNullable() ? 1 : 0);
                            metadataField.setDefaultValue(fieldInfo.getDefaultValue());
                            metadataField.setFieldComment(fieldInfo.getFieldComment());
                            metadataFieldMapper.insert(metadataField);
                            totalFields++;
                        }

                        log.info("表 {} 同步完成，字段数: {}", tableName, fields.size());

                    } catch (Exception e) {
                        log.error("同步表 {} 失败", tableName, e);
                        // 继续同步下一张表
                    }
                }
            }

        } catch (SQLException e) {
            log.error("元数据同步失败", e);
            throw new BusinessException(500, "元数据同步失败: " + e.getMessage());
        } finally {
            // 关闭连接
            if (conn != null) {
                try {
                    conn.close();
                    log.info("数据源连接已关闭");
                } catch (SQLException e) {
                    log.error("关闭连接失败", e);
                }
            }
        }

        // 返回同步统计
        Map<String, Object> result = new HashMap<>();
        result.put("totalTables", totalTables);
        result.put("totalFields", totalFields);
        result.put("skippedTables", skippedTables);
        result.put("syncTime", LocalDateTime.now());

        log.info("元数据同步完成，统计: {}", result);
        return result;
    }

    @Override
    public MetadataTable getTableById(Long id) {
        MetadataTable table = metadataTableMapper.selectById(id);
        if (table == null) {
            throw new BusinessException(404, "元数据表不存在, id: " + id);
        }
        return table;
    }

    @Override
    public MetadataTable getTableBySourceIdAndTableCode(Long sourceId, String tableCode) {
        MetadataTable table = metadataTableMapper.selectBySourceIdAndTableCode(sourceId, tableCode);
        if (table == null) {
            throw new BusinessException(404, "元数据表不存在, sourceId: " + sourceId + ", tableCode: " + tableCode);
        }
        return table;
    }

    @Override
    public Page<MetadataTable> pageTable(MetadataTableQueryDTO queryDTO) {
        Page<MetadataTable> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<MetadataTable> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 表编码模糊查询
        if (StringUtils.hasText(queryDTO.getTableCode())) {
            wrapper.like("table_code", queryDTO.getTableCode());
        }

        // 表名称模糊查询
        if (StringUtils.hasText(queryDTO.getTableName())) {
            wrapper.like("table_name", queryDTO.getTableName());
        }

        // 数据源ID精确查询
        if (queryDTO.getSourceId() != null) {
            wrapper.eq("source_id", queryDTO.getSourceId());
        }

        // 数据库名精确查询
        if (StringUtils.hasText(queryDTO.getDatabaseName())) {
            wrapper.eq("database_name", queryDTO.getDatabaseName());
        }

        // 表类型精确查询
        if (StringUtils.hasText(queryDTO.getTableType())) {
            wrapper.eq("table_type", queryDTO.getTableType());
        }

        wrapper.orderByDesc("last_sync_time", "id");

        return metadataTableMapper.selectPage(page, wrapper);
    }

    @Override
    public List<MetadataField> listFieldsByTableId(Long tableId) {
        return metadataFieldMapper.selectByTableId(tableId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteTable(Long id) {
        log.info("删除元数据表, id: {}", id);

        // 检查元数据表是否存在
        MetadataTable table = metadataTableMapper.selectById(id);
        if (table == null) {
            throw new BusinessException(404, "元数据表不存在, id: " + id);
        }

        // 级联删除字段
        metadataFieldMapper.deleteByTableId(id);
        log.info("已删除元数据表 {} 的所有字段", id);

        // 删除表
        metadataTableMapper.deleteById(id);
        log.info("元数据表删除成功, id: {}", id);
    }

    /**
     * 获取数据库的表列表
     *
     * @param conn 数据库连接
     * @param databaseName 数据库名
     * @param sourceType 数据源类型
     * @return 表名列表
     */
    private List<String> getTableNames(Connection conn, String databaseName, String sourceType) throws SQLException {
        List<String> tableNames = new ArrayList<>();

        if ("MySQL".equalsIgnoreCase(sourceType)) {
            // MySQL: SHOW TABLES
            String sql = "SHOW TABLES FROM " + databaseName;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    tableNames.add(rs.getString(1));
                }
            }
        } else if ("Hive".equalsIgnoreCase(sourceType) || "Doris".equalsIgnoreCase(sourceType)) {
            // Hive/Doris: 使用Mock模拟数据（实际环境中需要真实JDBC连接）
            log.warn("当前环境不支持 {}，使用Mock数据", sourceType);
            tableNames.add("mock_table_1");
            tableNames.add("mock_table_2");
        } else {
            throw new BusinessException(400, "不支持的数据源类型: " + sourceType);
        }

        return tableNames;
    }

    /**
     * 获取表的字段信息
     *
     * @param conn 数据库连接
     * @param databaseName 数据库名
     * @param tableName 表名
     * @param sourceType 数据源类型
     * @return 字段信息列表
     */
    private List<FieldInfo> getTableFields(Connection conn, String databaseName, String tableName, String sourceType)
            throws SQLException {
        List<FieldInfo> fields = new ArrayList<>();

        if ("MySQL".equalsIgnoreCase(sourceType)) {
            // MySQL: DESC table
            String sql = "DESC " + databaseName + "." + tableName;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    FieldInfo fieldInfo = new FieldInfo();
                    fieldInfo.setFieldName(rs.getString("Field"));
                    fieldInfo.setFieldType(parseFieldType(rs.getString("Type")));
                    fieldInfo.setFieldLength(parseFieldLength(rs.getString("Type")));
                    fieldInfo.setIsPrimaryKey("PRI".equals(rs.getString("Key")));
                    fieldInfo.setIsNullable("YES".equals(rs.getString("Null")));
                    fieldInfo.setDefaultValue(rs.getString("Default"));
                    fieldInfo.setFieldComment(rs.getString("Field"));
                    fields.add(fieldInfo);
                }
            }
        } else if ("Hive".equalsIgnoreCase(sourceType) || "Doris".equalsIgnoreCase(sourceType)) {
            // Hive/Doris: 使用Mock模拟数据
            log.warn("当前环境不支持 {}，使用Mock字段数据", sourceType);
            FieldInfo mockField1 = new FieldInfo();
            mockField1.setFieldName("id");
            mockField1.setFieldType("BIGINT");
            mockField1.setFieldLength(20);
            mockField1.setIsPrimaryKey(true);
            mockField1.setIsNullable(false);
            fields.add(mockField1);

            FieldInfo mockField2 = new FieldInfo();
            mockField2.setFieldName("name");
            mockField2.setFieldType("VARCHAR");
            mockField2.setFieldLength(100);
            mockField2.setIsPrimaryKey(false);
            mockField2.setIsNullable(true);
            fields.add(mockField2);
        }

        return fields;
    }

    /**
     * 解析字段类型（去除长度部分）
     *
     * @param typeStr 类型字符串，如 "VARCHAR(100)"
     * @return 字段类型，如 "VARCHAR"
     */
    private String parseFieldType(String typeStr) {
        if (typeStr == null) {
            return null;
        }
        int idx = typeStr.indexOf('(');
        return idx > 0 ? typeStr.substring(0, idx).toUpperCase() : typeStr.toUpperCase();
    }

    /**
     * 解析字段长度
     *
     * @param typeStr 类型字符串，如 "VARCHAR(100)"
     * @return 字段长度
     */
    private Integer parseFieldLength(String typeStr) {
        if (typeStr == null) {
            return null;
        }
        int start = typeStr.indexOf('(');
        int end = typeStr.indexOf(')');
        if (start > 0 && end > start) {
            try {
                String lengthStr = typeStr.substring(start + 1, end);
                // 处理 DECIMAL(10,2) 这种情况，只取第一个数字
                int commaIdx = lengthStr.indexOf(',');
                if (commaIdx > 0) {
                    lengthStr = lengthStr.substring(0, commaIdx);
                }
                return Integer.parseInt(lengthStr);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    /**
     * 通配符匹配
     *
     * @param str 字符串
     * @param pattern 模式，支持 * 通配符
     * @return 是否匹配
     */
    private boolean matchPattern(String str, String pattern) {
        String regex = pattern.replace("*", ".*");
        return str.matches(regex);
    }

    /**
     * 字段信息内部类
     */
    private static class FieldInfo {
        private String fieldName;
        private String fieldType;
        private Integer fieldLength;
        private Boolean isPrimaryKey;
        private Boolean isNullable;
        private String defaultValue;
        private String fieldComment;

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }

        public String getFieldType() {
            return fieldType;
        }

        public void setFieldType(String fieldType) {
            this.fieldType = fieldType;
        }

        public Integer getFieldLength() {
            return fieldLength;
        }

        public void setFieldLength(Integer fieldLength) {
            this.fieldLength = fieldLength;
        }

        public Boolean getIsPrimaryKey() {
            return isPrimaryKey;
        }

        public void setIsPrimaryKey(Boolean primaryKey) {
            isPrimaryKey = primaryKey;
        }

        public Boolean getIsNullable() {
            return isNullable;
        }

        public void setIsNullable(Boolean nullable) {
            isNullable = nullable;
        }

        public String getDefaultValue() {
            return defaultValue;
        }

        public void setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
        }

        public String getFieldComment() {
            return fieldComment;
        }

        public void setFieldComment(String fieldComment) {
            this.fieldComment = fieldComment;
        }
    }
}
