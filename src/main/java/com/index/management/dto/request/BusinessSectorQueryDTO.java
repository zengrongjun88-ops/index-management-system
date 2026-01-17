package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 业务板块查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "业务板块查询请求")
public class BusinessSectorQueryDTO {

    @ApiModelProperty(value = "板块编码（模糊查询）", example = "ECOMMERCE")
    private String sectorCode;

    @ApiModelProperty(value = "板块名称（模糊查询）", example = "电商")
    private String sectorName;

    @ApiModelProperty(value = "负责部门（模糊查询）", example = "电商")
    private String responsibleDept;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
