package com.index.management.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.PageResult;
import com.index.management.common.Result;
import com.index.management.dto.request.DataSourceCreateDTO;
import com.index.management.dto.request.DataSourceQueryDTO;
import com.index.management.dto.request.DataSourceUpdateDTO;
import com.index.management.entity.DataSource;
import com.index.management.service.DataSourceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 数据源管理Controller
 *
 * 提供数据源的CRUD操作和连接测试功能
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Api(tags = "数据源管理")
@RestController
@RequestMapping("/datasources")
public class DataSourceController {

    @Resource
    private DataSourceService dataSourceService;

    @ApiOperation("创建数据源")
    @PostMapping
    public Result<Long> create(@Validated @RequestBody DataSourceCreateDTO createDTO) {
        Long id = dataSourceService.create(createDTO);
        return Result.success(id);
    }

    @ApiOperation("更新数据源")
    @PutMapping("/{id}")
    public Result<Void> update(
            @ApiParam(value = "数据源ID", required = true) @PathVariable Long id,
            @Validated @RequestBody DataSourceUpdateDTO updateDTO) {
        updateDTO.setId(id);
        dataSourceService.update(updateDTO);
        return Result.success();
    }

    @ApiOperation("删除数据源")
    @DeleteMapping("/{id}")
    public Result<Void> delete(
            @ApiParam(value = "数据源ID", required = true) @PathVariable Long id) {
        dataSourceService.delete(id);
        return Result.success();
    }

    @ApiOperation("根据ID查询数据源")
    @GetMapping("/{id}")
    public Result<DataSource> getById(
            @ApiParam(value = "数据源ID", required = true) @PathVariable Long id) {
        DataSource dataSource = dataSourceService.getById(id);
        return Result.success(dataSource);
    }

    @ApiOperation("根据编码查询数据源")
    @GetMapping("/code/{code}")
    public Result<DataSource> getByCode(
            @ApiParam(value = "数据源编码", required = true) @PathVariable String code) {
        DataSource dataSource = dataSourceService.getBySourceCode(code);
        return Result.success(dataSource);
    }

    @ApiOperation("查询所有数据源列表")
    @GetMapping("/list")
    public Result<List<DataSource>> listAll() {
        List<DataSource> list = dataSourceService.listAll();
        return Result.success(list);
    }

    @ApiOperation("分页查询数据源")
    @PostMapping("/page")
    public Result<PageResult<DataSource>> page(@RequestBody DataSourceQueryDTO queryDTO) {
        Page<DataSource> page = dataSourceService.page(queryDTO);
        PageResult<DataSource> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }

    @ApiOperation("测试数据源连接")
    @PostMapping("/{id}/test-connection")
    public Result<String> testConnection(
            @ApiParam(value = "数据源ID", required = true) @PathVariable Long id) {
        String result = dataSourceService.testConnection(id);
        return Result.success(result);
    }
}
