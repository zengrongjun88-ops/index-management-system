package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 数据源查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "数据源查询请求")
public class DataSourceQueryDTO {

    @ApiModelProperty(value = "数据源编码（模糊查询）", example = "mysql")
    private String sourceCode;

    @ApiModelProperty(value = "数据源名称（模糊查询）", example = "生产")
    private String sourceName;

    @ApiModelProperty(value = "数据源类型", example = "MySQL")
    private String sourceType;

    @ApiModelProperty(value = "环境", example = "prod")
    private String environment;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
