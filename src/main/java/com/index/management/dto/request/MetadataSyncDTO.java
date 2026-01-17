package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 元数据同步DTO
 *
 * 用于从外部数据源同步表和字段元数据
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "元数据同步请求")
public class MetadataSyncDTO {

    @ApiModelProperty(value = "要同步的数据库列表", required = true, example = "[\"trade_db\",\"user_db\"]")
    @NotEmpty(message = "数据库列表不能为空")
    private List<String> databases;

    @ApiModelProperty(value = "是否覆盖已存在的表", example = "false")
    private Boolean overwrite = false;

    @ApiModelProperty(value = "表名过滤（支持通配符）", example = "dwd_*")
    private String tableFilter;
}
