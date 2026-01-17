package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 数据源创建DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "数据源创建请求")
public class DataSourceCreateDTO {

    @ApiModelProperty(value = "数据源编码", required = true, example = "mysql_prod")
    @NotBlank(message = "数据源编码不能为空")
    private String sourceCode;

    @ApiModelProperty(value = "数据源名称", required = true, example = "生产环境MySQL")
    @NotBlank(message = "数据源名称不能为空")
    private String sourceName;

    @ApiModelProperty(value = "数据源类型", required = true, example = "MySQL")
    @NotBlank(message = "数据源类型不能为空")
    private String sourceType;

    @ApiModelProperty(value = "连接地址", required = true, example = "jdbc:mysql://localhost:3306")
    @NotBlank(message = "连接地址不能为空")
    private String connectionUrl;

    @ApiModelProperty(value = "用户名", required = true, example = "root")
    @NotBlank(message = "用户名不能为空")
    private String username;

    @ApiModelProperty(value = "密码（明文，系统会自动加密）", required = true, example = "123456")
    @NotBlank(message = "密码不能为空")
    private String password;

    @ApiModelProperty(value = "数据库名", example = "trade_db")
    private String databaseName;

    @ApiModelProperty(value = "连接参数（JSON）", example = "{\"useSSL\":\"false\",\"serverTimezone\":\"Asia/Shanghai\"}")
    private String connectionParams;

    @ApiModelProperty(value = "环境", required = true, example = "prod")
    @NotBlank(message = "环境不能为空")
    private String environment;

    @ApiModelProperty(value = "状态：1-启用，0-停用", required = true, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;

    @ApiModelProperty(value = "负责人", example = "DBA")
    private String responsiblePerson;

    @ApiModelProperty(value = "备注", example = "生产环境核心数据库")
    private String remark;
}
