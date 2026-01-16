package com.index.management.service;

import com.index.management.common.PageResult;
import com.index.management.dto.IndexMetricCreateDTO;
import com.index.management.dto.IndexMetricQueryDTO;
import com.index.management.dto.IndexMetricUpdateDTO;
import com.index.management.entity.IndexMetric;

import java.util.List;

public interface IndexMetricService {

    IndexMetric createIndexMetric(IndexMetricCreateDTO createDTO);

    IndexMetric updateIndexMetric(Long id, IndexMetricUpdateDTO updateDTO);

    void deleteIndexMetric(Long id);

    IndexMetric getIndexMetricById(Long id);

    IndexMetric getIndexMetricByCode(String code);

    List<IndexMetric> getAllIndexMetrics();

    PageResult<IndexMetric> queryIndexMetrics(IndexMetricQueryDTO queryDTO);

    List<IndexMetric> getIndexMetricsByType(String type);

    List<IndexMetric> getIndexMetricsByStatus(Integer status);

}
