package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据域实体类
 *
 * 数据域是业务板块下的二级分类，用于更细粒度地划分业务领域
 * 例如：电商业务板块下可以有交易域、用户域、商品域等
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("data_domain")
@ApiModel(description = "数据域实体")
public class DataDomain extends BaseEntity {

    @ApiModelProperty(value = "域编码", required = true, example = "TRADE")
    private String domainCode;

    @ApiModelProperty(value = "域名称", required = true, example = "交易域")
    private String domainName;

    @ApiModelProperty(value = "所属业务板块ID", required = true, example = "1")
    private Long sectorId;

    @ApiModelProperty(value = "域描述", example = "涵盖所有交易相关的业务数据")
    private String description;

    @ApiModelProperty(value = "核心实体（JSON数组）", example = "[\"订单\",\"支付\",\"退款\"]")
    private String coreEntities;

    @ApiModelProperty(value = "数据源（JSON数组）", example = "[\"trade_db\",\"payment_db\"]")
    private String dataSources;

    @ApiModelProperty(value = "负责人", example = "李四")
    private String responsiblePerson;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;
}
