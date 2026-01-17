package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.AtomicMetric;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 原子指标Mapper接口
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface AtomicMetricMapper extends BaseMapper<AtomicMetric> {

    /**
     * 根据指标编码查询
     *
     * @param metricCode 指标编码
     * @return 原子指标实体
     */
    default AtomicMetric selectByMetricCode(String metricCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<AtomicMetric>()
                .eq("metric_code", metricCode)
                .eq("deleted", 0));
    }

    /**
     * 检查指标编码是否存在
     *
     * @param metricCode 指标编码
     * @param excludeId 排除的ID
     * @return 是否存在
     */
    default boolean existsByMetricCode(String metricCode, Long excludeId) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<AtomicMetric> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        wrapper.eq("metric_code", metricCode)
               .eq("deleted", 0);
        if (excludeId != null) {
            wrapper.ne("id", excludeId);
        }
        return selectCount(wrapper) > 0;
    }

    /**
     * 根据数据域ID查询原子指标列表
     *
     * @param domainId 数据域ID
     * @return 原子指标列表
     */
    default List<AtomicMetric> selectByDomainId(Long domainId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<AtomicMetric>()
                .eq("domain_id", domainId)
                .eq("deleted", 0)
                .orderByDesc("id"));
    }

    /**
     * 根据状态查询原子指标列表
     *
     * @param status 状态
     * @return 原子指标列表
     */
    default List<AtomicMetric> selectByStatus(String status) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<AtomicMetric>()
                .eq("status", status)
                .eq("deleted", 0)
                .orderByDesc("id"));
    }
}
