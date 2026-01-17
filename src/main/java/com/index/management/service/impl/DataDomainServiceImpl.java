package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.DataDomainCreateDTO;
import com.index.management.dto.request.DataDomainQueryDTO;
import com.index.management.dto.request.DataDomainUpdateDTO;
import com.index.management.entity.BusinessSector;
import com.index.management.entity.DataDomain;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.BusinessProcessMapper;
import com.index.management.mapper.BusinessSectorMapper;
import com.index.management.mapper.DataDomainMapper;
import com.index.management.service.DataDomainService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 数据域服务实现类
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class DataDomainServiceImpl implements DataDomainService {

    @Resource
    private DataDomainMapper dataDomainMapper;

    @Resource
    private BusinessSectorMapper businessSectorMapper;

    @Resource
    private BusinessProcessMapper businessProcessMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(DataDomainCreateDTO createDTO) {
        log.info("创建数据域, domainCode: {}, domainName: {}, sectorId: {}",
                createDTO.getDomainCode(), createDTO.getDomainName(), createDTO.getSectorId());

        // 校验业务板块是否存在
        BusinessSector sector = businessSectorMapper.selectById(createDTO.getSectorId());
        if (sector == null) {
            throw new BusinessException(404, "业务板块不存在, id: " + createDTO.getSectorId());
        }

        // 校验域编码是否已存在
        if (dataDomainMapper.existsByDomainCode(createDTO.getDomainCode(), null)) {
            throw new BusinessException(400, "域编码已存在: " + createDTO.getDomainCode());
        }

        // 创建数据域实体
        DataDomain domain = new DataDomain();
        BeanUtils.copyProperties(createDTO, domain);

        dataDomainMapper.insert(domain);
        log.info("数据域创建成功, id: {}", domain.getId());

        return domain.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DataDomainUpdateDTO updateDTO) {
        log.info("更新数据域, id: {}", updateDTO.getId());

        // 检查数据域是否存在
        DataDomain existingDomain = dataDomainMapper.selectById(updateDTO.getId());
        if (existingDomain == null) {
            throw new BusinessException(404, "数据域不存在, id: " + updateDTO.getId());
        }

        // 如果修改了业务板块，校验新板块是否存在
        if (updateDTO.getSectorId() != null && !updateDTO.getSectorId().equals(existingDomain.getSectorId())) {
            BusinessSector sector = businessSectorMapper.selectById(updateDTO.getSectorId());
            if (sector == null) {
                throw new BusinessException(404, "业务板块不存在, id: " + updateDTO.getSectorId());
            }
        }

        // 如果修改了编码，需要校验新编码是否重复
        if (StringUtils.hasText(updateDTO.getDomainCode())
                && !updateDTO.getDomainCode().equals(existingDomain.getDomainCode())) {
            if (dataDomainMapper.existsByDomainCode(updateDTO.getDomainCode(), updateDTO.getId())) {
                throw new BusinessException(400, "域编码已存在: " + updateDTO.getDomainCode());
            }
        }

        // 更新数据域
        DataDomain domain = new DataDomain();
        BeanUtils.copyProperties(updateDTO, domain);
        dataDomainMapper.updateById(domain);

        log.info("数据域更新成功, id: {}", updateDTO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除数据域, id: {}", id);

        // 检查数据域是否存在
        DataDomain domain = dataDomainMapper.selectById(id);
        if (domain == null) {
            throw new BusinessException(404, "数据域不存在, id: " + id);
        }

        // 检查是否存在关联的业务过程
        Long processCount = businessProcessMapper.countByDomainId(id);
        if (processCount > 0) {
            throw new BusinessException(400,
                    "数据域下存在" + processCount + "个业务过程，无法删除。请先删除关联的业务过程。");
        }

        // 逻辑删除
        dataDomainMapper.deleteById(id);
        log.info("数据域删除成功, id: {}", id);
    }

    @Override
    public DataDomain getById(Long id) {
        DataDomain domain = dataDomainMapper.selectById(id);
        if (domain == null) {
            throw new BusinessException(404, "数据域不存在, id: " + id);
        }
        return domain;
    }

    @Override
    public DataDomain getByDomainCode(String domainCode) {
        DataDomain domain = dataDomainMapper.selectByDomainCode(domainCode);
        if (domain == null) {
            throw new BusinessException(404, "数据域不存在, domainCode: " + domainCode);
        }
        return domain;
    }

    @Override
    public List<DataDomain> listBySectorId(Long sectorId) {
        return dataDomainMapper.selectBySectorId(sectorId);
    }

    @Override
    public Page<DataDomain> page(DataDomainQueryDTO queryDTO) {
        Page<DataDomain> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<DataDomain> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 域编码模糊查询
        if (StringUtils.hasText(queryDTO.getDomainCode())) {
            wrapper.like("domain_code", queryDTO.getDomainCode());
        }

        // 域名称模糊查询
        if (StringUtils.hasText(queryDTO.getDomainName())) {
            wrapper.like("domain_name", queryDTO.getDomainName());
        }

        // 业务板块ID精确查询
        if (queryDTO.getSectorId() != null) {
            wrapper.eq("sector_id", queryDTO.getSectorId());
        }

        // 状态精确查询
        if (queryDTO.getStatus() != null) {
            wrapper.eq("status", queryDTO.getStatus());
        }

        wrapper.orderByAsc("id");

        return dataDomainMapper.selectPage(page, wrapper);
    }
}
