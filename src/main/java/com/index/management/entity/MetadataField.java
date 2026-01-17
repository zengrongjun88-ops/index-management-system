package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 元数据字段实体类
 *
 * 存储表的字段（列）信息
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("metadata_field")
@ApiModel(description = "元数据字段实体")
public class MetadataField extends BaseEntity {

    @ApiModelProperty(value = "所属表ID", required = true, example = "1")
    private Long tableId;

    @ApiModelProperty(value = "字段名", required = true, example = "order_id")
    private String fieldName;

    @ApiModelProperty(value = "中文名称", example = "订单ID")
    private String fieldNameCn;

    @ApiModelProperty(value = "数据类型", required = true, example = "BIGINT")
    private String fieldType;

    @ApiModelProperty(value = "字段长度", example = "20")
    private Integer fieldLength;

    @ApiModelProperty(value = "是否主键：1-是，0-否", example = "1")
    private Integer isPrimaryKey;

    @ApiModelProperty(value = "是否分区字段：1-是，0-否", example = "0")
    private Integer isPartition;

    @ApiModelProperty(value = "是否可空：1-是，0-否", example = "0")
    private Integer isNullable;

    @ApiModelProperty(value = "默认值", example = "0")
    private String defaultValue;

    @ApiModelProperty(value = "字段说明", example = "订单的唯一标识")
    private String fieldComment;
}
