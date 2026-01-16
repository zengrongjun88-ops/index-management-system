package com.index.management.service.impl;

import com.index.management.common.PageResult;
import com.index.management.dto.IndexMetricCreateDTO;
import com.index.management.dto.IndexMetricQueryDTO;
import com.index.management.dto.IndexMetricUpdateDTO;
import com.index.management.entity.IndexMetric;
import com.index.management.exception.BusinessException;
import com.index.management.repository.IndexMetricRepository;
import com.index.management.service.IndexMetricService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class IndexMetricServiceImpl implements IndexMetricService {

    private final IndexMetricRepository indexMetricRepository;

    @Override
    @Transactional
    public IndexMetric createIndexMetric(IndexMetricCreateDTO createDTO) {
        if (indexMetricRepository.existsByCode(createDTO.getCode())) {
            throw new BusinessException("Index code already exists: " + createDTO.getCode());
        }

        IndexMetric indexMetric = new IndexMetric();
        indexMetric.setName(createDTO.getName());
        indexMetric.setCode(createDTO.getCode());
        indexMetric.setType(createDTO.getType());
        indexMetric.setUnit(createDTO.getUnit());
        indexMetric.setDescription(createDTO.getDescription());
        indexMetric.setStatus(createDTO.getStatus());
        indexMetric.setCategory(createDTO.getCategory());
        indexMetric.setThreshold(createDTO.getThreshold());
        indexMetric.setCreatedBy(createDTO.getCreatedBy());

        IndexMetric saved = indexMetricRepository.save(indexMetric);
        log.info("Created index metric: {}", saved.getCode());
        return saved;
    }

    @Override
    @Transactional
    public IndexMetric updateIndexMetric(Long id, IndexMetricUpdateDTO updateDTO) {
        IndexMetric indexMetric = indexMetricRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Index metric not found with id: " + id));

        if (StringUtils.hasText(updateDTO.getName())) {
            indexMetric.setName(updateDTO.getName());
        }
        if (StringUtils.hasText(updateDTO.getType())) {
            indexMetric.setType(updateDTO.getType());
        }
        if (StringUtils.hasText(updateDTO.getUnit())) {
            indexMetric.setUnit(updateDTO.getUnit());
        }
        if (StringUtils.hasText(updateDTO.getDescription())) {
            indexMetric.setDescription(updateDTO.getDescription());
        }
        if (updateDTO.getStatus() != null) {
            indexMetric.setStatus(updateDTO.getStatus());
        }
        if (StringUtils.hasText(updateDTO.getCategory())) {
            indexMetric.setCategory(updateDTO.getCategory());
        }
        if (updateDTO.getThreshold() != null) {
            indexMetric.setThreshold(updateDTO.getThreshold());
        }
        if (StringUtils.hasText(updateDTO.getUpdatedBy())) {
            indexMetric.setUpdatedBy(updateDTO.getUpdatedBy());
        }

        IndexMetric updated = indexMetricRepository.save(indexMetric);
        log.info("Updated index metric: {}", updated.getCode());
        return updated;
    }

    @Override
    @Transactional
    public void deleteIndexMetric(Long id) {
        if (!indexMetricRepository.existsById(id)) {
            throw new BusinessException("Index metric not found with id: " + id);
        }
        indexMetricRepository.deleteById(id);
        log.info("Deleted index metric with id: {}", id);
    }

    @Override
    public IndexMetric getIndexMetricById(Long id) {
        return indexMetricRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Index metric not found with id: " + id));
    }

    @Override
    public IndexMetric getIndexMetricByCode(String code) {
        return indexMetricRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException("Index metric not found with code: " + code));
    }

    @Override
    public List<IndexMetric> getAllIndexMetrics() {
        return indexMetricRepository.findAll(Sort.by(Sort.Direction.DESC, "createTime"));
    }

    @Override
    public PageResult<IndexMetric> queryIndexMetrics(IndexMetricQueryDTO queryDTO) {
        int pageNum = queryDTO.getPageNum() != null && queryDTO.getPageNum() > 0 ? queryDTO.getPageNum() - 1 : 0;
        int pageSize = queryDTO.getPageSize() != null && queryDTO.getPageSize() > 0 ? queryDTO.getPageSize() : 10;

        Pageable pageable = PageRequest.of(pageNum, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));

        Page<IndexMetric> page;
        if (StringUtils.hasText(queryDTO.getKeyword())) {
            page = indexMetricRepository.searchByKeyword(queryDTO.getKeyword(), pageable);
        } else {
            page = indexMetricRepository.findByConditions(
                    queryDTO.getName(),
                    queryDTO.getType(),
                    queryDTO.getStatus(),
                    pageable
            );
        }

        return new PageResult<>(
                page.getContent(),
                page.getTotalElements(),
                queryDTO.getPageNum(),
                queryDTO.getPageSize()
        );
    }

    @Override
    public List<IndexMetric> getIndexMetricsByType(String type) {
        return indexMetricRepository.findByType(type);
    }

    @Override
    public List<IndexMetric> getIndexMetricsByStatus(Integer status) {
        return indexMetricRepository.findByStatus(status);
    }

}
