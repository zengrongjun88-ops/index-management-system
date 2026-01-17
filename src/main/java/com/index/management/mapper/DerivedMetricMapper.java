package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.DerivedMetric;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 派生指标Mapper接口
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface DerivedMetricMapper extends BaseMapper<DerivedMetric> {

    /**
     * 根据指标编码查询
     *
     * @param metricCode 指标编码
     * @return 派生指标实体
     */
    default DerivedMetric selectByMetricCode(String metricCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DerivedMetric>()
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
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DerivedMetric> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        wrapper.eq("metric_code", metricCode)
               .eq("deleted", 0);
        if (excludeId != null) {
            wrapper.ne("id", excludeId);
        }
        return selectCount(wrapper) > 0;
    }

    /**
     * 根据原子指标ID查询派生指标列表
     *
     * @param atomicMetricId 原子指标ID
     * @return 派生指标列表
     */
    default List<DerivedMetric> selectByAtomicMetricId(Long atomicMetricId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DerivedMetric>()
                .eq("atomic_metric_id", atomicMetricId)
                .eq("deleted", 0)
                .orderByDesc("id"));
    }

    /**
     * 根据数据域ID查询派生指标列表
     *
     * @param domainId 数据域ID
     * @return 派生指标列表
     */
    default List<DerivedMetric> selectByDomainId(Long domainId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DerivedMetric>()
                .eq("domain_id", domainId)
                .eq("deleted", 0)
                .orderByDesc("id"));
    }

    /**
     * 统计某个原子指标下的派生指标数量
     *
     * @param atomicMetricId 原子指标ID
     * @return 派生指标数量
     */
    default Long countByAtomicMetricId(Long atomicMetricId) {
        return selectCount(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DerivedMetric>()
                .eq("atomic_metric_id", atomicMetricId)
                .eq("deleted", 0));
    }
}
