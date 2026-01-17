package com.index.management.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.PageResult;
import com.index.management.common.Result;
import com.index.management.dto.request.*;
import com.index.management.entity.BusinessProcess;
import com.index.management.entity.BusinessSector;
import com.index.management.entity.DataDomain;
import com.index.management.service.BusinessProcessService;
import com.index.management.service.BusinessSectorService;
import com.index.management.service.DataDomainService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 业务分类管理Controller
 *
 * 统一管理业务板块、数据域、业务过程的三级分类体系
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Api(tags = "业务分类管理")
@RestController
@RequestMapping("/business")
public class BusinessCategoryController {

    @Resource
    private BusinessSectorService businessSectorService;

    @Resource
    private DataDomainService dataDomainService;

    @Resource
    private BusinessProcessService businessProcessService;

    // ==================== 业务板块管理 ====================

    @ApiOperation("创建业务板块")
    @PostMapping("/sectors")
    public Result<Long> createSector(@Validated @RequestBody BusinessSectorCreateDTO createDTO) {
        Long id = businessSectorService.create(createDTO);
        return Result.success(id);
    }

    @ApiOperation("更新业务板块")
    @PutMapping("/sectors/{id}")
    public Result<Void> updateSector(
            @ApiParam(value = "业务板块ID", required = true) @PathVariable Long id,
            @Validated @RequestBody BusinessSectorUpdateDTO updateDTO) {
        updateDTO.setId(id);
        businessSectorService.update(updateDTO);
        return Result.success();
    }

    @ApiOperation("删除业务板块")
    @DeleteMapping("/sectors/{id}")
    public Result<Void> deleteSector(
            @ApiParam(value = "业务板块ID", required = true) @PathVariable Long id) {
        businessSectorService.delete(id);
        return Result.success();
    }

    @ApiOperation("根据ID查询业务板块")
    @GetMapping("/sectors/{id}")
    public Result<BusinessSector> getSectorById(
            @ApiParam(value = "业务板块ID", required = true) @PathVariable Long id) {
        BusinessSector sector = businessSectorService.getById(id);
        return Result.success(sector);
    }

    @ApiOperation("根据编码查询业务板块")
    @GetMapping("/sectors/code/{code}")
    public Result<BusinessSector> getSectorByCode(
            @ApiParam(value = "板块编码", required = true) @PathVariable String code) {
        BusinessSector sector = businessSectorService.getBySectorCode(code);
        return Result.success(sector);
    }

    @ApiOperation("查询所有业务板块列表")
    @GetMapping("/sectors/list")
    public Result<List<BusinessSector>> listAllSectors() {
        List<BusinessSector> list = businessSectorService.listAll();
        return Result.success(list);
    }

    @ApiOperation("分页查询业务板块")
    @PostMapping("/sectors/page")
    public Result<PageResult<BusinessSector>> pageSectors(@RequestBody BusinessSectorQueryDTO queryDTO) {
        Page<BusinessSector> page = businessSectorService.page(queryDTO);
        PageResult<BusinessSector> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }

    // ==================== 数据域管理 ====================

    @ApiOperation("创建数据域")
    @PostMapping("/domains")
    public Result<Long> createDomain(@Validated @RequestBody DataDomainCreateDTO createDTO) {
        Long id = dataDomainService.create(createDTO);
        return Result.success(id);
    }

    @ApiOperation("更新数据域")
    @PutMapping("/domains/{id}")
    public Result<Void> updateDomain(
            @ApiParam(value = "数据域ID", required = true) @PathVariable Long id,
            @Validated @RequestBody DataDomainUpdateDTO updateDTO) {
        updateDTO.setId(id);
        dataDomainService.update(updateDTO);
        return Result.success();
    }

    @ApiOperation("删除数据域")
    @DeleteMapping("/domains/{id}")
    public Result<Void> deleteDomain(
            @ApiParam(value = "数据域ID", required = true) @PathVariable Long id) {
        dataDomainService.delete(id);
        return Result.success();
    }

    @ApiOperation("根据ID查询数据域")
    @GetMapping("/domains/{id}")
    public Result<DataDomain> getDomainById(
            @ApiParam(value = "数据域ID", required = true) @PathVariable Long id) {
        DataDomain domain = dataDomainService.getById(id);
        return Result.success(domain);
    }

    @ApiOperation("根据编码查询数据域")
    @GetMapping("/domains/code/{code}")
    public Result<DataDomain> getDomainByCode(
            @ApiParam(value = "域编码", required = true) @PathVariable String code) {
        DataDomain domain = dataDomainService.getByDomainCode(code);
        return Result.success(domain);
    }

    @ApiOperation("根据业务板块ID查询数据域列表")
    @GetMapping("/domains/by-sector/{sectorId}")
    public Result<List<DataDomain>> listDomainsBySectorId(
            @ApiParam(value = "业务板块ID", required = true) @PathVariable Long sectorId) {
        List<DataDomain> list = dataDomainService.listBySectorId(sectorId);
        return Result.success(list);
    }

    @ApiOperation("分页查询数据域")
    @PostMapping("/domains/page")
    public Result<PageResult<DataDomain>> pageDomains(@RequestBody DataDomainQueryDTO queryDTO) {
        Page<DataDomain> page = dataDomainService.page(queryDTO);
        PageResult<DataDomain> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }

    // ==================== 业务过程管理 ====================

    @ApiOperation("创建业务过程")
    @PostMapping("/processes")
    public Result<Long> createProcess(@Validated @RequestBody BusinessProcessCreateDTO createDTO) {
        Long id = businessProcessService.create(createDTO);
        return Result.success(id);
    }

    @ApiOperation("更新业务过程")
    @PutMapping("/processes/{id}")
    public Result<Void> updateProcess(
            @ApiParam(value = "业务过程ID", required = true) @PathVariable Long id,
            @Validated @RequestBody BusinessProcessUpdateDTO updateDTO) {
        updateDTO.setId(id);
        businessProcessService.update(updateDTO);
        return Result.success();
    }

    @ApiOperation("删除业务过程")
    @DeleteMapping("/processes/{id}")
    public Result<Void> deleteProcess(
            @ApiParam(value = "业务过程ID", required = true) @PathVariable Long id) {
        businessProcessService.delete(id);
        return Result.success();
    }

    @ApiOperation("根据ID查询业务过程")
    @GetMapping("/processes/{id}")
    public Result<BusinessProcess> getProcessById(
            @ApiParam(value = "业务过程ID", required = true) @PathVariable Long id) {
        BusinessProcess process = businessProcessService.getById(id);
        return Result.success(process);
    }

    @ApiOperation("根据编码查询业务过程")
    @GetMapping("/processes/code/{code}")
    public Result<BusinessProcess> getProcessByCode(
            @ApiParam(value = "过程编码", required = true) @PathVariable String code) {
        BusinessProcess process = businessProcessService.getByProcessCode(code);
        return Result.success(process);
    }

    @ApiOperation("根据数据域ID查询业务过程列表")
    @GetMapping("/processes/by-domain/{domainId}")
    public Result<List<BusinessProcess>> listProcessesByDomainId(
            @ApiParam(value = "数据域ID", required = true) @PathVariable Long domainId) {
        List<BusinessProcess> list = businessProcessService.listByDomainId(domainId);
        return Result.success(list);
    }

    @ApiOperation("分页查询业务过程")
    @PostMapping("/processes/page")
    public Result<PageResult<BusinessProcess>> pageProcesses(@RequestBody BusinessProcessQueryDTO queryDTO) {
        Page<BusinessProcess> page = businessProcessService.page(queryDTO);
        PageResult<BusinessProcess> pageResult = new PageResult<>(
                page.getRecords(),
                page.getTotal(),
                (int) page.getCurrent(),
                (int) page.getSize()
        );
        return Result.success(pageResult);
    }
}
