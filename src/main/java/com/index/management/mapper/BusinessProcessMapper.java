package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.BusinessProcess;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 业务过程Mapper接口
 *
 * 提供业务过程的数据访问操作
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface BusinessProcessMapper extends BaseMapper<BusinessProcess> {

    /**
     * 根据过程编码查询
     *
     * @param processCode 过程编码
     * @return 业务过程实体
     */
    default BusinessProcess selectByProcessCode(String processCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BusinessProcess>()
                .eq("process_code", processCode)
                .eq("deleted", 0));
    }

    /**
     * 根据数据域ID查询业务过程列表
     *
     * @param domainId 数据域ID
     * @return 业务过程列表
     */
    default List<BusinessProcess> selectByDomainId(Long domainId) {
        return selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BusinessProcess>()
                .eq("domain_id", domainId)
                .eq("deleted", 0)
                .orderByAsc("id"));
    }

    /**
     * 检查过程编码是否存在
     *
     * @param processCode 过程编码
     * @param excludeId 排除的ID（更新时使用）
     * @return 是否存在
     */
    default boolean existsByProcessCode(String processCode, Long excludeId) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BusinessProcess> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        wrapper.eq("process_code", processCode)
               .eq("deleted", 0);
        if (excludeId != null) {
            wrapper.ne("id", excludeId);
        }
        return selectCount(wrapper) > 0;
    }

    /**
     * 统计某个数据域下的业务过程数量
     *
     * @param domainId 数据域ID
     * @return 业务过程数量
     */
    default Long countByDomainId(Long domainId) {
        return selectCount(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BusinessProcess>()
                .eq("domain_id", domainId)
                .eq("deleted", 0));
    }
}
