package com.index.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.index.management.entity.DataSource;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源Mapper接口
 *
 * @author System
 * @since 1.0.0
 */
@Mapper
public interface DataSourceMapper extends BaseMapper<DataSource> {

    /**
     * 根据数据源编码查询
     *
     * @param sourceCode 数据源编码
     * @return 数据源实体
     */
    default DataSource selectBySourceCode(String sourceCode) {
        return selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DataSource>()
                .eq("source_code", sourceCode)
                .eq("deleted", 0));
    }

    /**
     * 检查数据源编码是否存在
     *
     * @param sourceCode 数据源编码
     * @param excludeId 排除的ID（更新时使用）
     * @return 是否存在
     */
    default boolean existsBySourceCode(String sourceCode, Long excludeId) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DataSource> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        wrapper.eq("source_code", sourceCode)
               .eq("deleted", 0);
        if (excludeId != null) {
            wrapper.ne("id", excludeId);
        }
        return selectCount(wrapper) > 0;
    }
}
