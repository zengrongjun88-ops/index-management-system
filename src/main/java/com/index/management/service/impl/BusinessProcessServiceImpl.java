package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.BusinessProcessCreateDTO;
import com.index.management.dto.request.BusinessProcessQueryDTO;
import com.index.management.dto.request.BusinessProcessUpdateDTO;
import com.index.management.entity.BusinessProcess;
import com.index.management.entity.DataDomain;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.BusinessProcessMapper;
import com.index.management.mapper.DataDomainMapper;
import com.index.management.service.BusinessProcessService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 业务过程服务实现类
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class BusinessProcessServiceImpl implements BusinessProcessService {

    @Resource
    private BusinessProcessMapper businessProcessMapper;

    @Resource
    private DataDomainMapper dataDomainMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(BusinessProcessCreateDTO createDTO) {
        log.info("创建业务过程, processCode: {}, processName: {}, domainId: {}",
                createDTO.getProcessCode(), createDTO.getProcessName(), createDTO.getDomainId());

        // 校验数据域是否存在
        DataDomain domain = dataDomainMapper.selectById(createDTO.getDomainId());
        if (domain == null) {
            throw new BusinessException(404, "数据域不存在, id: " + createDTO.getDomainId());
        }

        // 校验过程编码是否已存在
        if (businessProcessMapper.existsByProcessCode(createDTO.getProcessCode(), null)) {
            throw new BusinessException(400, "过程编码已存在: " + createDTO.getProcessCode());
        }

        // 创建业务过程实体
        BusinessProcess process = new BusinessProcess();
        BeanUtils.copyProperties(createDTO, process);

        businessProcessMapper.insert(process);
        log.info("业务过程创建成功, id: {}", process.getId());

        return process.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(BusinessProcessUpdateDTO updateDTO) {
        log.info("更新业务过程, id: {}", updateDTO.getId());

        // 检查业务过程是否存在
        BusinessProcess existingProcess = businessProcessMapper.selectById(updateDTO.getId());
        if (existingProcess == null) {
            throw new BusinessException(404, "业务过程不存在, id: " + updateDTO.getId());
        }

        // 如果修改了数据域，校验新数据域是否存在
        if (updateDTO.getDomainId() != null && !updateDTO.getDomainId().equals(existingProcess.getDomainId())) {
            DataDomain domain = dataDomainMapper.selectById(updateDTO.getDomainId());
            if (domain == null) {
                throw new BusinessException(404, "数据域不存在, id: " + updateDTO.getDomainId());
            }
        }

        // 如果修改了编码，需要校验新编码是否重复
        if (StringUtils.hasText(updateDTO.getProcessCode())
                && !updateDTO.getProcessCode().equals(existingProcess.getProcessCode())) {
            if (businessProcessMapper.existsByProcessCode(updateDTO.getProcessCode(), updateDTO.getId())) {
                throw new BusinessException(400, "过程编码已存在: " + updateDTO.getProcessCode());
            }
        }

        // 更新业务过程
        BusinessProcess process = new BusinessProcess();
        BeanUtils.copyProperties(updateDTO, process);
        businessProcessMapper.updateById(process);

        log.info("业务过程更新成功, id: {}", updateDTO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除业务过程, id: {}", id);

        // 检查业务过程是否存在
        BusinessProcess process = businessProcessMapper.selectById(id);
        if (process == null) {
            throw new BusinessException(404, "业务过程不存在, id: " + id);
        }

        // 业务过程是最底层，无需检查级联关系
        // 逻辑删除
        businessProcessMapper.deleteById(id);
        log.info("业务过程删除成功, id: {}", id);
    }

    @Override
    public BusinessProcess getById(Long id) {
        BusinessProcess process = businessProcessMapper.selectById(id);
        if (process == null) {
            throw new BusinessException(404, "业务过程不存在, id: " + id);
        }
        return process;
    }

    @Override
    public BusinessProcess getByProcessCode(String processCode) {
        BusinessProcess process = businessProcessMapper.selectByProcessCode(processCode);
        if (process == null) {
            throw new BusinessException(404, "业务过程不存在, processCode: " + processCode);
        }
        return process;
    }

    @Override
    public List<BusinessProcess> listByDomainId(Long domainId) {
        return businessProcessMapper.selectByDomainId(domainId);
    }

    @Override
    public Page<BusinessProcess> page(BusinessProcessQueryDTO queryDTO) {
        Page<BusinessProcess> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<BusinessProcess> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 过程编码模糊查询
        if (StringUtils.hasText(queryDTO.getProcessCode())) {
            wrapper.like("process_code", queryDTO.getProcessCode());
        }

        // 过程名称模糊查询
        if (StringUtils.hasText(queryDTO.getProcessName())) {
            wrapper.like("process_name", queryDTO.getProcessName());
        }

        // 数据域ID精确查询
        if (queryDTO.getDomainId() != null) {
            wrapper.eq("domain_id", queryDTO.getDomainId());
        }

        // 状态精确查询
        if (queryDTO.getStatus() != null) {
            wrapper.eq("status", queryDTO.getStatus());
        }

        wrapper.orderByAsc("id");

        return businessProcessMapper.selectPage(page, wrapper);
    }
}
