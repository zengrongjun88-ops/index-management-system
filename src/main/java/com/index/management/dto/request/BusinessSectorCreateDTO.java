package com.index.management.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 业务板块创建DTO
 *
 * @author System
 * @since 1.0.0
 */
@Data
@ApiModel(description = "业务板块创建请求")
public class BusinessSectorCreateDTO {

    @ApiModelProperty(value = "板块编码", required = true, example = "ECOMMERCE")
    @NotBlank(message = "板块编码不能为空")
    private String sectorCode;

    @ApiModelProperty(value = "板块名称", required = true, example = "电商业务")
    @NotBlank(message = "板块名称不能为空")
    private String sectorName;

    @ApiModelProperty(value = "板块描述", example = "电子商务相关的所有业务")
    private String description;

    @ApiModelProperty(value = "负责部门", example = "电商事业部")
    private String responsibleDept;

    @ApiModelProperty(value = "负责人", example = "张三")
    private String responsiblePerson;

    @ApiModelProperty(value = "排序号", example = "1")
    private Integer sortOrder;

    @ApiModelProperty(value = "状态：1-启用，0-停用", required = true, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;
}
