package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.enums.MetricStatus;
import com.index.management.dto.request.AtomicMetricCreateDTO;
import com.index.management.dto.request.AtomicMetricQueryDTO;
import com.index.management.dto.request.AtomicMetricUpdateDTO;
import com.index.management.dto.request.SqlValidateDTO;
import com.index.management.entity.AtomicMetric;
import com.index.management.entity.DataDomain;
import com.index.management.entity.MetadataTable;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.AtomicMetricMapper;
import com.index.management.mapper.DataDomainMapper;
import com.index.management.mapper.MetadataTableMapper;
import com.index.management.service.AtomicMetricService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * 原子指标服务实现类
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class AtomicMetricServiceImpl implements AtomicMetricService {

    @Resource
    private AtomicMetricMapper atomicMetricMapper;

    @Resource
    private MetadataTableMapper metadataTableMapper;

    @Resource
    private DataDomainMapper dataDomainMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(AtomicMetricCreateDTO createDTO) {
        log.info("创建原子指标, metricCode: {}, metricName: {}",
                createDTO.getMetricCode(), createDTO.getMetricName());

        // 校验指标编码是否已存在
        if (atomicMetricMapper.existsByMetricCode(createDTO.getMetricCode(), null)) {
            throw new BusinessException(400, "指标编码已存在: " + createDTO.getMetricCode());
        }

        // 校验来源表是否存在
        MetadataTable table = metadataTableMapper.selectById(createDTO.getSourceTableId());
        if (table == null) {
            throw new BusinessException(404, "元数据表不存在, id: " + createDTO.getSourceTableId());
        }

        // 如果指定了数据域，校验数据域是否存在
        if (createDTO.getDomainId() != null) {
            DataDomain domain = dataDomainMapper.selectById(createDTO.getDomainId());
            if (domain == null) {
                throw new BusinessException(404, "数据域不存在, id: " + createDTO.getDomainId());
            }
        }

        // 创建原子指标
        AtomicMetric metric = new AtomicMetric();
        BeanUtils.copyProperties(createDTO, metric);

        // 新建指标默认状态为draft
        metric.setStatus(MetricStatus.DRAFT.getCode());

        atomicMetricMapper.insert(metric);
        log.info("原子指标创建成功, id: {}", metric.getId());

        return metric.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(AtomicMetricUpdateDTO updateDTO) {
        log.info("更新原子指标, id: {}", updateDTO.getId());

        // 检查原子指标是否存在
        AtomicMetric existingMetric = atomicMetricMapper.selectById(updateDTO.getId());
        if (existingMetric == null) {
            throw new BusinessException(404, "原子指标不存在, id: " + updateDTO.getId());
        }

        // 如果修改了编码，需要校验新编码是否重复
        if (StringUtils.hasText(updateDTO.getMetricCode())
                && !updateDTO.getMetricCode().equals(existingMetric.getMetricCode())) {
            if (atomicMetricMapper.existsByMetricCode(updateDTO.getMetricCode(), updateDTO.getId())) {
                throw new BusinessException(400, "指标编码已存在: " + updateDTO.getMetricCode());
            }
        }

        // 如果修改了来源表，校验新来源表是否存在
        if (updateDTO.getSourceTableId() != null && !updateDTO.getSourceTableId().equals(existingMetric.getSourceTableId())) {
            MetadataTable table = metadataTableMapper.selectById(updateDTO.getSourceTableId());
            if (table == null) {
                throw new BusinessException(404, "元数据表不存在, id: " + updateDTO.getSourceTableId());
            }
        }

        // 如果修改了数据域，校验新数据域是否存在
        if (updateDTO.getDomainId() != null && !updateDTO.getDomainId().equals(existingMetric.getDomainId())) {
            DataDomain domain = dataDomainMapper.selectById(updateDTO.getDomainId());
            if (domain == null) {
                throw new BusinessException(404, "数据域不存在, id: " + updateDTO.getDomainId());
            }
        }

        // 更新原子指标
        AtomicMetric metric = new AtomicMetric();
        BeanUtils.copyProperties(updateDTO, metric);
        atomicMetricMapper.updateById(metric);

        log.info("原子指标更新成功, id: {}", updateDTO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除原子指标, id: {}", id);

        // 检查原子指标是否存在
        AtomicMetric metric = atomicMetricMapper.selectById(id);
        if (metric == null) {
            throw new BusinessException(404, "原子指标不存在, id: " + id);
        }

        // 逻辑删除
        atomicMetricMapper.deleteById(id);
        log.info("原子指标删除成功, id: {}", id);
    }

    @Override
    public AtomicMetric getById(Long id) {
        AtomicMetric metric = atomicMetricMapper.selectById(id);
        if (metric == null) {
            throw new BusinessException(404, "原子指标不存在, id: " + id);
        }
        return metric;
    }

    @Override
    public AtomicMetric getByMetricCode(String metricCode) {
        AtomicMetric metric = atomicMetricMapper.selectByMetricCode(metricCode);
        if (metric == null) {
            throw new BusinessException(404, "原子指标不存在, metricCode: " + metricCode);
        }
        return metric;
    }

    @Override
    public List<AtomicMetric> listByDomainId(Long domainId) {
        return atomicMetricMapper.selectByDomainId(domainId);
    }

    @Override
    public Page<AtomicMetric> page(AtomicMetricQueryDTO queryDTO) {
        Page<AtomicMetric> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<AtomicMetric> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 指标编码模糊查询
        if (StringUtils.hasText(queryDTO.getMetricCode())) {
            wrapper.like("metric_code", queryDTO.getMetricCode());
        }

        // 指标名称模糊查询
        if (StringUtils.hasText(queryDTO.getMetricName())) {
            wrapper.like("metric_name", queryDTO.getMetricName());
        }

        // 数据域ID精确查询
        if (queryDTO.getDomainId() != null) {
            wrapper.eq("domain_id", queryDTO.getDomainId());
        }

        // 状态精确查询
        if (StringUtils.hasText(queryDTO.getStatus())) {
            wrapper.eq("status", queryDTO.getStatus());
        }

        // 数据类型精确查询
        if (StringUtils.hasText(queryDTO.getDataType())) {
            wrapper.eq("data_type", queryDTO.getDataType());
        }

        wrapper.orderByDesc("id");

        return atomicMetricMapper.selectPage(page, wrapper);
    }

    @Override
    public String validateSql(SqlValidateDTO validateDTO) {
        log.info("校验SQL: {}", validateDTO.getSql());

        String sql = validateDTO.getSql().trim().toUpperCase();

        // 基础校验：禁止危险操作
        List<String> dangerousKeywords = Arrays.asList("DELETE", "DROP", "TRUNCATE", "ALTER", "CREATE");
        for (String keyword : dangerousKeywords) {
            if (sql.contains(keyword)) {
                throw new BusinessException(400, "SQL中包含危险操作: " + keyword);
            }
        }

        // 校验是否包含聚合函数
        List<String> aggregateFunctions = Arrays.asList("SUM", "COUNT", "AVG", "MAX", "MIN");
        boolean hasAggregateFunction = false;
        for (String func : aggregateFunctions) {
            if (sql.contains(func)) {
                hasAggregateFunction = true;
                break;
            }
        }

        if (!hasAggregateFunction) {
            return "警告：SQL中未检测到聚合函数，原子指标通常需要包含SUM、COUNT等聚合函数";
        }

        return "SQL校验通过";
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, String status) {
        log.info("更新原子指标状态, id: {}, status: {}", id, status);

        // 检查原子指标是否存在
        AtomicMetric metric = atomicMetricMapper.selectById(id);
        if (metric == null) {
            throw new BusinessException(404, "原子指标不存在, id: " + id);
        }

        // 校验状态值是否有效
        try {
            MetricStatus.fromCode(status);
        } catch (IllegalArgumentException e) {
            throw new BusinessException(400, "无效的状态值: " + status);
        }

        // 更新状态
        AtomicMetric updateMetric = new AtomicMetric();
        updateMetric.setId(id);
        updateMetric.setStatus(status);
        atomicMetricMapper.updateById(updateMetric);

        log.info("原子指标状态更新成功, id: {}, status: {}", id, status);
    }
}
