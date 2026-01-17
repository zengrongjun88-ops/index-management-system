package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 元数据表实体类
 *
 * 存储从外部数据源同步的表结构元数据信息
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("metadata_table")
@ApiModel(description = "元数据表实体")
public class MetadataTable extends BaseEntity {

    @ApiModelProperty(value = "表编码（表名）", required = true, example = "dwd_trade_order_detail")
    private String tableCode;

    @ApiModelProperty(value = "表名称（中文）", example = "订单明细表")
    private String tableName;

    @ApiModelProperty(value = "所属数据源ID", required = true, example = "1")
    private Long sourceId;

    @ApiModelProperty(value = "数据库名", required = true, example = "trade_db")
    private String databaseName;

    @ApiModelProperty(value = "表类型", example = "fact")
    private String tableType;

    @ApiModelProperty(value = "存储格式", example = "Parquet")
    private String storageFormat;

    @ApiModelProperty(value = "分区字段（逗号分隔）", example = "dt,hour")
    private String partitionFields;

    @ApiModelProperty(value = "主键字段（逗号分隔）", example = "order_id")
    private String primaryKeys;

    @ApiModelProperty(value = "更新频率", example = "day")
    private String updateFrequency;

    @ApiModelProperty(value = "数据量（行数）", example = "1000000")
    private Long rowCount;

    @ApiModelProperty(value = "存储大小", example = "1.2GB")
    private String storageSize;

    @ApiModelProperty(value = "表描述", example = "订单明细数据，包含订单的所有商品信息")
    private String description;

    @ApiModelProperty(value = "负责人", example = "数据开发工程师")
    private String responsiblePerson;

    @ApiModelProperty(value = "最后同步时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime lastSyncTime;
}
