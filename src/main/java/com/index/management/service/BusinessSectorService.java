package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.BusinessSectorCreateDTO;
import com.index.management.dto.request.BusinessSectorQueryDTO;
import com.index.management.dto.request.BusinessSectorUpdateDTO;
import com.index.management.entity.BusinessSector;

import java.util.List;

/**
 * 业务板块服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface BusinessSectorService {

    /**
     * 创建业务板块
     *
     * @param createDTO 创建DTO
     * @return 业务板块ID
     */
    Long create(BusinessSectorCreateDTO createDTO);

    /**
     * 更新业务板块
     *
     * @param updateDTO 更新DTO
     */
    void update(BusinessSectorUpdateDTO updateDTO);

    /**
     * 删除业务板块
     *
     * @param id 业务板块ID
     */
    void delete(Long id);

    /**
     * 根据ID查询业务板块
     *
     * @param id 业务板块ID
     * @return 业务板块实体
     */
    BusinessSector getById(Long id);

    /**
     * 根据编码查询业务板块
     *
     * @param sectorCode 板块编码
     * @return 业务板块实体
     */
    BusinessSector getBySectorCode(String sectorCode);

    /**
     * 查询所有业务板块列表
     *
     * @return 业务板块列表
     */
    List<BusinessSector> listAll();

    /**
     * 分页查询业务板块
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<BusinessSector> page(BusinessSectorQueryDTO queryDTO);
}
