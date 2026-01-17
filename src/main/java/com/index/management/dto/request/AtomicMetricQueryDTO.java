package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 原子指标查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "原子指标查询请求")
public class AtomicMetricQueryDTO {

    @ApiModelProperty(value = "指标编码（模糊查询）", example = "order")
    private String metricCode;

    @ApiModelProperty(value = "指标名称（模糊查询）", example = "订单")
    private String metricName;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "状态", example = "published")
    private String status;

    @ApiModelProperty(value = "数据类型", example = "numeric")
    private String dataType;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
