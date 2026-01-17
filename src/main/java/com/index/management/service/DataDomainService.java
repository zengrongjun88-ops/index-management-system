package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.DataDomainCreateDTO;
import com.index.management.dto.request.DataDomainQueryDTO;
import com.index.management.dto.request.DataDomainUpdateDTO;
import com.index.management.entity.DataDomain;

import java.util.List;

/**
 * 数据域服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface DataDomainService {

    /**
     * 创建数据域
     *
     * @param createDTO 创建DTO
     * @return 数据域ID
     */
    Long create(DataDomainCreateDTO createDTO);

    /**
     * 更新数据域
     *
     * @param updateDTO 更新DTO
     */
    void update(DataDomainUpdateDTO updateDTO);

    /**
     * 删除数据域
     *
     * @param id 数据域ID
     */
    void delete(Long id);

    /**
     * 根据ID查询数据域
     *
     * @param id 数据域ID
     * @return 数据域实体
     */
    DataDomain getById(Long id);

    /**
     * 根据编码查询数据域
     *
     * @param domainCode 域编码
     * @return 数据域实体
     */
    DataDomain getByDomainCode(String domainCode);

    /**
     * 根据业务板块ID查询数据域列表
     *
     * @param sectorId 业务板块ID
     * @return 数据域列表
     */
    List<DataDomain> listBySectorId(Long sectorId);

    /**
     * 分页查询数据域
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<DataDomain> page(DataDomainQueryDTO queryDTO);
}
