package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 原子指标更新DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "原子指标更新请求")
public class AtomicMetricUpdateDTO {

    @ApiModelProperty(value = "指标ID", required = true, example = "1")
    @NotNull(message = "指标ID不能为空")
    private Long id;

    @ApiModelProperty(value = "指标编码", example = "order_amount")
    private String metricCode;

    @ApiModelProperty(value = "指标名称", example = "订单金额")
    private String metricName;

    @ApiModelProperty(value = "英文名称", example = "Order Amount")
    private String metricNameEn;

    @ApiModelProperty(value = "业务口径", example = "统计所有已支付订单的实付金额总和")
    private String businessCaliber;

    @ApiModelProperty(value = "技术口径（计算逻辑）", example = "SUM(pay_amount)")
    private String technicalCaliber;

    @ApiModelProperty(value = "数据类型", example = "numeric")
    private String dataType;

    @ApiModelProperty(value = "单位", example = "元")
    private String unit;

    @ApiModelProperty(value = "数据来源表ID", example = "1")
    private Long sourceTableId;

    @ApiModelProperty(value = "来源字段名", example = "pay_amount")
    private String sourceField;

    @ApiModelProperty(value = "统计粒度", example = "detail")
    private String statisticalGranularity;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "负责人", example = "数据分析师")
    private String responsiblePerson;

    @ApiModelProperty(value = "状态", example = "published")
    private String status;
}
