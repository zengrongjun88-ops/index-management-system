package com.index.management.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.PageResult;
import com.index.management.common.Result;
import com.index.management.dto.request.AtomicMetricCreateDTO;
import com.index.management.dto.request.AtomicMetricQueryDTO;
import com.index.management.dto.request.AtomicMetricUpdateDTO;
import com.index.management.dto.request.SqlValidateDTO;
import com.index.management.entity.AtomicMetric;
import com.index.management.service.AtomicMetricService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 原子指标管理Controller
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Api(tags = "原子指标管理")
@RestController
@RequestMapping("/atomic-metrics")
public class AtomicMetricController {

    @Resource
    private AtomicMetricService atomicMetricService;

    @ApiOperation("创建原子指标")
    @PostMapping
    public Result<Long> create(@Validated @RequestBody AtomicMetricCreateDTO createDTO) {
        Long id = atomicMetricService.create(createDTO);
        return Result.success(id);
    }

    @ApiOperation("更新原子指标")
    @PutMapping("/{id}")
    public Result<Void> update(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id,
            @Validated @RequestBody AtomicMetricUpdateDTO updateDTO) {
        updateDTO.setId(id);
        atomicMetricService.update(updateDTO);
        return Result.success();
    }

    @ApiOperation("删除原子指标")
    @DeleteMapping("/{id}")
    public Result<Void> delete(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id) {
        atomicMetricService.delete(id);
        return Result.success();
    }

    @ApiOperation("根据ID查询原子指标")
    @GetMapping("/{id}")
    public Result<AtomicMetric> getById(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id) {
        AtomicMetric metric = atomicMetricService.getById(id);
        return Result.success(metric);
    }

    @ApiOperation("根据编码查询原子指标")
    @GetMapping("/code/{code}")
    public Result<AtomicMetric> getByCode(
            @ApiParam(value = "指标编码", required = true) @PathVariable String code) {
        AtomicMetric metric = atomicMetricService.getByMetricCode(code);
        return Result.success(metric);
    }

    @ApiOperation("根据数据域ID查询原子指标列表")
    @GetMapping("/by-domain/{domainId}")
    public Result<List<AtomicMetric>> listByDomainId(
            @ApiParam(value = "数据域ID", required = true) @PathVariable Long domainId) {
        List<AtomicMetric> list = atomicMetricService.listByDomainId(domainId);
        return Result.success(list);
    }

    @ApiOperation("分页查询原子指标")
    @PostMapping("/page")
    public Result<PageResult<AtomicMetric>> page(@RequestBody AtomicMetricQueryDTO queryDTO) {
        Page<AtomicMetric> page = atomicMetricService.page(queryDTO);
        PageResult<AtomicMetric> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }

    @ApiOperation("校验SQL")
    @PostMapping("/validate-sql")
    public Result<String> validateSql(@Validated @RequestBody SqlValidateDTO validateDTO) {
        String result = atomicMetricService.validateSql(validateDTO);
        return Result.success(result);
    }

    @ApiOperation("更新指标状态")
    @PutMapping("/{id}/status/{status}")
    public Result<Void> updateStatus(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id,
            @ApiParam(value = "状态", required = true) @PathVariable String status) {
        atomicMetricService.updateStatus(id, status);
        return Result.success();
    }
}
