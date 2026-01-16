package com.index.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class IndexMetricCreateDTO {

    @NotBlank(message = "Index name cannot be empty")
    private String name;

    @NotBlank(message = "Index code cannot be empty")
    private String code;

    @NotBlank(message = "Index type cannot be empty")
    private String type;

    private String unit;

    private String description;

    @NotNull(message = "Status cannot be null")
    private Integer status;

    private String category;

    private Double threshold;

    private String createdBy;

}
