package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.BusinessSectorCreateDTO;
import com.index.management.dto.request.BusinessSectorQueryDTO;
import com.index.management.dto.request.BusinessSectorUpdateDTO;
import com.index.management.entity.BusinessSector;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.BusinessSectorMapper;
import com.index.management.mapper.DataDomainMapper;
import com.index.management.service.BusinessSectorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 业务板块服务实现类
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class BusinessSectorServiceImpl implements BusinessSectorService {

    @Resource
    private BusinessSectorMapper businessSectorMapper;

    @Resource
    private DataDomainMapper dataDomainMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(BusinessSectorCreateDTO createDTO) {
        log.info("创建业务板块, sectorCode: {}, sectorName: {}",
                createDTO.getSectorCode(), createDTO.getSectorName());

        // 校验板块编码是否已存在
        if (businessSectorMapper.existsBySectorCode(createDTO.getSectorCode(), null)) {
            throw new BusinessException(400, "板块编码已存在: " + createDTO.getSectorCode());
        }

        // 创建业务板块实体
        BusinessSector sector = new BusinessSector();
        BeanUtils.copyProperties(createDTO, sector);

        // 设置默认排序号
        if (sector.getSortOrder() == null) {
            sector.setSortOrder(0);
        }

        businessSectorMapper.insert(sector);
        log.info("业务板块创建成功, id: {}", sector.getId());

        return sector.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(BusinessSectorUpdateDTO updateDTO) {
        log.info("更新业务板块, id: {}", updateDTO.getId());

        // 检查业务板块是否存在
        BusinessSector existingSector = businessSectorMapper.selectById(updateDTO.getId());
        if (existingSector == null) {
            throw new BusinessException(404, "业务板块不存在, id: " + updateDTO.getId());
        }

        // 如果修改了编码，需要校验新编码是否重复
        if (StringUtils.hasText(updateDTO.getSectorCode())
                && !updateDTO.getSectorCode().equals(existingSector.getSectorCode())) {
            if (businessSectorMapper.existsBySectorCode(updateDTO.getSectorCode(), updateDTO.getId())) {
                throw new BusinessException(400, "板块编码已存在: " + updateDTO.getSectorCode());
            }
        }

        // 更新业务板块
        BusinessSector sector = new BusinessSector();
        BeanUtils.copyProperties(updateDTO, sector);
        businessSectorMapper.updateById(sector);

        log.info("业务板块更新成功, id: {}", updateDTO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除业务板块, id: {}", id);

        // 检查业务板块是否存在
        BusinessSector sector = businessSectorMapper.selectById(id);
        if (sector == null) {
            throw new BusinessException(404, "业务板块不存在, id: " + id);
        }

        // 检查是否存在关联的数据域
        Long domainCount = dataDomainMapper.countBySectorId(id);
        if (domainCount > 0) {
            throw new BusinessException(400,
                    "业务板块下存在" + domainCount + "个数据域，无法删除。请先删除关联的数据域。");
        }

        // 逻辑删除
        businessSectorMapper.deleteById(id);
        log.info("业务板块删除成功, id: {}", id);
    }

    @Override
    public BusinessSector getById(Long id) {
        BusinessSector sector = businessSectorMapper.selectById(id);
        if (sector == null) {
            throw new BusinessException(404, "业务板块不存在, id: " + id);
        }
        return sector;
    }

    @Override
    public BusinessSector getBySectorCode(String sectorCode) {
        BusinessSector sector = businessSectorMapper.selectBySectorCode(sectorCode);
        if (sector == null) {
            throw new BusinessException(404, "业务板块不存在, sectorCode: " + sectorCode);
        }
        return sector;
    }

    @Override
    public List<BusinessSector> listAll() {
        QueryWrapper<BusinessSector> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0)
               .orderByAsc("sort_order", "id");
        return businessSectorMapper.selectList(wrapper);
    }

    @Override
    public Page<BusinessSector> page(BusinessSectorQueryDTO queryDTO) {
        Page<BusinessSector> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<BusinessSector> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 板块编码模糊查询
        if (StringUtils.hasText(queryDTO.getSectorCode())) {
            wrapper.like("sector_code", queryDTO.getSectorCode());
        }

        // 板块名称模糊查询
        if (StringUtils.hasText(queryDTO.getSectorName())) {
            wrapper.like("sector_name", queryDTO.getSectorName());
        }

        // 负责部门模糊查询
        if (StringUtils.hasText(queryDTO.getResponsibleDept())) {
            wrapper.like("responsible_dept", queryDTO.getResponsibleDept());
        }

        // 状态精确查询
        if (queryDTO.getStatus() != null) {
            wrapper.eq("status", queryDTO.getStatus());
        }

        wrapper.orderByAsc("sort_order", "id");

        return businessSectorMapper.selectPage(page, wrapper);
    }
}
