package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 原子指标创建DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "原子指标创建请求")
public class AtomicMetricCreateDTO {

    @ApiModelProperty(value = "指标编码", required = true, example = "order_amount")
    @NotBlank(message = "指标编码不能为空")
    private String metricCode;

    @ApiModelProperty(value = "指标名称", required = true, example = "订单金额")
    @NotBlank(message = "指标名称不能为空")
    private String metricName;

    @ApiModelProperty(value = "英文名称", example = "Order Amount")
    private String metricNameEn;

    @ApiModelProperty(value = "业务口径", required = true, example = "统计所有已支付订单的实付金额总和")
    @NotBlank(message = "业务口径不能为空")
    private String businessCaliber;

    @ApiModelProperty(value = "技术口径（计算逻辑）", required = true, example = "SUM(pay_amount)")
    @NotBlank(message = "技术口径不能为空")
    private String technicalCaliber;

    @ApiModelProperty(value = "数据类型", required = true, example = "numeric")
    @NotBlank(message = "数据类型不能为空")
    private String dataType;

    @ApiModelProperty(value = "单位", example = "元")
    private String unit;

    @ApiModelProperty(value = "数据来源表ID", required = true, example = "1")
    @NotNull(message = "数据来源表ID不能为空")
    private Long sourceTableId;

    @ApiModelProperty(value = "来源字段名", required = true, example = "pay_amount")
    @NotBlank(message = "来源字段名不能为空")
    private String sourceField;

    @ApiModelProperty(value = "统计粒度", example = "detail")
    private String statisticalGranularity;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "负责人", required = true, example = "数据分析师")
    @NotBlank(message = "负责人不能为空")
    private String responsiblePerson;
}
