package com.index.management.controller;

import com.index.management.common.PageResult;
import com.index.management.common.Result;
import com.index.management.dto.IndexMetricCreateDTO;
import com.index.management.dto.IndexMetricQueryDTO;
import com.index.management.dto.IndexMetricUpdateDTO;
import com.index.management.entity.IndexMetric;
import com.index.management.service.IndexMetricService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Index Metric Management", description = "APIs for managing index metrics")
@RestController
@RequestMapping("/index-metrics")
@RequiredArgsConstructor
public class IndexMetricController {

    private final IndexMetricService indexMetricService;

    @Operation(summary = "Create a new index metric")
    @PostMapping
    public Result<IndexMetric> createIndexMetric(@Valid @RequestBody IndexMetricCreateDTO createDTO) {
        IndexMetric indexMetric = indexMetricService.createIndexMetric(createDTO);
        return Result.success("Index metric created successfully", indexMetric);
    }

    @Operation(summary = "Update an index metric")
    @PutMapping("/{id}")
    public Result<IndexMetric> updateIndexMetric(
            @Parameter(description = "Index metric ID") @PathVariable Long id,
            @Valid @RequestBody IndexMetricUpdateDTO updateDTO) {
        IndexMetric indexMetric = indexMetricService.updateIndexMetric(id, updateDTO);
        return Result.success("Index metric updated successfully", indexMetric);
    }

    @Operation(summary = "Delete an index metric")
    @DeleteMapping("/{id}")
    public Result<Void> deleteIndexMetric(@Parameter(description = "Index metric ID") @PathVariable Long id) {
        indexMetricService.deleteIndexMetric(id);
        return Result.success("Index metric deleted successfully");
    }

    @Operation(summary = "Get index metric by ID")
    @GetMapping("/{id}")
    public Result<IndexMetric> getIndexMetricById(@Parameter(description = "Index metric ID") @PathVariable Long id) {
        IndexMetric indexMetric = indexMetricService.getIndexMetricById(id);
        return Result.success(indexMetric);
    }

    @Operation(summary = "Get index metric by code")
    @GetMapping("/code/{code}")
    public Result<IndexMetric> getIndexMetricByCode(@Parameter(description = "Index metric code") @PathVariable String code) {
        IndexMetric indexMetric = indexMetricService.getIndexMetricByCode(code);
        return Result.success(indexMetric);
    }

    @Operation(summary = "Get all index metrics")
    @GetMapping
    public Result<List<IndexMetric>> getAllIndexMetrics() {
        List<IndexMetric> indexMetrics = indexMetricService.getAllIndexMetrics();
        return Result.success(indexMetrics);
    }

    @Operation(summary = "Query index metrics with pagination")
    @PostMapping("/query")
    public Result<PageResult<IndexMetric>> queryIndexMetrics(@RequestBody IndexMetricQueryDTO queryDTO) {
        PageResult<IndexMetric> pageResult = indexMetricService.queryIndexMetrics(queryDTO);
        return Result.success(pageResult);
    }

    @Operation(summary = "Get index metrics by type")
    @GetMapping("/type/{type}")
    public Result<List<IndexMetric>> getIndexMetricsByType(@Parameter(description = "Index metric type") @PathVariable String type) {
        List<IndexMetric> indexMetrics = indexMetricService.getIndexMetricsByType(type);
        return Result.success(indexMetrics);
    }

    @Operation(summary = "Get index metrics by status")
    @GetMapping("/status/{status}")
    public Result<List<IndexMetric>> getIndexMetricsByStatus(@Parameter(description = "Index metric status") @PathVariable Integer status) {
        List<IndexMetric> indexMetrics = indexMetricService.getIndexMetricsByStatus(status);
        return Result.success(indexMetrics);
    }

}
