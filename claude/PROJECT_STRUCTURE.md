# 大数据指标管理系统 - 项目结构文档

> **版本**: v1.0.0
> **更新时间**: 2026-01-17

---

## 一、项目目录树

```
index-management-system/
├── .git/                                # Git版本控制
├── .idea/                               # IDEA配置（gitignore）
├── claude/                              # 项目文档
│   ├── REQUIREMENT.md                   # 需求文档（不可修改）
│   ├── CLAUDE.md                        # 约束文档（不可修改）
│   ├── Architecture.MD                  # 架构设计文档
│   ├── PROJECT_STRUCTURE.md             # 本文档
│   ├── IMPLEMENTATION_GUIDE.md          # 实施指南
│   └── BROWSER_VERIFICATION_GUIDE.md    # 验证指南
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── index/
│   │   │           └── management/
│   │   │               ├── IndexManagementApplication.java  # 主程序
│   │   │               │
│   │   │               ├── config/                          # 配置类（4个）
│   │   │               │   ├── MybatisPlusConfig.java
│   │   │               │   ├── Knife4jConfig.java
│   │   │               │   ├── RedisConfig.java
│   │   │               │   └── WebMvcConfig.java
│   │   │               │
│   │   │               ├── common/                          # 通用组件
│   │   │               │   ├── Result.java                  # 统一响应包装
│   │   │               │   ├── PageResult.java              # 分页结果
│   │   │               │   ├── BaseEntity.java              # 实体基类
│   │   │               │   └── enums/                       # 枚举类（3个）
│   │   │               │       ├── MetricStatus.java
│   │   │               │       ├── DataSourceType.java
│   │   │               │       └── TimePeriod.java
│   │   │               │
│   │   │               ├── entity/                          # 实体类（8个，待实现）
│   │   │               │   ├── BusinessSector.java
│   │   │               │   ├── DataDomain.java
│   │   │               │   ├── BusinessProcess.java
│   │   │               │   ├── DataSource.java
│   │   │               │   ├── MetadataTable.java
│   │   │               │   ├── MetadataField.java
│   │   │               │   ├── AtomicMetric.java
│   │   │               │   └── DerivedMetric.java
│   │   │               │
│   │   │               ├── mapper/                          # MyBatis Mapper（8个，待实现）
│   │   │               │   ├── BusinessSectorMapper.java
│   │   │               │   └── ...
│   │   │               │
│   │   │               ├── dto/                             # 数据传输对象（待实现）
│   │   │               │   ├── request/                     # 请求DTO
│   │   │               │   ├── response/                    # 响应VO
│   │   │               │   └── query/                       # 查询DTO
│   │   │               │
│   │   │               ├── service/                         # 服务接口（待实现）
│   │   │               │   └── impl/                        # 服务实现
│   │   │               │
│   │   │               ├── controller/                      # 控制器
│   │   │               │   └── HealthController.java        # 健康检查（已实现）
│   │   │               │
│   │   │               ├── exception/                       # 异常处理
│   │   │               │   ├── BusinessException.java
│   │   │               │   └── GlobalExceptionHandler.java
│   │   │               │
│   │   │               └── util/                            # 工具类（3个）
│   │   │                   ├── SqlBuilderUtil.java          # SQL构建工具
│   │   │                   ├── AesUtil.java                 # AES加密工具
│   │   │                   └── JsonUtil.java                # JSON工具
│   │   │
│   │   └── resources/
│   │       ├── application.yml                              # 主配置文件
│   │       ├── db/
│   │       │   ├── schema.sql                               # 建表脚本（8张表）
│   │       │   └── data.sql                                 # 测试数据
│   │       └── mapper/                                      # MyBatis XML（待实现）
│   │
│   └── test/                                                # 测试代码（待实现）
│
├── pom.xml                                                  # Maven配置
├── README.md                                                # 项目说明
└── .gitignore                                               # Git忽略配置
```

---

## 二、核心文件说明

### 2.1 配置文件

| 文件 | 作用 | 关键配置 |
|-----|------|---------|
| `pom.xml` | Maven依赖管理 | Spring Boot 2.7.18, MyBatis Plus 3.5.5, Knife4j 4.0.0 |
| `application.yml` | 应用配置 | 数据源、MyBatis Plus、Redis、Knife4j |
| `schema.sql` | 数据库建表 | 8张核心表DDL |
| `data.sql` | 测试数据 | 每张表的示例数据 |

### 2.2 配置类

| 类 | 作用 | 关键方法 |
|---|------|---------|
| `MybatisPlusConfig` | MyBatis Plus配置 | 分页插件、乐观锁、防全表更新 |
| `Knife4jConfig` | API文档配置 | Swagger配置、文档信息 |
| `RedisConfig` | Redis配置 | RedisTemplate、序列化器 |
| `WebMvcConfig` | Web配置 | CORS跨域、JSON序列化、静态资源 |

### 2.3 通用组件

| 类 | 作用 | 关键字段/方法 |
|---|------|-------------|
| `BaseEntity` | 实体基类 | id, createTime, updateTime, createBy, updateBy, deleted |
| `Result<T>` | 统一响应包装 | code, message, data, timestamp |
| `PageResult<T>` | 分页结果 | records, total, pageNum, pageSize, totalPages |
| `BusinessException` | 业务异常 | code, message |
| `GlobalExceptionHandler` | 全局异常处理 | 处理BusinessException、参数校验异常等 |

### 2.4 枚举类

| 枚举 | 作用 | 枚举值 |
|-----|------|-------|
| `MetricStatus` | 指标状态 | draft, pending, published, offline |
| `DataSourceType` | 数据源类型 | MySQL, Hive, Doris, ClickHouse等 |
| `TimePeriod` | 时间周期 | last_1d, last_7d, last_30d, natural_week, natural_month |

### 2.5 工具类

| 类 | 作用 | 核心方法 |
|---|------|---------|
| `SqlBuilderUtil` | SQL构建 | buildDerivedMetricSql(), buildTimeCondition(), validateSql() |
| `AesUtil` | AES加密/解密 | encrypt(), decrypt() |
| `JsonUtil` | JSON处理 | toJsonString(), parseObject(), parseMap() |

---

## 三、数据库表结构

### 3.1 业务分类体系（3张表）

| 表名 | 说明 | 主要字段 |
|-----|------|---------|
| `business_sector` | 业务板块表 | id, sector_code, sector_name, status |
| `data_domain` | 数据域表 | id, domain_code, domain_name, sector_id |
| `business_process` | 业务过程表 | id, process_code, process_name, domain_id |

### 3.2 数据源管理（3张表）

| 表名 | 说明 | 主要字段 |
|-----|------|---------|
| `data_source` | 数据源表 | id, source_code, source_type, connection_url, password(加密) |
| `metadata_table` | 元数据表 | id, table_code, source_id, database_name, last_sync_time |
| `metadata_field` | 元数据字段表 | id, table_id, field_name, field_type |

### 3.3 指标管理（2张表）

| 表名 | 说明 | 主要字段 |
|-----|------|---------|
| `atomic_metric` | 原子指标表 | id, metric_code, metric_name, business_caliber, technical_caliber, status |
| `derived_metric` | 派生指标表 | id, metric_code, atomic_metric_id, business_conditions, time_period, calculated_sql |

---

## 四、API接口结构

### 4.1 已实现接口

| 端点 | 方法 | 说明 | Controller |
|-----|------|------|-----------|
| `/api/health/check` | GET | 健康检查 | HealthController |
| `/api/health/info` | GET | 系统信息 | HealthController |

### 4.2 待实现接口（Phase 2-5）

| 模块 | 端点前缀 | 接口数量 | 状态 |
|-----|---------|---------|------|
| 业务分类管理 | `/api/business` | 7个 | 待实现 |
| 原子指标管理 | `/api/atomic-metrics` | 7个 | 待实现 |
| 派生指标管理 | `/api/derived-metrics` | 6个 | 待实现 |
| 数据源管理 | `/api/datasources` | 6个 | 待实现 |
| 元数据管理 | `/api/metadata` | 4个 | 待实现 |

---

## 五、关键设计模式

### 5.1 三层架构模式
- **Controller**: 处理HTTP请求，参数校验
- **Service**: 业务逻辑处理，事务管理
- **Mapper**: 数据访问，CRUD操作

### 5.2 DTO模式
- **CreateDTO**: 创建请求（必填字段）
- **UpdateDTO**: 更新请求（可选字段）
- **QueryDTO**: 查询请求（条件+分页）
- **VO**: 响应对象（视图层对象）

### 5.3 统一响应模式
所有API返回统一的`Result<T>`包装：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {},
  "timestamp": 1705463400000
}
```

---

## 六、开发规范

### 6.1 命名规范（遵循CLAUDE.md）
- 类名：PascalCase（如 `MetadataTableService`）
- 方法名：camelCase（如 `getMetadataById`）
- 常量：UPPER_CASE（如 `MAX_RETRY_COUNT`）
- 包名：小写（如 `com.index.management.service`）

### 6.2 注释规范
- 类注释：必须包含功能说明、作者、版本
- 方法注释：公共方法必须添加JavaDoc
- 关键业务逻辑：添加行内注释

### 6.3 代码规范
- 缩进：4个空格
- 行宽：120字符
- 导入：按字母排序，禁止通配符

---

## 七、依赖说明

### 7.1 核心依赖

```xml
<!-- Spring Boot -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>2.7.18</version>
</dependency>

<!-- MyBatis Plus -->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.5.5</version>
</dependency>

<!-- Knife4j -->
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-openapi2-spring-boot-starter</artifactId>
    <version>4.0.0</version>
</dependency>
```

### 7.2 工具库

- **Lombok**: 简化代码（@Data、@Getter等）
- **Hutool**: Java工具集（字符串、日期等）
- **Fastjson2**: JSON序列化
- **Commons Codec**: AES加密

---

## 八、启动说明

### 8.1 前置条件
- Java 17
- MySQL 8.0+
- Redis 6.0+（可选）
- Maven 3.6+（或使用IDE内置）

### 8.2 启动步骤

1. **初始化数据库**
```bash
mysql -u root -p < src/main/resources/db/schema.sql
mysql -u root -p < src/main/resources/db/data.sql
```

2. **修改配置**
修改 `src/main/resources/application.yml` 中的数据库连接信息

3. **启动应用**
```bash
mvn spring-boot:run
# 或在IDE中运行 IndexManagementApplication
```

4. **访问API文档**
http://localhost:8080/api/doc.html

---

## 九、目录说明

| 目录 | 用途 | 是否提交Git |
|-----|------|-----------|
| `/claude` | 项目文档 | ✅ 是 |
| `/src/main/java` | Java源代码 | ✅ 是 |
| `/src/main/resources` | 配置文件、SQL脚本 | ✅ 是 |
| `/target` | 编译输出 | ❌ 否（.gitignore）|
| `/.idea` | IDEA配置 | ❌ 否（.gitignore）|
| `/logs` | 日志文件 | ❌ 否（.gitignore）|

---

**文档更新时间**：2026-01-17
**当前进度**：Phase 1 已完成 ✅
