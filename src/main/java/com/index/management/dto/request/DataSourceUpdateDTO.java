package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 数据源更新DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "数据源更新请求")
public class DataSourceUpdateDTO {

    @ApiModelProperty(value = "数据源ID", required = true, example = "1")
    @NotNull(message = "数据源ID不能为空")
    private Long id;

    @ApiModelProperty(value = "数据源编码", example = "mysql_prod")
    private String sourceCode;

    @ApiModelProperty(value = "数据源名称", example = "生产环境MySQL")
    private String sourceName;

    @ApiModelProperty(value = "数据源类型", example = "MySQL")
    private String sourceType;

    @ApiModelProperty(value = "连接地址", example = "jdbc:mysql://localhost:3306")
    private String connectionUrl;

    @ApiModelProperty(value = "用户名", example = "root")
    private String username;

    @ApiModelProperty(value = "密码（明文，如果不修改密码请不要传此字段）", example = "123456")
    private String password;

    @ApiModelProperty(value = "数据库名", example = "trade_db")
    private String databaseName;

    @ApiModelProperty(value = "连接参数（JSON）", example = "{\"useSSL\":\"false\",\"serverTimezone\":\"Asia/Shanghai\"}")
    private String connectionParams;

    @ApiModelProperty(value = "环境", example = "prod")
    private String environment;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;

    @ApiModelProperty(value = "负责人", example = "DBA")
    private String responsiblePerson;

    @ApiModelProperty(value = "备注", example = "生产环境核心数据库")
    private String remark;
}
