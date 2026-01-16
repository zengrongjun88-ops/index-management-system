package com.index.management.dto;

import lombok.Data;

@Data
public class IndexMetricUpdateDTO {

    private String name;

    private String type;

    private String unit;

    private String description;

    private Integer status;

    private String category;

    private Double threshold;

    private String updatedBy;

}
