package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.AtomicMetricCreateDTO;
import com.index.management.dto.request.AtomicMetricQueryDTO;
import com.index.management.dto.request.AtomicMetricUpdateDTO;
import com.index.management.dto.request.SqlValidateDTO;
import com.index.management.entity.AtomicMetric;

import java.util.List;

/**
 * 原子指标服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface AtomicMetricService {

    /**
     * 创建原子指标
     *
     * @param createDTO 创建DTO
     * @return 指标ID
     */
    Long create(AtomicMetricCreateDTO createDTO);

    /**
     * 更新原子指标
     *
     * @param updateDTO 更新DTO
     */
    void update(AtomicMetricUpdateDTO updateDTO);

    /**
     * 删除原子指标
     *
     * @param id 指标ID
     */
    void delete(Long id);

    /**
     * 根据ID查询原子指标
     *
     * @param id 指标ID
     * @return 原子指标实体
     */
    AtomicMetric getById(Long id);

    /**
     * 根据编码查询原子指标
     *
     * @param metricCode 指标编码
     * @return 原子指标实体
     */
    AtomicMetric getByMetricCode(String metricCode);

    /**
     * 根据数据域ID查询原子指标列表
     *
     * @param domainId 数据域ID
     * @return 原子指标列表
     */
    List<AtomicMetric> listByDomainId(Long domainId);

    /**
     * 分页查询原子指标
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<AtomicMetric> page(AtomicMetricQueryDTO queryDTO);

    /**
     * 校验SQL语法
     *
     * @param validateDTO 校验请求
     * @return 校验结果消息
     */
    String validateSql(SqlValidateDTO validateDTO);

    /**
     * 更新指标状态
     *
     * @param id 指标ID
     * @param status 目标状态
     */
    void updateStatus(Long id, String status);
}
