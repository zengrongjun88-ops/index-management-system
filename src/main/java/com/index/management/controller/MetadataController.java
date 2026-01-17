package com.index.management.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.PageResult;
import com.index.management.common.Result;
import com.index.management.dto.request.MetadataSyncDTO;
import com.index.management.dto.request.MetadataTableQueryDTO;
import com.index.management.entity.MetadataField;
import com.index.management.entity.MetadataTable;
import com.index.management.service.MetadataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 元数据管理Controller
 *
 * 提供元数据同步和查询功能
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Api(tags = "元数据管理")
@RestController
@RequestMapping("/metadata")
public class MetadataController {

    @Resource
    private MetadataService metadataService;

    @ApiOperation("同步元数据")
    @PostMapping("/sync/{sourceId}")
    public Result<Map<String, Object>> syncMetadata(
            @ApiParam(value = "数据源ID", required = true) @PathVariable Long sourceId,
            @Validated @RequestBody MetadataSyncDTO syncDTO) {
        Map<String, Object> result = metadataService.syncMetadata(sourceId, syncDTO);
        return Result.success(result);
    }

    @ApiOperation("根据ID查询元数据表")
    @GetMapping("/tables/{id}")
    public Result<MetadataTable> getTableById(
            @ApiParam(value = "元数据表ID", required = true) @PathVariable Long id) {
        MetadataTable table = metadataService.getTableById(id);
        return Result.success(table);
    }

    @ApiOperation("根据数据源ID和表编码查询元数据表")
    @GetMapping("/tables/source/{sourceId}/code/{tableCode}")
    public Result<MetadataTable> getTableBySourceIdAndTableCode(
            @ApiParam(value = "数据源ID", required = true) @PathVariable Long sourceId,
            @ApiParam(value = "表编码", required = true) @PathVariable String tableCode) {
        MetadataTable table = metadataService.getTableBySourceIdAndTableCode(sourceId, tableCode);
        return Result.success(table);
    }

    @ApiOperation("分页查询元数据表")
    @PostMapping("/tables/page")
    public Result<PageResult<MetadataTable>> pageTable(@RequestBody MetadataTableQueryDTO queryDTO) {
        Page<MetadataTable> page = metadataService.pageTable(queryDTO);
        PageResult<MetadataTable> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }

    @ApiOperation("根据表ID查询字段列表")
    @GetMapping("/tables/{tableId}/fields")
    public Result<List<MetadataField>> listFieldsByTableId(
            @ApiParam(value = "元数据表ID", required = true) @PathVariable Long tableId) {
        List<MetadataField> fields = metadataService.listFieldsByTableId(tableId);
        return Result.success(fields);
    }

    @ApiOperation("删除元数据表")
    @DeleteMapping("/tables/{id}")
    public Result<Void> deleteTable(
            @ApiParam(value = "元数据表ID", required = true) @PathVariable Long id) {
        metadataService.deleteTable(id);
        return Result.success();
    }
}
