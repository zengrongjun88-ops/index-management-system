package com.index.management.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.PageResult;
import com.index.management.common.Result;
import com.index.management.dto.request.DerivedMetricCreateDTO;
import com.index.management.dto.request.DerivedMetricQueryDTO;
import com.index.management.dto.request.DerivedMetricUpdateDTO;
import com.index.management.dto.request.SqlGenerateDTO;
import com.index.management.entity.DerivedMetric;
import com.index.management.service.DerivedMetricService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 派生指标管理Controller
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Api(tags = "派生指标管理")
@RestController
@RequestMapping("/derived-metrics")
public class DerivedMetricController {

    @Resource
    private DerivedMetricService derivedMetricService;

    @ApiOperation("创建派生指标（自动生成SQL）")
    @PostMapping
    public Result<Long> create(@Validated @RequestBody DerivedMetricCreateDTO createDTO) {
        Long id = derivedMetricService.create(createDTO);
        return Result.success(id);
    }

    @ApiOperation("更新派生指标")
    @PutMapping("/{id}")
    public Result<Void> update(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id,
            @Validated @RequestBody DerivedMetricUpdateDTO updateDTO) {
        updateDTO.setId(id);
        derivedMetricService.update(updateDTO);
        return Result.success();
    }

    @ApiOperation("删除派生指标")
    @DeleteMapping("/{id}")
    public Result<Void> delete(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id) {
        derivedMetricService.delete(id);
        return Result.success();
    }

    @ApiOperation("根据ID查询派生指标")
    @GetMapping("/{id}")
    public Result<DerivedMetric> getById(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id) {
        DerivedMetric metric = derivedMetricService.getById(id);
        return Result.success(metric);
    }

    @ApiOperation("根据编码查询派生指标")
    @GetMapping("/code/{code}")
    public Result<DerivedMetric> getByCode(
            @ApiParam(value = "指标编码", required = true) @PathVariable String code) {
        DerivedMetric metric = derivedMetricService.getByMetricCode(code);
        return Result.success(metric);
    }

    @ApiOperation("根据原子指标ID查询派生指标列表")
    @GetMapping("/by-atomic/{atomicMetricId}")
    public Result<List<DerivedMetric>> listByAtomicMetricId(
            @ApiParam(value = "原子指标ID", required = true) @PathVariable Long atomicMetricId) {
        List<DerivedMetric> list = derivedMetricService.listByAtomicMetricId(atomicMetricId);
        return Result.success(list);
    }

    @ApiOperation("分页查询派生指标")
    @PostMapping("/page")
    public Result<PageResult<DerivedMetric>> page(@RequestBody DerivedMetricQueryDTO queryDTO) {
        Page<DerivedMetric> page = derivedMetricService.page(queryDTO);
        PageResult<DerivedMetric> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }

    @ApiOperation("生成SQL预览")
    @PostMapping("/generate-sql")
    public Result<String> generateSql(@Validated @RequestBody SqlGenerateDTO generateDTO) {
        String sql = derivedMetricService.generateSql(generateDTO);
        return Result.success(sql);
    }

    @ApiOperation("更新指标状态")
    @PutMapping("/{id}/status/{status}")
    public Result<Void> updateStatus(
            @ApiParam(value = "指标ID", required = true) @PathVariable Long id,
            @ApiParam(value = "状态", required = true) @PathVariable String status) {
        derivedMetricService.updateStatus(id, status);
        return Result.success();
    }
}
