package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 数据域更新DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "数据域更新请求")
public class DataDomainUpdateDTO {

    @ApiModelProperty(value = "数据域ID", required = true, example = "1")
    @NotNull(message = "数据域ID不能为空")
    private Long id;

    @ApiModelProperty(value = "域编码", example = "TRADE")
    private String domainCode;

    @ApiModelProperty(value = "域名称", example = "交易域")
    private String domainName;

    @ApiModelProperty(value = "所属业务板块ID", example = "1")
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
