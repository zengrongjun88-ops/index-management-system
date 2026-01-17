package com.index.management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.index.management.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据源实体类
 *
 * 存储外部数据源的连接信息，支持MySQL、Hive、Doris等多种数据源类型
 * 密码字段使用AES加密存储
 *
 * @author System
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("data_source")
@ApiModel(description = "数据源实体")
public class DataSource extends BaseEntity {

    @ApiModelProperty(value = "数据源编码", required = true, example = "mysql_prod")
    private String sourceCode;

    @ApiModelProperty(value = "数据源名称", required = true, example = "生产环境MySQL")
    private String sourceName;

    @ApiModelProperty(value = "数据源类型", required = true, example = "MySQL")
    private String sourceType;

    @ApiModelProperty(value = "连接地址", required = true, example = "jdbc:mysql://localhost:3306")
    private String connectionUrl;

    @ApiModelProperty(value = "用户名", required = true, example = "root")
    private String username;

    @ApiModelProperty(value = "密码（AES加密）", required = true)
    private String password;

    @ApiModelProperty(value = "数据库名", example = "trade_db")
    private String databaseName;

    @ApiModelProperty(value = "连接参数（JSON）", example = "{\"useSSL\":\"false\",\"serverTimezone\":\"Asia/Shanghai\"}")
    private String connectionParams;

    @ApiModelProperty(value = "环境", required = true, example = "prod")
    private String environment;

    @ApiModelProperty(value = "状态：1-启用，0-停用", example = "1")
    private Integer status;

    @ApiModelProperty(value = "负责人", example = "DBA")
    private String responsiblePerson;

    @ApiModelProperty(value = "备注", example = "生产环境核心数据库")
    private String remark;
}
