package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 数据域查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "数据域查询请求")
public class DataDomainQueryDTO {

    @ApiModelProperty(value = "域编码（模糊查询）", example = "TRADE")
    private String domainCode;

    @ApiModelProperty(value = "域名称（模糊查询）", example = "交易")
    private String domainName;

    @ApiModelProperty(value = "所属业务板块ID", example = "1")
    private Long sectorId;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
