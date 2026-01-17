package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.BusinessProcessCreateDTO;
import com.index.management.dto.request.BusinessProcessQueryDTO;
import com.index.management.dto.request.BusinessProcessUpdateDTO;
import com.index.management.entity.BusinessProcess;

import java.util.List;

/**
 * 业务过程服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface BusinessProcessService {

    /**
     * 创建业务过程
     *
     * @param createDTO 创建DTO
     * @return 业务过程ID
     */
    Long create(BusinessProcessCreateDTO createDTO);

    /**
     * 更新业务过程
     *
     * @param updateDTO 更新DTO
     */
    void update(BusinessProcessUpdateDTO updateDTO);

    /**
     * 删除业务过程
     *
     * @param id 业务过程ID
     */
    void delete(Long id);

    /**
     * 根据ID查询业务过程
     *
     * @param id 业务过程ID
     * @return 业务过程实体
     */
    BusinessProcess getById(Long id);

    /**
     * 根据编码查询业务过程
     *
     * @param processCode 过程编码
     * @return 业务过程实体
     */
    BusinessProcess getByProcessCode(String processCode);

    /**
     * 根据数据域ID查询业务过程列表
     *
     * @param domainId 数据域ID
     * @return 业务过程列表
     */
    List<BusinessProcess> listByDomainId(Long domainId);

    /**
     * 分页查询业务过程
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<BusinessProcess> page(BusinessProcessQueryDTO queryDTO);
}
