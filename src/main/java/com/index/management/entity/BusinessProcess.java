package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 业务过程实体类
 *
 * 业务过程是数据域下的三级分类，描述具体的业务活动
 * 例如：交易域下可以有下单、支付、退款等业务过程
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("business_process")
@ApiModel(description = "业务过程实体")
public class BusinessProcess extends BaseEntity {

    @ApiModelProperty(value = "过程编码", required = true, example = "PLACE_ORDER")
    private String processCode;

    @ApiModelProperty(value = "过程名称", required = true, example = "下单")
    private String processName;

    @ApiModelProperty(value = "所属数据域ID", required = true, example = "1")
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

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;
}
