package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.BusinessSector;
import org.apache.ibatis.annotations.Mapper;

/**
 * 业务板块Mapper接口
 *
 * 提供业务板块的数据访问操作
 * 继承MyBatis Plus的BaseMapper，自动获得CRUD方法
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface BusinessSectorMapper extends BaseMapper<BusinessSector> {

    /**
     * 根据板块编码查询
     *
     * @param sectorCode 板块编码
     * @return 业务板块实体
     */
    default BusinessSector selectBySectorCode(String sectorCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BusinessSector>()
                .eq("sector_code", sectorCode)
                .eq("deleted", 0));
    }

    /**
     * 检查板块编码是否存在
     *
     * @param sectorCode 板块编码
     * @param excludeId 排除的ID（更新时使用）
     * @return 是否存在
     */
    default boolean existsBySectorCode(String sectorCode, Long excludeId) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BusinessSector> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        wrapper.eq("sector_code", sectorCode)
               .eq("deleted", 0);
        if (excludeId != null) {
            wrapper.ne("id", excludeId);
        }
        return selectCount(wrapper) > 0;
    }
}
