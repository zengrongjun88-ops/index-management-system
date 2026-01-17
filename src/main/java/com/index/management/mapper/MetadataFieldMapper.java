package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.MetadataField;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 元数据字段Mapper接口
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface MetadataFieldMapper extends BaseMapper<MetadataField> {

    /**
     * 根据表ID查询所有字段
     *
     * @param tableId 表ID
     * @return 字段列表
     */
    default List<MetadataField> selectByTableId(Long tableId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataField>()
                .eq("table_id", tableId)
                .eq("deleted", 0)
                .orderByAsc("id"));
    }

    /**
     * 根据表ID和字段名查询
     *
     * @param tableId 表ID
     * @param fieldName 字段名
     * @return 字段实体
     */
    default MetadataField selectByTableIdAndFieldName(Long tableId, String fieldName) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataField>()
                .eq("table_id", tableId)
                .eq("field_name", fieldName)
                .eq("deleted", 0));
    }

    /**
     * 根据表ID删除所有字段（级联删除用）
     *
     * @param tableId 表ID
     * @return 删除的记录数
     */
    default int deleteByTableId(Long tableId) {
        return delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataField>()
                .eq("table_id", tableId));
    }

    /**
     * 统计某个表的字段数量
     *
     * @param tableId 表ID
     * @return 字段数量
     */
    default Long countByTableId(Long tableId) {
        return selectCount(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<MetadataField>()
                .eq("table_id", tableId)
                .eq("deleted", 0));
    }
}
