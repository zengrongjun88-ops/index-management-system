# 大数据指标管理系统 - 架构设计文档

> **版本**: v1.0.0
> **更新时间**: 2026-01-17
> **状态**: Phase 1 已完成

---

## 一、系统概述

### 1.1 系统名称
大数据指标管理系统（Index Management System, IMS）

### 1.2 系统定位
企业级统一指标管理平台，实现指标全生命周期管理，支撑数据驱动的业务决策。

### 1.3 MVP范围
- ✅ 业务分类体系管理（业务板块/数据域/业务过程）
- ✅ 数据源管理（MySQL连接配置、密码加密）
- ✅ 元数据表管理（表结构同步、字段管理）
- ✅ 原子指标管理（CRUD、状态管理、SQL校验）
- ✅ 派生指标管理（基于原子指标、SQL自动生成）

---

## 二、技术架构

### 2.1 技术栈

| 层次 | 技术组件 | 版本 | 说明 |
|-----|---------|------|------|
| **编程语言** | Java | 17 | LTS长期支持版本 |
| **框架** | Spring Boot | 2.7.18 | 企业级微服务框架 |
| **持久层** | MyBatis Plus | 3.5.5 | ORM框架，简化CRUD |
| **数据库** | MySQL | 8.0+ | 元数据存储 |
| **缓存** | Redis | 6.0+ | 数据缓存、会话管理 |
| **API文档** | Knife4j | 4.0.0 | Swagger UI增强版 |
| **工具库** | Lombok | - | 简化代码 |
| | Hutool | 5.8.25 | Java工具集 |
| | Fastjson2 | 2.0.43 | JSON处理 |
| | Commons Codec | - | AES加密 |

### 2.2 系统分层架构

```
┌─────────────────────────────────────────┐
│         Controller Layer                │  <- RESTful API接口层
│  @RestController + @RequestMapping      │     统一Result包装
│  Swagger文档注解                         │     参数校验
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│          Service Layer                  │  <- 业务逻辑层
│  @Service + @Transactional              │     事务管理
│  业务规则校验、SQL生成                   │     业务流程编排
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│          Mapper Layer                   │  <- MyBatis Plus数据访问层
│  @Mapper + BaseMapper<T>                │     CRUD操作
│  自定义SQL查询                           │     分页查询
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│         MySQL Database                  │  <- 元数据存储
│  8张核心表                               │     数据持久化
└─────────────────────────────────────────┘
```

### 2.3 项目包结构

```
com.index.management/
├── config/                      # 配置类
│   ├── MybatisPlusConfig        # MyBatis Plus配置
│   ├── Knife4jConfig            # API文档配置
│   ├── RedisConfig              # Redis配置
│   └── WebMvcConfig             # Web配置（CORS、JSON序列化）
│
├── common/                      # 通用组件
│   ├── Result                   # 统一响应包装
│   ├── PageResult               # 分页结果
│   ├── BaseEntity               # 实体基类
│   └── enums/                   # 枚举类
│       ├── MetricStatus         # 指标状态
│       ├── DataSourceType       # 数据源类型
│       └── TimePeriod           # 时间周期
│
├── entity/                      # 实体类（8张表）
│   ├── BusinessSector           # 业务板块
│   ├── DataDomain               # 数据域
│   ├── BusinessProcess          # 业务过程
│   ├── DataSource               # 数据源
│   ├── MetadataTable            # 元数据表
│   ├── MetadataField            # 元数据字段
│   ├── AtomicMetric             # 原子指标
│   └── DerivedMetric            # 派生指标
│
├── mapper/                      # MyBatis Mapper接口
│   ├── BusinessSectorMapper
│   ├── DataDomainMapper
│   └── ...（共8个Mapper）
│
├── dto/                         # 数据传输对象
│   ├── request/                 # 请求DTO
│   ├── response/                # 响应VO
│   └── query/                   # 查询DTO
│
├── service/                     # 服务接口
│   └── impl/                    # 服务实现
│
├── controller/                  # 控制器
│   ├── HealthController         # 健康检查
│   ├── BusinessCategoryController
│   ├── AtomicMetricController
│   ├── DerivedMetricController
│   ├── DataSourceController
│   └── MetadataController
│
├── exception/                   # 异常处理
│   ├── BusinessException        # 业务异常
│   └── GlobalExceptionHandler   # 全局异常处理器
│
└── util/                        # 工具类
    ├── SqlBuilderUtil           # SQL构建工具
    ├── AesUtil                  # AES加密工具
    └── JsonUtil                 # JSON工具
```

---

## 三、数据模型设计

### 3.1 核心数据表（8张）

#### 3.1.1 业务分类体系（3张表）

**关系链**：
```
business_sector (业务板块)
    ↓ 1:N
data_domain (数据域)
    ↓ 1:N
business_process (业务过程)
```

#### 3.1.2 数据源管理（3张表）

**关系链**：
```
data_source (数据源)
    ↓ 1:N
metadata_table (元数据表)
    ↓ 1:N
metadata_field (元数据字段)
```

#### 3.1.3 指标管理（2张表）

**关系链**：
```
atomic_metric (原子指标)
    ↓ 1:N
derived_metric (派生指标)
```

**关联关系**：
- `atomic_metric.source_table_id` → `metadata_table.id`
- `atomic_metric.domain_id` → `data_domain.id`
- `derived_metric.atomic_metric_id` → `atomic_metric.id`
- `derived_metric.domain_id` → `data_domain.id`

### 3.2 指标体系模型

```
┌────────────── 指标分层模型 ──────────────┐
│                                          │
│  原子指标（Atomic Metric）                │
│  ├─ 定义：不可再拆分的基本度量             │
│  ├─ 示例：订单金额、用户数                │
│  └─ 特点：业务口径唯一、可复用             │
│                                          │
│  ↓ 组合                                  │
│                                          │
│  派生指标（Derived Metric）               │
│  ├─ 定义：原子指标 + 业务限定 + 时间周期   │
│  ├─ 示例：近7日APP端订单金额              │
│  └─ 特点：SQL自动生成                    │
│                                          │
│  ↓ 计算（后续Phase）                     │
│                                          │
│  衍生派生指标（Composite Metric）         │
│  ├─ 定义：多个指标通过运算得到             │
│  ├─ 示例：客单价 = 订单金额 / 订单数       │
│  └─ 特点：支持复杂业务逻辑                │
│                                          │
└──────────────────────────────────────────┘
```

---

## 四、核心功能设计

### 4.1 派生指标SQL自动生成

**核心算法**：
```
派生SQL = 原子指标SQL
         + 业务限定WHERE (JSON解析)
         + 时间周期WHERE (枚举映射)
         + 统计维度GROUP BY
```

**实现位置**：`util/SqlBuilderUtil.java`

**示例输入**：
```json
{
  "atomicMetricId": 1,
  "businessConditions": {"channel": "APP", "user_level": "VIP"},
  "timePeriod": "last_7d",
  "statisticalDimensions": "category_id"
}
```

**生成SQL**：
```sql
SELECT
  category_id,
  SUM(pay_amount) AS metric_value
FROM trade_db.dwd_trade_order_detail
WHERE channel = 'APP'
  AND user_level = 'VIP'
  AND dt >= DATE_SUB(CURRENT_DATE, INTERVAL 7 DAY)
GROUP BY category_id
```

### 4.2 数据源密码加密

**加密算法**：AES/ECB/PKCS5Padding

**实现位置**：`util/AesUtil.java`

**流程**：
1. 创建数据源时：明文密码 → AES加密 → 存储到数据库
2. 使用数据源时：读取密文 → AES解密 → JDBC连接

**密钥管理**：
- 默认密钥：硬编码（仅开发环境）
- 生产环境：通过环境变量或配置中心管理

### 4.3 元数据同步

**支持的数据源类型**：
- ✅ MySQL（已实现）
- ⏸ Hive（Mock模拟）
- ⏸ Doris（Mock模拟）

**同步流程**：
1. 读取数据源连接信息（解密密码）
2. 建立JDBC连接
3. 执行 `SHOW TABLES` 获取表列表
4. 对每张表执行 `DESC table_name` 获取字段信息
5. 批量保存到 `metadata_table` 和 `metadata_field`
6. 更新 `last_sync_time`

**实现位置**：`service/impl/MetadataServiceImpl.java`

---

## 五、配置管理

### 5.1 MyBatis Plus配置

**关键配置**：
- **分页插件**：支持分页查询，单页最大1000条
- **乐观锁插件**：支持并发更新控制
- **防全表更新删除插件**：防止误操作
- **逻辑删除**：deleted字段（0-未删除，1-已删除）

**配置文件**：`config/MybatisPlusConfig.java`

### 5.2 Redis配置

**用途**：
- 缓存热点数据（数据源信息、元数据表）
- 会话管理

**序列化方式**：
- Key: StringRedisSerializer
- Value: Jackson2JsonRedisSerializer

**配置文件**：`config/RedisConfig.java`

### 5.3 Knife4j配置

**访问路径**：`http://localhost:8080/api/doc.html`

**特性**：
- 中文界面
- 在线调试
- 文档管理

**配置文件**：`config/Knife4jConfig.java`

---

## 六、安全设计

### 6.1 密码加密
- **算法**：AES-128
- **密钥**：32字符密钥（生产环境使用环境变量）
- **存储**：密文存储在数据库

### 6.2 SQL注入防护
- **MyBatis Plus**：参数化查询（`#{}`）
- **SQL校验**：禁止DELETE、DROP、TRUNCATE等危险操作
- **SQL构建**：SqlBuilderUtil统一构建，防止拼接

### 6.3 XSS防护
- **参数校验**：@Valid注解
- **输入转义**：前端输入校验

---

## 七、性能优化

### 7.1 数据库优化
- **索引**：所有查询字段建立索引
- **分页查询**：MyBatis Plus分页插件
- **连接池**：HikariCP（Spring Boot默认）

### 7.2 缓存策略
- **Redis缓存**：热点数据缓存
- **过期时间**：根据数据特性设置
- **更新策略**：主动更新

### 7.3 代码优化
- **批量操作**：使用MyBatis Plus批量插入
- **异步处理**：元数据同步异步执行
- **连接复用**：数据源连接池管理

---

## 八、扩展性设计

### 8.1 数据源扩展
通过枚举 `DataSourceType` 支持新增数据源类型：
- 添加新枚举值
- 实现对应的JDBC驱动
- 无需修改核心代码

### 8.2 时间周期扩展
通过枚举 `TimePeriod` 支持新增时间周期：
- 添加新枚举值和SQL条件
- 无需修改SQL生成逻辑

### 8.3 指标类型扩展
- Phase 2: 衍生派生指标（复合运算）
- Phase 3: 指标审核流程
- Phase 4: 数据查询和导出

---

## 九、已完成功能（Phase 1）

### ✅ 环境搭建
- [x] Spring Boot 2.7.18 + MyBatis Plus 3.5.5
- [x] Knife4j API文档
- [x] Redis缓存
- [x] 统一异常处理
- [x] 统一响应包装

### ✅ 配置类
- [x] MybatisPlusConfig
- [x] Knife4jConfig
- [x] RedisConfig
- [x] WebMvcConfig

### ✅ 通用组件
- [x] BaseEntity（实体基类）
- [x] Result / PageResult
- [x] 枚举类（MetricStatus、DataSourceType、TimePeriod）
- [x] 工具类（SqlBuilderUtil、AesUtil、JsonUtil）

### ✅ 数据库设计
- [x] 8张核心表DDL（schema.sql）
- [x] 测试数据脚本（data.sql）

### ✅ 健康检查
- [x] HealthController（系统状态检查）

---

## 十、后续阶段规划

### Phase 2: 业务分类体系（预计3天）
- [ ] BusinessSector、DataDomain、BusinessProcess实体
- [ ] CRUD Service和Controller
- [ ] 三级分类查询

### Phase 3: 数据源与元数据管理（预计4天）
- [ ] DataSource、MetadataTable、MetadataField实体
- [ ] 密码加密实现
- [ ] 元数据同步功能
- [ ] 连接测试功能

### Phase 4: 原子指标管理（预计3天）
- [ ] AtomicMetric实体
- [ ] 状态管理
- [ ] SQL校验

### Phase 5: 派生指标管理（预计4天）
- [ ] DerivedMetric实体
- [ ] SQL自动生成引擎
- [ ] 时间周期计算

### Phase 6: 联调测试与优化（预计2天）
- [ ] 端到端测试
- [ ] 性能优化
- [ ] 文档完善
- [ ] 提交代码

---

**文档更新时间**：2026-01-17
**当前进度**：Phase 1 已完成 ✅
