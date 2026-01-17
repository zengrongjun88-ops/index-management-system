package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 派生指标查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "派生指标查询请求")
public class DerivedMetricQueryDTO {

    @ApiModelProperty(value = "指标编码（模糊查询）", example = "order")
    private String metricCode;

    @ApiModelProperty(value = "指标名称（模糊查询）", example = "订单")
    private String metricName;

    @ApiModelProperty(value = "关联原子指标ID", example = "1")
    private Long atomicMetricId;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "时间周期", example = "last_7d")
    private String timePeriod;

    @ApiModelProperty(value = "状态", example = "published")
    private String status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
