package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.MetadataTable;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 元数据表Mapper接口
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface MetadataTableMapper extends BaseMapper<MetadataTable> {

    /**
     * 根据数据源ID和表编码查询
     *
     * @param sourceId 数据源ID
     * @param tableCode 表编码
     * @return 元数据表实体
     */
    default MetadataTable selectBySourceIdAndTableCode(Long sourceId, String tableCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataTable>()
                .eq("source_id", sourceId)
                .eq("table_code", tableCode)
                .eq("deleted", 0));
    }

    /**
     * 根据数据源ID查询所有表
     *
     * @param sourceId 数据源ID
     * @return 元数据表列表
     */
    default List<MetadataTable> selectBySourceId(Long sourceId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataTable>()
                .eq("source_id", sourceId)
                .eq("deleted", 0)
                .orderByAsc("database_name", "table_code"));
    }

    /**
     * 根据数据源ID和数据库名查询表列表
     *
     * @param sourceId 数据源ID
     * @param databaseName 数据库名
     * @return 元数据表列表
     */
    default List<MetadataTable> selectBySourceIdAndDatabaseName(Long sourceId, String databaseName) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataTable>()
                .eq("source_id", sourceId)
                .eq("database_name", databaseName)
                .eq("deleted", 0)
                .orderByAsc("table_code"));
    }

    /**
     * 统计某个数据源下的表数量
     *
     * @param sourceId 数据源ID
     * @return 表数量
     */
    default Long countBySourceId(Long sourceId) {
        return selectCount(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataTable>()
                .eq("source_id", sourceId)
                .eq("deleted", 0));
    }
}
