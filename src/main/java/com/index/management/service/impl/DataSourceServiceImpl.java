package com.index.management.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.index.management.common.enums.DataSourceType;
import com.index.management.dto.request.DataSourceCreateDTO;
import com.index.management.dto.request.DataSourceQueryDTO;
import com.index.management.dto.request.DataSourceUpdateDTO;
import com.index.management.entity.DataSource;
import com.index.management.exception.BusinessException;
import com.index.management.mapper.DataSourceMapper;
import com.index.management.mapper.MetadataTableMapper;
import com.index.management.service.DataSourceService;
import com.index.management.util.AesUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

/**
 * 数据源服务实现类
 *
 * 核心功能：
 * 1. 数据源CRUD管理
 * 2. 密码AES加密存储
 * 3. JDBC连接测试
 *
 * @author System
 * @since 1.0.0
 */
@Slf4j
@Service
public class DataSourceServiceImpl implements DataSourceService {

    @Resource
    private DataSourceMapper dataSourceMapper;

    @Resource
    private MetadataTableMapper metadataTableMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(DataSourceCreateDTO createDTO) {
        log.info("创建数据源, sourceCode: {}, sourceName: {}, sourceType: {}",
                createDTO.getSourceCode(), createDTO.getSourceName(), createDTO.getSourceType());

        // 校验数据源编码是否已存在
        if (dataSourceMapper.existsBySourceCode(createDTO.getSourceCode(), null)) {
            throw new BusinessException(400, "数据源编码已存在: " + createDTO.getSourceCode());
        }

        // 校验数据源类型是否支持
        if (!isValidSourceType(createDTO.getSourceType())) {
            throw new BusinessException(400, "不支持的数据源类型: " + createDTO.getSourceType());
        }

        // 创建数据源实体
        DataSource dataSource = new DataSource();
        BeanUtils.copyProperties(createDTO, dataSource);

        // 密码AES加密
        try {
            String encryptedPassword = AesUtil.encrypt(createDTO.getPassword());
            dataSource.setPassword(encryptedPassword);
            log.info("密码加密成功");
        } catch (Exception e) {
            log.error("密码加密失败", e);
            throw new BusinessException(500, "密码加密失败: " + e.getMessage());
        }

        dataSourceMapper.insert(dataSource);
        log.info("数据源创建成功, id: {}", dataSource.getId());

        return dataSource.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DataSourceUpdateDTO updateDTO) {
        log.info("更新数据源, id: {}", updateDTO.getId());

        // 检查数据源是否存在
        DataSource existingDataSource = dataSourceMapper.selectById(updateDTO.getId());
        if (existingDataSource == null) {
            throw new BusinessException(404, "数据源不存在, id: " + updateDTO.getId());
        }

        // 如果修改了编码，需要校验新编码是否重复
        if (StringUtils.hasText(updateDTO.getSourceCode())
                && !updateDTO.getSourceCode().equals(existingDataSource.getSourceCode())) {
            if (dataSourceMapper.existsBySourceCode(updateDTO.getSourceCode(), updateDTO.getId())) {
                throw new BusinessException(400, "数据源编码已存在: " + updateDTO.getSourceCode());
            }
        }

        // 如果修改了数据源类型，需要校验
        if (StringUtils.hasText(updateDTO.getSourceType())
                && !isValidSourceType(updateDTO.getSourceType())) {
            throw new BusinessException(400, "不支持的数据源类型: " + updateDTO.getSourceType());
        }

        // 更新数据源
        DataSource dataSource = new DataSource();
        BeanUtils.copyProperties(updateDTO, dataSource);

        // 如果传了新密码，需要加密
        if (StringUtils.hasText(updateDTO.getPassword())) {
            try {
                String encryptedPassword = AesUtil.encrypt(updateDTO.getPassword());
                dataSource.setPassword(encryptedPassword);
                log.info("密码重新加密成功");
            } catch (Exception e) {
                log.error("密码加密失败", e);
                throw new BusinessException(500, "密码加密失败: " + e.getMessage());
            }
        } else {
            // 如果没有传密码，保持原密码不变（设置为null，updateById会忽略null字段）
            dataSource.setPassword(null);
        }

        dataSourceMapper.updateById(dataSource);
        log.info("数据源更新成功, id: {}", updateDTO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除数据源, id: {}", id);

        // 检查数据源是否存在
        DataSource dataSource = dataSourceMapper.selectById(id);
        if (dataSource == null) {
            throw new BusinessException(404, "数据源不存在, id: " + id);
        }

        // 检查是否存在关联的元数据表
        Long tableCount = metadataTableMapper.countBySourceId(id);
        if (tableCount > 0) {
            throw new BusinessException(400,
                    "数据源下存在" + tableCount + "个元数据表，无法删除。请先删除关联的元数据表。");
        }

        // 逻辑删除
        dataSourceMapper.deleteById(id);
        log.info("数据源删除成功, id: {}", id);
    }

    @Override
    public DataSource getById(Long id) {
        DataSource dataSource = dataSourceMapper.selectById(id);
        if (dataSource == null) {
            throw new BusinessException(404, "数据源不存在, id: " + id);
        }

        // 密码脱敏
        dataSource.setPassword("******");

        return dataSource;
    }

    @Override
    public DataSource getBySourceCode(String sourceCode) {
        DataSource dataSource = dataSourceMapper.selectBySourceCode(sourceCode);
        if (dataSource == null) {
            throw new BusinessException(404, "数据源不存在, sourceCode: " + sourceCode);
        }

        // 密码脱敏
        dataSource.setPassword("******");

        return dataSource;
    }

    @Override
    public List<DataSource> listAll() {
        QueryWrapper<DataSource> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0)
               .orderByDesc("id");
        List<DataSource> list = dataSourceMapper.selectList(wrapper);

        // 密码脱敏
        list.forEach(ds -> ds.setPassword("******"));

        return list;
    }

    @Override
    public Page<DataSource> page(DataSourceQueryDTO queryDTO) {
        Page<DataSource> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        QueryWrapper<DataSource> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);

        // 数据源编码模糊查询
        if (StringUtils.hasText(queryDTO.getSourceCode())) {
            wrapper.like("source_code", queryDTO.getSourceCode());
        }

        // 数据源名称模糊查询
        if (StringUtils.hasText(queryDTO.getSourceName())) {
            wrapper.like("source_name", queryDTO.getSourceName());
        }

        // 数据源类型精确查询
        if (StringUtils.hasText(queryDTO.getSourceType())) {
            wrapper.eq("source_type", queryDTO.getSourceType());
        }

        // 环境精确查询
        if (StringUtils.hasText(queryDTO.getEnvironment())) {
            wrapper.eq("environment", queryDTO.getEnvironment());
        }

        // 状态精确查询
        if (queryDTO.getStatus() != null) {
            wrapper.eq("status", queryDTO.getStatus());
        }

        wrapper.orderByDesc("id");

        Page<DataSource> result = dataSourceMapper.selectPage(page, wrapper);

        // 密码脱敏
        result.getRecords().forEach(ds -> ds.setPassword("******"));

        return result;
    }

    @Override
    public String testConnection(Long id) {
        log.info("测试数据源连接, id: {}", id);

        // 查询数据源
        DataSource dataSource = dataSourceMapper.selectById(id);
        if (dataSource == null) {
            throw new BusinessException(404, "数据源不存在, id: " + id);
        }

        // 解密密码
        String plainPassword;
        try {
            plainPassword = AesUtil.decrypt(dataSource.getPassword());
            log.info("密码解密成功");
        } catch (Exception e) {
            log.error("密码解密失败", e);
            throw new BusinessException(500, "密码解密失败: " + e.getMessage());
        }

        // 根据数据源类型加载JDBC驱动
        try {
            loadJdbcDriver(dataSource.getSourceType());
        } catch (ClassNotFoundException e) {
            log.error("JDBC驱动加载失败: {}", dataSource.getSourceType(), e);
            throw new BusinessException(500, "JDBC驱动未找到: " + dataSource.getSourceType());
        }

        // 测试连接
        Connection conn = null;
        try {
            log.info("尝试连接数据源: {}", dataSource.getConnectionUrl());
            conn = DriverManager.getConnection(
                    dataSource.getConnectionUrl(),
                    dataSource.getUsername(),
                    plainPassword
            );

            if (conn != null && !conn.isClosed()) {
                log.info("数据源连接成功");
                return "连接成功！数据源类型: " + dataSource.getSourceType()
                        + ", 数据库: " + conn.getCatalog();
            } else {
                throw new BusinessException(500, "连接失败：连接对象为空或已关闭");
            }

        } catch (SQLException e) {
            log.error("数据源连接失败", e);
            throw new BusinessException(500, "连接失败: " + e.getMessage());
        } finally {
            // 关闭连接
            if (conn != null) {
                try {
                    conn.close();
                    log.info("数据源连接已关闭");
                } catch (SQLException e) {
                    log.error("关闭连接失败", e);
                }
            }
        }
    }

    /**
     * 校验数据源类型是否有效
     *
     * @param sourceType 数据源类型
     * @return 是否有效
     */
    private boolean isValidSourceType(String sourceType) {
        try {
            DataSourceType.valueOf(sourceType.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * 根据数据源类型加载JDBC驱动
     *
     * @param sourceType 数据源类型
     * @throws ClassNotFoundException 驱动未找到
     */
    private void loadJdbcDriver(String sourceType) throws ClassNotFoundException {
        DataSourceType type = DataSourceType.valueOf(sourceType.toUpperCase());
        Class.forName(type.getDriverClass());
        log.info("JDBC驱动加载成功: {}", type.getDriverClass());
    }
}
