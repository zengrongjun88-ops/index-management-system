package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * SQL校验DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "SQL校验请求")
public class SqlValidateDTO {

    @ApiModelProperty(value = "SQL语句", required = true, example = "SUM(pay_amount)")
    @NotBlank(message = "SQL语句不能为空")
    private String sql;

    @ApiModelProperty(value = "SQL类型", example = "calculation")
    private String sqlType;
}
