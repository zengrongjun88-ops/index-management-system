package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 业务过程创建DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "业务过程创建请求")
public class BusinessProcessCreateDTO {

    @ApiModelProperty(value = "过程编码", required = true, example = "PLACE_ORDER")
    @NotBlank(message = "过程编码不能为空")
    private String processCode;

    @ApiModelProperty(value = "过程名称", required = true, example = "下单")
    @NotBlank(message = "过程名称不能为空")
    private String processName;

    @ApiModelProperty(value = "所属数据域ID", required = true, example = "1")
    @NotNull(message = "数据域ID不能为空")
    private Long domainId;

    @ApiModelProperty(value = "过程描述", example = "用户创建订单的业务过程")
    private String description;

    @ApiModelProperty(value = "业务规则", example = "用户选择商品后，提交订单并生成订单号")
    private String businessRules;

    @ApiModelProperty(value = "触发条件", example = "用户点击\"提交订单\"按钮")
    private String triggerCondition;

    @ApiModelProperty(value = "事实表（JSON数组）", example = "[\"dwd_trade_order_detail\"]")
    private String factTables;

    @ApiModelProperty(value = "维度表（JSON数组）", example = "[\"dim_user\",\"dim_product\"]")
    private String dimensionTables;

    @ApiModelProperty(value = "核心指标（JSON数组）", example = "[\"订单金额\",\"订单数\"]")
    private String coreMetrics;

    @ApiModelProperty(value = "负责人", example = "王五")
    private String responsiblePerson;

    @ApiModelProperty(value = "状态：1-启用，0-停用", required = true, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;
}
