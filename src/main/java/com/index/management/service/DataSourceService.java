package com.index.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.dto.request.DataSourceCreateDTO;
import com.index.management.dto.request.DataSourceQueryDTO;
import com.index.management.dto.request.DataSourceUpdateDTO;
import com.index.management.entity.DataSource;

import java.util.List;

/**
 * 数据源服务接口
 *
 * @author System
 * @since 1.0.0
 */
public interface DataSourceService {

    /**
     * 创建数据源（密码会自动加密）
     *
     * @param createDTO 创建DTO
     * @return 数据源ID
     */
    Long create(DataSourceCreateDTO createDTO);

    /**
     * 更新数据源
     *
     * @param updateDTO 更新DTO
     */
    void update(DataSourceUpdateDTO updateDTO);

    /**
     * 删除数据源
     *
     * @param id 数据源ID
     */
    void delete(Long id);

    /**
     * 根据ID查询数据源（密码字段会被脱敏）
     *
     * @param id 数据源ID
     * @return 数据源实体
     */
    DataSource getById(Long id);

    /**
     * 根据编码查询数据源
     *
     * @param sourceCode 数据源编码
     * @return 数据源实体
     */
    DataSource getBySourceCode(String sourceCode);

    /**
     * 查询所有数据源列表
     *
     * @return 数据源列表
     */
    List<DataSource> listAll();

    /**
     * 分页查询数据源
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<DataSource> page(DataSourceQueryDTO queryDTO);

    /**
     * 测试数据源连接
     *
     * @param id 数据源ID
     * @return 连接测试结果消息
     */
    String testConnection(Long id);
}
