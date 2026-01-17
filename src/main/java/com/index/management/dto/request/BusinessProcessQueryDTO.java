package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 业务过程查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "业务过程查询请求")
public class BusinessProcessQueryDTO {

    @ApiModelProperty(value = "过程编码（模糊查询）", example = "PLACE_ORDER")
    private String processCode;

    @ApiModelProperty(value = "过程名称（模糊查询）", example = "下单")
    private String processName;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
