package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 元数据表查询DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "元数据表查询请求")
public class MetadataTableQueryDTO {

    @ApiModelProperty(value = "表编码（模糊查询）", example = "dwd_trade")
    private String tableCode;

    @ApiModelProperty(value = "表名称（模糊查询）", example = "订单")
    private String tableName;

    @ApiModelProperty(value = "所属数据源ID", example = "1")
    private Long sourceId;

    @ApiModelProperty(value = "数据库名", example = "trade_db")
    private String databaseName;

    @ApiModelProperty(value = "表类型", example = "fact")
    private String tableType;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
}
