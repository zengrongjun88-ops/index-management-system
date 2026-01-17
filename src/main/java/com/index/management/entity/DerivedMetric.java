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
 * 派生指标实体类
 *
 * 派生指标 = 原子指标 + 业务限定 + 时间周期 + 统计维度
 * 例如：近7日APP端订单金额
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("derived_metric")
@ApiModel(description = "派生指标实体")
public class DerivedMetric extends BaseEntity {

    @ApiModelProperty(value = "派生指标编码", required = true, example = "order_amount_7d_app")
    private String metricCode;

    @ApiModelProperty(value = "派生指标名称", required = true, example = "近7日APP端订单金额")
    private String metricName;

    @ApiModelProperty(value = "关联原子指标ID", required = true, example = "1")
    private Long atomicMetricId;

    @ApiModelProperty(value = "业务限定（JSON）", example = "{\"channel\":\"APP\",\"user_level\":\"VIP\"}")
    private String businessConditions;

    @ApiModelProperty(value = "时间周期", required = true, example = "last_7d")
    private String timePeriod;

    @ApiModelProperty(value = "统计维度（逗号分隔）", example = "category_id,city")
    private String statisticalDimensions;

    @ApiModelProperty(value = "计算SQL（自动生成）", required = true)
    private String calculatedSql;

    @ApiModelProperty(value = "更新频率", example = "day")
    private String updateFrequency;

    @ApiModelProperty(value = "生效时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime effectiveTime;

    @ApiModelProperty(value = "所属数据域ID", example = "1")
    private Long domainId;

    @ApiModelProperty(value = "负责人", example = "数据分析师")
    private String responsiblePerson;

    @ApiModelProperty(value = "状态", example = "draft")
    private String status;
}
