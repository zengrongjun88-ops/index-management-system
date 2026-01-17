package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 业务板块实体类
 *
 * 业务板块是最顶层的业务分类，用于划分企业的主要业务领域
 * 例如：电商业务、金融业务、物流业务等
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("business_sector")
@ApiModel(description = "业务板块实体")
public class BusinessSector extends BaseEntity {

    @ApiModelProperty(value = "板块编码", required = true, example = "ECOMMERCE")
    private String sectorCode;

    @ApiModelProperty(value = "板块名称", required = true, example = "电商业务")
    private String sectorName;

    @ApiModelProperty(value = "板块描述", example = "电子商务相关的所有业务")
    private String description;

    @ApiModelProperty(value = "负责部门", example = "电商事业部")
    private String responsibleDept;

    @ApiModelProperty(value = "负责人", example = "张三")
    private String responsiblePerson;

    @ApiModelProperty(value = "排序号", example = "1")
    private Integer sortOrder;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;
}
