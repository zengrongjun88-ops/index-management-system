package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.DataDomain;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 数据域Mapper接口
 *
 * 提供数据域的数据访问操作
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface DataDomainMapper extends BaseMapper<DataDomain> {

    /**
     * 根据域编码查询
     *
     * @param domainCode 域编码
     * @return 数据域实体
     */
    default DataDomain selectByDomainCode(String domainCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DataDomain>()
                .eq("domain_code", domainCode)
                .eq("deleted", 0));
    }

    /**
     * 根据业务板块ID查询数据域列表
     *
     * @param sectorId 业务板块ID
     * @return 数据域列表
     */
    default List<DataDomain> selectBySectorId(Long sectorId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DataDomain>()
                .eq("sector_id", sectorId)
                .eq("deleted", 0)
                .orderByAsc("id"));
    }

    /**
     * 检查域编码是否存在
     *
     * @param domainCode 域编码
     * @param excludeId 排除的ID（更新时使用）
     * @return 是否存在
     */
    default boolean existsByDomainCode(String domainCode, Long excludeId) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DataDomain> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        wrapper.eq("domain_code", domainCode)
               .eq("deleted", 0);
        if (excludeId != null) {
            wrapper.ne("id", excludeId);
        }
        return selectCount(wrapper) > 0;
    }

    /**
     * 统计某个业务板块下的数据域数量
     *
     * @param sectorId 业务板块ID
     * @return 数据域数量
     */
    default Long countBySectorId(Long sectorId) {
        return selectCount(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DataDomain>()
                .eq("sector_id", sectorId)
                .eq("deleted", 0));
    }
}
