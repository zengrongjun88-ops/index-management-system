package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.MetadataSyncDTO;
import com.index.management.dto.request.MetadataTableQueryDTO;
import com.index.management.entity.MetadataField;
import com.index.management.entity.MetadataTable;

import java.util.List;
import java.util.Map;

/**
 * 元数据服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface MetadataService {

    /**
     * 同步元数据
     *
     * 从外部数据源同步表和字段元数据
     *
     * @param sourceId 数据源ID
     * @param syncDTO 同步请求
     * @return 同步结果统计
     */
    Map<String, Object> syncMetadata(Long sourceId, MetadataSyncDTO syncDTO);

    /**
     * 根据ID查询元数据表
     *
     * @param id 元数据表ID
     * @return 元数据表实体
     */
    MetadataTable getTableById(Long id);

    /**
     * 根据数据源ID和表编码查询元数据表
     *
     * @param sourceId 数据源ID
     * @param tableCode 表编码
     * @return 元数据表实体
     */
    MetadataTable getTableBySourceIdAndTableCode(Long sourceId, String tableCode);

    /**
     * 分页查询元数据表
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<MetadataTable> pageTable(MetadataTableQueryDTO queryDTO);

    /**
     * 根据表ID查询字段列表
     *
     * @param tableId 表ID
     * @return 字段列表
     */
    List<MetadataField> listFieldsByTableId(Long tableId);

    /**
     * 删除元数据表（级联删除字段）
     *
     * @param id 元数据表ID
     */
    void deleteTable(Long id);
}
