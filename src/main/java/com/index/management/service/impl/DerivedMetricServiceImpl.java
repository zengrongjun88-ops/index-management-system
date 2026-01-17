package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.enums.MetricStatus;
import com.index.management.dto.request.DerivedMetricCreateDTO;
import com.index.management.dto.request.DerivedMetricQueryDTO;
import com.index.management.dto.request.DerivedMetricUpdateDTO;
import com.index.management.dto.request.SqlGenerateDTO;
import com.index.management.entity.AtomicMetric;
import com.index.management.entity.DataDomain;
import com.index.management.entity.DerivedMetric;
import com.index.management.entity.MetadataTable;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.AtomicMetricMapper;
import com.index.management.mapper.DataDomainMapper;
import com.index.management.mapper.DerivedMetricMapper;
import com.index.management.mapper.MetadataTableMapper;
import com.index.management.service.DerivedMetricService;
import com.index.management.util.SqlBuilderUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 派生指标服务实现类
 *
 * 核心功能：SQL自动生成引擎
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class DerivedMetricServiceImpl implements DerivedMetricService {

    @Resource
    private DerivedMetricMapper derivedMetricMapper;

    @Resource
    private AtomicMetricMapper atomicMetricMapper;

    @Resource
    private MetadataTableMapper metadataTableMapper;

    @Resource
    private DataDomainMapper dataDomainMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(DerivedMetricCreateDTO createDTO) {
        log.info("创建派生指标, metricCode: {}, metricName: {}, atomicMetricId: {}",
                createDTO.getMetricCode(), createDTO.getMetricName(), createDTO.getAtomicMetricId());

        // 校验指标编码是否已存在
        if (derivedMetricMapper.existsByMetricCode(createDTO.getMetricCode(), null)) {
            throw new BusinessException(400, "指标编码已存在: " + createDTO.getMetricCode());
        }

        // 校验原子指标是否存在
        AtomicMetric atomicMetric = atomicMetricMapper.selectById(createDTO.getAtomicMetricId());
        if (atomicMetric == null) {
            throw new BusinessException(404, "原子指标不存在, id: " + createDTO.getAtomicMetricId());
        }

        // 如果指定了数据域，校验数据域是否存在
        if (createDTO.getDomainId() != null) {
            DataDomain domain = dataDomainMapper.selectById(createDTO.getDomainId());
            if (domain == null) {
                throw new BusinessException(404, "数据域不存在, id: " + createDTO.getDomainId());
            }
        }

        // 创建派生指标
        DerivedMetric metric = new DerivedMetric();
        BeanUtils.copyProperties(createDTO, metric);

        // 自动生成SQL
        String generatedSql = generateSqlInternal(
                atomicMetric,
                createDTO.getBusinessConditions(),
                createDTO.getTimePeriod(),
                createDTO.getStatisticalDimensions()
        );
        metric.setCalculatedSql(generatedSql);

        // 新建指标默认状态为draft
        metric.setStatus(MetricStatus.DRAFT.getCode());

        derivedMetricMapper.insert(metric);
        log.info("派生指标创建成功, id: {}, generatedSql: {}", metric.getId(), generatedSql);

        return metric.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DerivedMetricUpdateDTO updateDTO) {
        log.info("更新派生指标, id: {}", updateDTO.getId());

        // 检查派生指标是否存在
        DerivedMetric existingMetric = derivedMetricMapper.selectById(updateDTO.getId());
        if (existingMetric == null) {
            throw new BusinessException(404, "派生指标不存在, id: " + updateDTO.getId());
        }

        // 如果修改了编码，需要校验新编码是否重复
        if (StringUtils.hasText(updateDTO.getMetricCode())
                && !updateDTO.getMetricCode().equals(existingMetric.getMetricCode())) {
            if (derivedMetricMapper.existsByMetricCode(updateDTO.getMetricCode(), updateDTO.getId())) {
                throw new BusinessException(400, "指标编码已存在: " + updateDTO.getMetricCode());
            }
        }

        // 更新派生指标
        DerivedMetric metric = new DerivedMetric();
        BeanUtils.copyProperties(updateDTO, metric);

        // 如果修改了关键字段（原子指标、业务限定、时间周期、统计维度），需要重新生成SQL
        boolean needRegenerateSql = false;
        Long atomicMetricId = existingMetric.getAtomicMetricId();
        String businessConditions = existingMetric.getBusinessConditions();
        String timePeriod = existingMetric.getTimePeriod();
        String statisticalDimensions = existingMetric.getStatisticalDimensions();

        if (updateDTO.getAtomicMetricId() != null && !updateDTO.getAtomicMetricId().equals(existingMetric.getAtomicMetricId())) {
            atomicMetricId = updateDTO.getAtomicMetricId();
            needRegenerateSql = true;
        }
        if (updateDTO.getBusinessConditions() != null && !updateDTO.getBusinessConditions().equals(existingMetric.getBusinessConditions())) {
            businessConditions = updateDTO.getBusinessConditions();
            needRegenerateSql = true;
        }
        if (updateDTO.getTimePeriod() != null && !updateDTO.getTimePeriod().equals(existingMetric.getTimePeriod())) {
            timePeriod = updateDTO.getTimePeriod();
            needRegenerateSql = true;
        }
        if (updateDTO.getStatisticalDimensions() != null && !updateDTO.getStatisticalDimensions().equals(existingMetric.getStatisticalDimensions())) {
            statisticalDimensions = updateDTO.getStatisticalDimensions();
            needRegenerateSql = true;
        }

        if (needRegenerateSql) {
            AtomicMetric atomicMetric = atomicMetricMapper.selectById(atomicMetricId);
            if (atomicMetric == null) {
                throw new BusinessException(404, "原子指标不存在, id: " + atomicMetricId);
            }

            String generatedSql = generateSqlInternal(atomicMetric, businessConditions, timePeriod, statisticalDimensions);
            metric.setCalculatedSql(generatedSql);
            log.info("重新生成SQL: {}", generatedSql);
        }

        derivedMetricMapper.updateById(metric);
        log.info("派生指标更新成功, id: {}", updateDTO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除派生指标, id: {}", id);

        // 检查派生指标是否存在
        DerivedMetric metric = derivedMetricMapper.selectById(id);
        if (metric == null) {
            throw new BusinessException(404, "派生指标不存在, id: " + id);
        }

        // 逻辑删除
        derivedMetricMapper.deleteById(id);
        log.info("派生指标删除成功, id: {}", id);
    }

    @Override
    public DerivedMetric getById(Long id) {
        DerivedMetric metric = derivedMetricMapper.selectById(id);
        if (metric == null) {
            throw new BusinessException(404, "派生指标不存在, id: " + id);
        }
        return metric;
    }

    @Override
    public DerivedMetric getByMetricCode(String metricCode) {
        DerivedMetric metric = derivedMetricMapper.selectByMetricCode(metricCode);
        if (metric == null) {
            throw new BusinessException(404, "派生指标不存在, metricCode: " + metricCode);
        }
        return metric;
    }

    @Override
    public List<DerivedMetric> listByAtomicMetricId(Long atomicMetricId) {
        return derivedMetricMapper.selectByAtomicMetricId(atomicMetricId);
    }

    @Override
    public Page<DerivedMetric> page(DerivedMetricQueryDTO queryDTO) {
        Page<DerivedMetric> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<DerivedMetric> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 指标编码模糊查询
        if (StringUtils.hasText(queryDTO.getMetricCode())) {
            wrapper.like("metric_code", queryDTO.getMetricCode());
        }

        // 指标名称模糊查询
        if (StringUtils.hasText(queryDTO.getMetricName())) {
            wrapper.like("metric_name", queryDTO.getMetricName());
        }

        // 原子指标ID精确查询
        if (queryDTO.getAtomicMetricId() != null) {
            wrapper.eq("atomic_metric_id", queryDTO.getAtomicMetricId());
        }

        // 数据域ID精确查询
        if (queryDTO.getDomainId() != null) {
            wrapper.eq("domain_id", queryDTO.getDomainId());
        }

        // 时间周期精确查询
        if (StringUtils.hasText(queryDTO.getTimePeriod())) {
            wrapper.eq("time_period", queryDTO.getTimePeriod());
        }

        // 状态精确查询
        if (StringUtils.hasText(queryDTO.getStatus())) {
            wrapper.eq("status", queryDTO.getStatus());
        }

        wrapper.orderByDesc("id");

        return derivedMetricMapper.selectPage(page, wrapper);
    }

    @Override
    public String generateSql(SqlGenerateDTO generateDTO) {
        log.info("生成SQL预览, atomicMetricId: {}, timePeriod: {}",
                generateDTO.getAtomicMetricId(), generateDTO.getTimePeriod());

        // 查询原子指标
        AtomicMetric atomicMetric = atomicMetricMapper.selectById(generateDTO.getAtomicMetricId());
        if (atomicMetric == null) {
            throw new BusinessException(404, "原子指标不存在, id: " + generateDTO.getAtomicMetricId());
        }

        return generateSqlInternal(
                atomicMetric,
                generateDTO.getBusinessConditions(),
                generateDTO.getTimePeriod(),
                generateDTO.getStatisticalDimensions()
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, String status) {
        log.info("更新派生指标状态, id: {}, status: {}", id, status);

        // 检查派生指标是否存在
        DerivedMetric metric = derivedMetricMapper.selectById(id);
        if (metric == null) {
            throw new BusinessException(404, "派生指标不存在, id: " + id);
        }

        // 校验状态值是否有效
        try {
            MetricStatus.fromCode(status);
        } catch (IllegalArgumentException e) {
            throw new BusinessException(400, "无效的状态值: " + status);
        }

        // 更新状态
        DerivedMetric updateMetric = new DerivedMetric();
        updateMetric.setId(id);
        updateMetric.setStatus(status);
        derivedMetricMapper.updateById(updateMetric);

        log.info("派生指标状态更新成功, id: {}, status: {}", id, status);
    }

    /**
     * 内部SQL生成方法
     *
     * 核心算法：派生SQL = 原子指标SQL + 业务限定WHERE + 时间周期WHERE + 统计维度GROUP BY
     *
     * @param atomicMetric 原子指标
     * @param businessConditions 业务限定（JSON）
     * @param timePeriod 时间周期
     * @param statisticalDimensions 统计维度
     * @return 生成的SQL
     */
    private String generateSqlInternal(AtomicMetric atomicMetric, String businessConditions,
                                       String timePeriod, String statisticalDimensions) {
        // 获取原子指标的来源表
        MetadataTable sourceTable = metadataTableMapper.selectById(atomicMetric.getSourceTableId());
        if (sourceTable == null) {
            throw new BusinessException(404, "原子指标的来源表不存在, tableId: " + atomicMetric.getSourceTableId());
        }

        // 构建完整表名
        String sourceTableFullName = sourceTable.getDatabaseName() + "." + sourceTable.getTableCode();

        // 使用SqlBuilderUtil生成SQL
        try {
            return SqlBuilderUtil.buildDerivedMetricSql(
                    atomicMetric.getTechnicalCaliber(),
                    sourceTableFullName,
                    businessConditions,
                    timePeriod,
                    statisticalDimensions
            );
        } catch (Exception e) {
            log.error("SQL生成失败", e);
            throw new BusinessException(500, "SQL生成失败: " + e.getMessage());
        }
    }
}
