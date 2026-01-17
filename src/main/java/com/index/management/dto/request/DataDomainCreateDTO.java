package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 数据域创建DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "数据域创建请求")
public class DataDomainCreateDTO {

    @ApiModelProperty(value = "域编码", required = true, example = "TRADE")
    @NotBlank(message = "域编码不能为空")
    private String domainCode;

    @ApiModelProperty(value = "域名称", required = true, example = "交易域")
    @NotBlank(message = "域名称不能为空")
    private String domainName;

    @ApiModelProperty(value = "所属业务板块ID", required = true, example = "1")
    @NotNull(message = "业务板块ID不能为空")
    private Long sectorId;

    @ApiModelProperty(value = "域描述", example = "涵盖所有交易相关的业务数据")
    private String description;

    @ApiModelProperty(value = "核心实体（JSON数组）", example = "[\"订单\",\"支付\",\"退款\"]")
    private String coreEntities;

    @ApiModelProperty(value = "数据源（JSON数组）", example = "[\"trade_db\",\"payment_db\"]")
    private String dataSources;

    @ApiModelProperty(value = "负责人", example = "李四")
    private String responsiblePerson;

    @ApiModelProperty(value = "状态：1-启用，0-停用", required = true, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;
}
