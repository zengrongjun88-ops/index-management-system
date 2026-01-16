package com.index.management.dto;

import lombok.Data;

@Data
public class IndexMetricQueryDTO {

    private String name;

    private String type;

    private Integer status;

    private String category;

    private String keyword;

    private Integer pageNum = 1;

    private Integer pageSize = 10;

}
