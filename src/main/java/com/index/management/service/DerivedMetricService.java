package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.DerivedMetricCreateDTO;
import com.index.management.dto.request.DerivedMetricQueryDTO;
import com.index.management.dto.request.DerivedMetricUpdateDTO;
import com.index.management.dto.request.SqlGenerateDTO;
import com.index.management.entity.DerivedMetric;

import java.util.List;

/**
 * 派生指标服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface DerivedMetricService {

    /**
     * 创建派生指标（自动生成SQL）
     *
     * @param createDTO 创建DTO
     * @return 指标ID
     */
    Long create(DerivedMetricCreateDTO createDTO);

    /**
     * 更新派生指标（重新生成SQL）
     *
     * @param updateDTO 更新DTO
     */
    void update(DerivedMetricUpdateDTO updateDTO);

    /**
     * 删除派生指标
     *
     * @param id 指标ID
     */
    void delete(Long id);

    /**
     * 根据ID查询派生指标
     *
     * @param id 指标ID
     * @return 派生指标实体
     */
    DerivedMetric getById(Long id);

    /**
     * 根据编码查询派生指标
     *
     * @param metricCode 指标编码
     * @return 派生指标实体
     */
    DerivedMetric getByMetricCode(String metricCode);

    /**
     * 根据原子指标ID查询派生指标列表
     *
     * @param atomicMetricId 原子指标ID
     * @return 派生指标列表
     */
    List<DerivedMetric> listByAtomicMetricId(Long atomicMetricId);

    /**
     * 分页查询派生指标
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<DerivedMetric> page(DerivedMetricQueryDTO queryDTO);

    /**
     * 生成SQL预览
     *
     * @param generateDTO 生成请求
     * @return 生成的SQL
     */
    String generateSql(SqlGenerateDTO generateDTO);

    /**
     * 更新指标状态
     *
     * @param id 指标ID
     * @param status 目标状态
     */
    void updateStatus(Long id, String status);
}
