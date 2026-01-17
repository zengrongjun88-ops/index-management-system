package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * SQL生成DTO
 *
 * 用于预览派生指标的SQL生成结果
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "SQL生成请求")
public class SqlGenerateDTO {

    @ApiModelProperty(value = "关联原子指标ID", required = true, example = "1")
    @NotNull(message = "原子指标ID不能为空")
    private Long atomicMetricId;

    @ApiModelProperty(value = "业务限定（JSON）", example = "{\"channel\":\"APP\",\"user_level\":\"VIP\"}")
    private String businessConditions;

    @ApiModelProperty(value = "时间周期", required = true, example = "last_7d")
    @NotBlank(message = "时间周期不能为空")
    private String timePeriod;

    @ApiModelProperty(value = "统计维度（逗号分隔）", example = "category_id,city")
    private String statisticalDimensions;
}
