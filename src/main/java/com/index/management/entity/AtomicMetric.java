package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 原子指标实体类
 *
 * 原子指标是不可再拆分的基本度量单位，是指标体系的基础
 * 例如：订单金额、用户数、商品数等
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("atomic_metric")
@ApiModel(description = "原子指标实体")
public class AtomicMetric extends BaseEntity {

    @ApiModelProperty(value = "指标编码", required = true, example = "order_amount")
    private String metricCode;

    @ApiModelProperty(value = "指标名称", required = true, example = "订单金额")
    private String metricName;

    @ApiModelProperty(value = "英文名称", example = "Order Amount")
    private String metricNameEn;

    @ApiModelProperty(value = "业务口径", required = true, example = "统计所有已支付订单的实付金额总和")
    private String businessCaliber;

    @ApiModelProperty(value = "技术口径（计算逻辑）", required = true, example = "SUM(pay_amount)")
    private String technicalCaliber;

    @ApiModelProperty(value = "数据类型", required = true, example = "numeric")
    private String dataType;

    @ApiModelProperty(value = "单位", example = "元")
    private String unit;

    @ApiModelProperty(value = "数据来源表ID", required = true, example = "1")
    private Long sourceTableId;

    @ApiModelProperty(value = "来源字段名", required = true, example = "pay_amount")
    private String sourceField;

    @ApiModelProperty(value = "统计粒度", example = "detail")
    private String statisticalGranularity;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "负责人", required = true, example = "数据分析师")
    private String responsiblePerson;

    @ApiModelProperty(value = "状态", example = "draft")
    private String status;
}
