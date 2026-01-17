package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 派生指标创建DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "派生指标创建请求")
public class DerivedMetricCreateDTO {

    @ApiModelProperty(value = "派生指标编码", required = true, example = "order_amount_7d_app")
    @NotBlank(message = "派生指标编码不能为空")
    private String metricCode;

    @ApiModelProperty(value = "派生指标名称", required = true, example = "近7日APP端订单金额")
    @NotBlank(message = "派生指标名称不能为空")
    private String metricName;

    @ApiModelProperty(value = "关联原子指标ID", required = true, example = "1")
    @NotNull(message = "原子指标ID不能为空")
    private Long atomicMetricId;

    @ApiModelProperty(value = "业务限定（JSON）", example = "{\"channel\":\"APP\",\"user_level\":\"VIP\"}")
    private String businessConditions;

    @ApiModelProperty(value = "时间周期", required = true, example = "last_7d")
    @NotBlank(message = "时间周期不能为空")
    private String timePeriod;

    @ApiModelProperty(value = "统计维度（逗号分隔）", example = "category_id,city")
    private String statisticalDimensions;

    @ApiModelProperty(value = "更新频率", example = "day")
    private String updateFrequency;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "负责人", example = "数据分析师")
    private String responsiblePerson;
}
