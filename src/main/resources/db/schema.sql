-- 大数据指标管理系统 - 数据库初始化脚本
-- 版本: 1.0.0
-- 创建时间: 2026-01-17

-- 创建数据库
CREATE DATABASE IF NOT EXISTS index_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE index_management;

-- ============================================
-- 1. 业务分类体系（3张表）
-- ============================================

-- 1.1 业务板块表
DROP TABLE IF EXISTS business_sector;
CREATE TABLE business_sector (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    sector_code VARCHAR(50) NOT NULL UNIQUE COMMENT '板块编码',
    sector_name VARCHAR(100) NOT NULL COMMENT '板块名称',
    description TEXT COMMENT '板块描述',
    responsible_dept VARCHAR(100) COMMENT '负责部门',
    responsible_person VARCHAR(50) COMMENT '负责人',
    sort_order INT DEFAULT 0 COMMENT '排序号',
    status TINYINT DEFAULT 1 COMMENT '状态：1-启用，0-停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识：0-未删除，1-已删除',
    INDEX idx_sector_code (sector_code),
    INDEX idx_status (status),
    INDEX idx_deleted (deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务板块表';

-- 1.2 数据域表
DROP TABLE IF EXISTS data_domain;
CREATE TABLE data_domain (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    domain_code VARCHAR(50) NOT NULL UNIQUE COMMENT '域编码',
    domain_name VARCHAR(100) NOT NULL COMMENT '域名称',
    sector_id BIGINT NOT NULL COMMENT '所属业务板块ID',
    description TEXT COMMENT '域描述',
    core_entities VARCHAR(500) COMMENT '核心实体（JSON数组）',
    data_sources VARCHAR(500) COMMENT '数据源（JSON数组）',
    responsible_person VARCHAR(50) COMMENT '负责人',
    status TINYINT DEFAULT 1 COMMENT '状态：1-启用，0-停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    INDEX idx_domain_code (domain_code),
    INDEX idx_sector_id (sector_id),
    INDEX idx_status (status),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (sector_id) REFERENCES business_sector(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据域表';

-- 1.3 业务过程表
DROP TABLE IF EXISTS business_process;
CREATE TABLE business_process (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    process_code VARCHAR(50) NOT NULL UNIQUE COMMENT '过程编码',
    process_name VARCHAR(100) NOT NULL COMMENT '过程名称',
    domain_id BIGINT NOT NULL COMMENT '所属数据域ID',
    description TEXT COMMENT '过程描述',
    business_rules TEXT COMMENT '业务规则',
    trigger_condition VARCHAR(500) COMMENT '触发条件',
    fact_tables VARCHAR(500) COMMENT '事实表（JSON数组）',
    dimension_tables VARCHAR(500) COMMENT '维度表（JSON数组）',
    core_metrics VARCHAR(500) COMMENT '核心指标（JSON数组）',
    responsible_person VARCHAR(50) COMMENT '负责人',
    status TINYINT DEFAULT 1 COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    INDEX idx_process_code (process_code),
    INDEX idx_domain_id (domain_id),
    INDEX idx_status (status),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (domain_id) REFERENCES data_domain(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务过程表';

-- ============================================
-- 2. 数据源管理（3张表）
-- ============================================

-- 2.1 数据源表
DROP TABLE IF EXISTS data_source;
CREATE TABLE data_source (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    source_code VARCHAR(50) NOT NULL UNIQUE COMMENT '数据源编码',
    source_name VARCHAR(100) NOT NULL COMMENT '数据源名称',
    source_type VARCHAR(20) NOT NULL COMMENT '数据源类型：MySQL, Hive, Doris等',
    connection_url VARCHAR(500) NOT NULL COMMENT '连接地址',
    username VARCHAR(100) NOT NULL COMMENT '用户名',
    password VARCHAR(200) NOT NULL COMMENT '密码（AES加密）',
    database_name VARCHAR(100) COMMENT '数据库名',
    connection_params TEXT COMMENT '连接参数（JSON）',
    environment VARCHAR(20) NOT NULL COMMENT '环境：dev, test, prod',
    status TINYINT DEFAULT 1 COMMENT '状态：1-启用，0-停用',
    responsible_person VARCHAR(50) COMMENT '负责人',
    remark TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    INDEX idx_source_code (source_code),
    INDEX idx_source_type (source_type),
    INDEX idx_environment (environment),
    INDEX idx_status (status),
    INDEX idx_deleted (deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据源表';

-- 2.2 元数据表
DROP TABLE IF EXISTS metadata_table;
CREATE TABLE metadata_table (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    table_code VARCHAR(100) NOT NULL COMMENT '表编码',
    table_name VARCHAR(100) NOT NULL COMMENT '表名称（中文）',
    source_id BIGINT NOT NULL COMMENT '所属数据源ID',
    database_name VARCHAR(100) NOT NULL COMMENT '数据库名',
    table_type VARCHAR(20) COMMENT '表类型：fact-事实表，dimension-维度表，summary-汇总表',
    storage_format VARCHAR(20) COMMENT '存储格式：Parquet, ORC, Text',
    partition_fields VARCHAR(200) COMMENT '分区字段（逗号分隔）',
    primary_keys VARCHAR(200) COMMENT '主键字段（逗号分隔）',
    update_frequency VARCHAR(20) COMMENT '更新频率：realtime, hour, day',
    row_count BIGINT COMMENT '数据量（行数）',
    storage_size VARCHAR(50) COMMENT '存储大小',
    description TEXT COMMENT '表描述',
    responsible_person VARCHAR(50) COMMENT '负责人',
    last_sync_time DATETIME COMMENT '最后同步时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    UNIQUE KEY uk_source_db_table (source_id, database_name, table_code, deleted),
    INDEX idx_table_code (table_code),
    INDEX idx_table_type (table_type),
    INDEX idx_source_id (source_id),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (source_id) REFERENCES data_source(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='元数据表';

-- 2.3 元数据字段表
DROP TABLE IF EXISTS metadata_field;
CREATE TABLE metadata_field (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    table_id BIGINT NOT NULL COMMENT '所属表ID',
    field_name VARCHAR(100) NOT NULL COMMENT '字段名',
    field_name_cn VARCHAR(100) COMMENT '中文名称',
    field_type VARCHAR(50) NOT NULL COMMENT '数据类型',
    field_length INT COMMENT '字段长度',
    is_primary_key TINYINT DEFAULT 0 COMMENT '是否主键：1-是，0-否',
    is_partition TINYINT DEFAULT 0 COMMENT '是否分区字段：1-是，0-否',
    is_nullable TINYINT DEFAULT 1 COMMENT '是否可空：1-是，0-否',
    default_value VARCHAR(200) COMMENT '默认值',
    field_comment TEXT COMMENT '字段说明',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    INDEX idx_table_id (table_id),
    INDEX idx_field_name (field_name),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (table_id) REFERENCES metadata_table(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='元数据字段表';

-- ============================================
-- 3. 指标管理（2张表）
-- ============================================

-- 3.1 原子指标表
DROP TABLE IF EXISTS atomic_metric;
CREATE TABLE atomic_metric (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    metric_code VARCHAR(50) NOT NULL UNIQUE COMMENT '指标编码',
    metric_name VARCHAR(100) NOT NULL COMMENT '指标名称',
    metric_name_en VARCHAR(100) COMMENT '英文名称',
    business_caliber TEXT NOT NULL COMMENT '业务口径',
    technical_caliber TEXT NOT NULL COMMENT '技术口径（计算逻辑）',
    data_type VARCHAR(20) NOT NULL COMMENT '数据类型：numeric, string, date',
    unit VARCHAR(20) COMMENT '单位',
    source_table_id BIGINT NOT NULL COMMENT '数据来源表ID',
    source_field VARCHAR(100) NOT NULL COMMENT '来源字段名',
    statistical_granularity VARCHAR(20) COMMENT '统计粒度：detail-明细，summary-汇总',
    domain_id BIGINT COMMENT '所属数据域ID',
    responsible_person VARCHAR(50) NOT NULL COMMENT '负责人',
    status VARCHAR(20) DEFAULT 'draft' COMMENT '状态：draft-草稿，pending-待审核，published-已发布，offline-已下线',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    INDEX idx_metric_code (metric_code),
    INDEX idx_domain_id (domain_id),
    INDEX idx_status (status),
    INDEX idx_source_table_id (source_table_id),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (source_table_id) REFERENCES metadata_table(id) ON DELETE RESTRICT,
    FOREIGN KEY (domain_id) REFERENCES data_domain(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='原子指标表';

-- 3.2 派生指标表
DROP TABLE IF EXISTS derived_metric;
CREATE TABLE derived_metric (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    metric_code VARCHAR(50) NOT NULL UNIQUE COMMENT '派生指标编码',
    metric_name VARCHAR(100) NOT NULL COMMENT '派生指标名称',
    atomic_metric_id BIGINT NOT NULL COMMENT '关联原子指标ID',
    business_conditions TEXT COMMENT '业务限定（WHERE条件，JSON格式）',
    time_period VARCHAR(20) NOT NULL COMMENT '时间周期：last_1d, last_7d, last_30d, natural_week, natural_month',
    statistical_dimensions VARCHAR(500) COMMENT '统计维度（GROUP BY字段，逗号分隔）',
    calculated_sql TEXT NOT NULL COMMENT '计算SQL（自动生成）',
    update_frequency VARCHAR(20) COMMENT '更新频率：realtime, hour, day, week, month',
    effective_time DATETIME COMMENT '生效时间',
    domain_id BIGINT COMMENT '所属数据域ID',
    responsible_person VARCHAR(50) COMMENT '负责人',
    status VARCHAR(20) DEFAULT 'draft' COMMENT '状态：draft, pending, published, offline',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '修改人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识',
    INDEX idx_metric_code (metric_code),
    INDEX idx_atomic_metric_id (atomic_metric_id),
    INDEX idx_domain_id (domain_id),
    INDEX idx_status (status),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (atomic_metric_id) REFERENCES atomic_metric(id) ON DELETE RESTRICT,
    FOREIGN KEY (domain_id) REFERENCES data_domain(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='派生指标表';

-- ============================================
-- 数据库初始化完成
-- 总计创建：8张核心表
-- ============================================
