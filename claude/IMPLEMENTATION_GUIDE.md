# 大数据指标管理系统 - 实施指南

> **版本**: v1.0.0
> **更新时间**: 2026-01-17
> **当前进度**: Phase 1-5 已完成 ✅✅✅✅✅

---

## 一、Phase 1 实施总结

### ✅ 已完成任务

1. **技术栈重构**
   - ✅ Spring Boot 从 3.2.1 降级到 2.7.18
   - ✅ JPA 替换为 MyBatis Plus 3.5.5
   - ✅ SpringDoc 替换为 Knife4j 4.0.0
   - ✅ 新增 Redis 6.0 支持

2. **代码清理**
   - ✅ 删除 13 个 JPA 相关代码文件
   - ✅ 清理空目录
   - ✅ 保留通用组件（Result、PageResult、异常处理）

3. **基础框架搭建**
   - ✅ 4个配置类（MybatisPlus、Knife4j、Redis、WebMvc）
   - ✅ BaseEntity 实体基类
   - ✅ 3个枚举类（MetricStatus、DataSourceType、TimePeriod）
   - ✅ 3个工具类（SqlBuilderUtil、AesUtil、JsonUtil）

4. **数据库设计**
   - ✅ schema.sql（8张核心表DDL）
   - ✅ data.sql（测试数据）

5. **健康检查**
   - ✅ HealthController（2个接口）

### 📊 代码统计

| 类型 | 文件数 | 代码行数 |
|-----|-------|---------|
| 配置类 | 4 | ~350 |
| 通用类 | 6 | ~300 |
| 工具类 | 3 | ~250 |
| Controller | 1 | ~50 |
| SQL脚本 | 2 | ~500 |
| **总计** | **16** | **~1450** |

---

## 二、Phase 2 实施总结

### ✅ 已完成任务（业务分类体系）

1. **实体和Mapper**
   - ✅ BusinessSector、DataDomain、BusinessProcess 实体类
   - ✅ 3个Mapper接口（支持编码查询、级联统计）

2. **DTO层**
   - ✅ 9个DTO（每个模块Create/Update/Query各1个）

3. **Service层**
   - ✅ 3个Service接口和实现类
   - ✅ 完整CRUD操作
   - ✅ 业务校验（编码唯一性、级联删除检查）

4. **Controller层**
   - ✅ BusinessCategoryController（21个API接口）

### 📊 代码统计

| 类型 | 文件数 | 代码行数 |
|-----|-------|---------|
| 实体类 | 3 | ~250 |
| Mapper | 3 | ~150 |
| DTO | 9 | ~400 |
| Service | 6 | ~650 |
| Controller | 1 | ~200 |
| **总计** | **22** | **~1650** |

---

## 三、Phase 3 实施总结

### ✅ 已完成任务（数据源与元数据管理）

1. **实体和Mapper**
   - ✅ DataSource、MetadataTable、MetadataField 实体类
   - ✅ 3个Mapper接口

2. **DTO层**
   - ✅ 5个DTO（数据源管理 + 元数据同步）

3. **Service层**
   - ✅ DataSourceService（密码AES加密/解密）
   - ✅ MetadataService（核心：元数据同步）
   - ✅ JDBC动态连接测试
   - ✅ SHOW TABLES + DESC table 元数据同步

4. **Controller层**
   - ✅ DataSourceController（8个API接口）
   - ✅ MetadataController（5个API接口）

### 📊 代码统计

| 类型 | 文件数 | 代码行数 |
|-----|-------|---------|
| 实体类 | 3 | ~300 |
| Mapper | 3 | ~200 |
| DTO | 5 | ~250 |
| Service | 4 | ~750 |
| Controller | 2 | ~150 |
| **总计** | **17** | **~1650** |

---

## 四、Phase 4 实施总结

### ✅ 已完成任务（原子指标管理）

1. **实体和Mapper**
   - ✅ AtomicMetric 实体类
   - ✅ AtomicMetricMapper 接口

2. **DTO层**
   - ✅ 4个DTO（Create/Update/Query/SqlValidate）

3. **Service层**
   - ✅ AtomicMetricService 接口和实现
   - ✅ SQL基础校验（危险操作检测、聚合函数检测）
   - ✅ 状态管理（draft/pending/published/offline）

4. **Controller层**
   - ✅ AtomicMetricController（9个API接口）

### 📊 代码统计

| 类型 | 文件数 | 代码行数 |
|-----|-------|---------|
| 实体类 | 1 | ~80 |
| Mapper | 1 | ~80 |
| DTO | 4 | ~200 |
| Service | 2 | ~350 |
| Controller | 1 | ~130 |
| **总计** | **9** | **~840** |

---

## 五、Phase 5 实施总结

### ✅ 已完成任务（派生指标管理）

1. **实体和Mapper**
   - ✅ DerivedMetric 实体类
   - ✅ DerivedMetricMapper 接口

2. **DTO层**
   - ✅ 4个DTO（Create/Update/Query/SqlGenerate）

3. **Service层（核心功能）**
   - ✅ DerivedMetricService 接口和实现
   - ✅ **SQL自动生成引擎**（使用SqlBuilderUtil）
   - ✅ 时间周期计算（5种类型）
   - ✅ 业务限定JSON解析
   - ✅ 统计维度GROUP BY

4. **Controller层**
   - ✅ DerivedMetricController（9个API接口）

### 📊 代码统计

| 类型 | 文件数 | 代码行数 |
|-----|-------|---------|
| 实体类 | 1 | ~90 |
| Mapper | 1 | ~85 |
| DTO | 4 | ~210 |
| Service | 2 | ~420 |
| Controller | 1 | ~135 |
| **总计** | **9** | **~940** |

---

## 六、MVP总体统计

### 📊 完整统计数据

| Phase | 功能模块 | 文件数 | 代码行数 | API接口数 |
|-------|---------|-------|---------|-----------|
| Phase 1 | 基础框架 | 16 | ~1450 | 2 |
| Phase 2 | 业务分类体系 | 22 | ~1650 | 21 |
| Phase 3 | 数据源管理 | 17 | ~1650 | 13 |
| Phase 4 | 原子指标 | 9 | ~840 | 9 |
| Phase 5 | 派生指标 | 9 | ~940 | 9 |
| **总计** | **5大模块** | **73** | **~6530** | **54** |

### ✅ 核心功能清单

- ✅ 业务板块/数据域/业务过程三级分类管理
- ✅ 数据源管理（MySQL连接、密码AES加密）
- ✅ JDBC连接测试
- ✅ 元数据同步（表+字段）
- ✅ 原子指标全生命周期管理
- ✅ SQL校验（危险操作检测）
- ✅ 派生指标SQL自动生成
- ✅ 时间周期计算（5种类型）
- ✅ 业务限定JSON解析
- ✅ 统计维度GROUP BY

---

## 七、Phase 2-5 技术实现细节

### Phase 2: 业务分类体系（3天）

**目标**：实现三级业务分类管理

**任务清单**：
- [ ] 创建3个实体类（BusinessSector、DataDomain、BusinessProcess）
- [ ] 创建3个Mapper接口
- [ ] 创建9个DTO（每个模块Create/Update/Query各1个）
- [ ] 创建3个Service接口及实现
- [ ] 创建1个BusinessCategoryController
- [ ] 编写单元测试

**关键接口**：
- POST `/api/business/sectors` - 创建业务板块
- GET `/api/business/sectors` - 查询板块列表
- POST `/api/business/domains` - 创建数据域
- GET `/api/business/domains/by-sector/{sectorId}` - 按板块查询域

**验收标准**：
- ✅ 业务板块、数据域、业务过程完整CRUD
- ✅ 支持三级分类查询
- ✅ Knife4j文档完整
- ✅ 单元测试覆盖率>70%

### Phase 3: 数据源与元数据管理（4天）

**目标**：实现数据源连接和元数据同步

**任务清单**：
- [ ] 创建3个实体类（DataSource、MetadataTable、MetadataField）
- [ ] 创建3个Mapper接口
- [ ] 实现AES密码加密/解密
- [ ] 实现数据源连接测试功能
- [ ] 实现元数据同步功能（JDBC动态连接）
- [ ] 创建Service和Controller
- [ ] 编写集成测试

**技术难点**：
- 🔥 密码AES加密存储
- 🔥 JDBC动态连接外部数据源
- 🔥 元数据批量同步

**关键接口**：
- POST `/api/datasources` - 创建数据源
- POST `/api/datasources/{id}/test-connection` - 测试连接
- POST `/api/metadata/sync/{sourceId}` - 同步元数据

**验收标准**：
- ✅ 数据源密码加密存储
- ✅ 连接测试功能正常
- ✅ 元数据同步成功（表+字段）
- ✅ Mock模拟Hive/Doris

### Phase 4: 原子指标管理（3天）

**目标**：实现原子指标全生命周期管理

**任务清单**：
- [ ] 创建AtomicMetric实体类
- [ ] 创建Mapper接口
- [ ] 创建DTO（3个）
- [ ] 实现状态管理（draft → pending → published → offline）
- [ ] 实现SQL校验功能
- [ ] 创建Service和Controller
- [ ] 编写测试

**业务逻辑**：
- 指标编码唯一性校验
- 数据源表关联校验
- SQL语法基础校验
- 状态流转控制

**关键接口**：
- POST `/api/atomic-metrics` - 创建原子指标
- POST `/api/atomic-metrics/validate-sql` - 校验SQL
- GET `/api/atomic-metrics/code/{code}` - 按编码查询

**验收标准**：
- ✅ 原子指标完整CRUD
- ✅ 指标编码唯一性校验
- ✅ SQL基础校验
- ✅ 状态管理正常

### Phase 5: 派生指标管理（4天）

**目标**：实现派生指标SQL自动生成

**任务清单**：
- [ ] 创建DerivedMetric实体类
- [ ] 创建Mapper接口
- [ ] 创建DTO（3个）
- [ ] **实现SQL自动生成引擎（核心）**
- [ ] 实现时间周期计算
- [ ] 创建Service和Controller
- [ ] 编写测试

**技术难点**：
- 🔥 SQL自动生成（原子指标+业务限定+时间周期+统计维度）
- 🔥 时间周期SQL函数映射

**关键接口**：
- POST `/api/derived-metrics` - 创建派生指标
- POST `/api/derived-metrics/generate-sql` - 生成SQL预览

**验收标准**：
- ✅ 派生指标完整CRUD
- ✅ SQL自动生成功能正常
- ✅ 支持5种时间周期
- ✅ 业务限定JSON解析正确

### Phase 6: 联调测试与优化（2天）

**任务清单**：
- [ ] 端到端业务流程测试
- [ ] 性能优化（SQL索引、缓存）
- [ ] 代码规范检查
- [ ] Swagger文档完善
- [ ] 编写部署脚本
- [ ] 更新验证指南

**测试场景**：
1. 创建业务板块 → 数据域 → 业务过程
2. 创建数据源 → 测试连接 → 同步元数据
3. 创建原子指标 → 校验SQL
4. 创建派生指标 → 生成SQL → 验证结果

**验收标准**：
- ✅ 全流程业务测试通过
- ✅ API响应时间<2秒
- ✅ 单元测试覆盖率>70%
- ✅ 文档完整
- ✅ 代码提交到GitHub

---

## 三、开发规范

### 3.1 编码规范（严格遵循claude/CLAUDE.md）

- ✅ 类名：PascalCase
- ✅ 方法名：camelCase
- ✅ 常量：UPPER_CASE
- ✅ 缩进：4个空格
- ✅ 行宽：120字符
- ✅ 注释：类/方法必须添加JavaDoc

### 3.2 Git提交规范

**提交信息格式**：
```
<type>(<scope>): <subject>

<body>

Co-Authored-By: Claude Sonnet 4.5 <noreply@anthropic.com>
```

**Type类型**：
- `feat`: 新功能
- `fix`: Bug修复
- `refactor`: 重构
- `docs`: 文档更新
- `test`: 测试相关

**示例**：
```
feat(config): 添加MyBatis Plus配置

- 配置分页插件、乐观锁插件
- 配置逻辑删除
- 配置Mapper扫描路径

Co-Authored-By: Claude Sonnet 4.5 <noreply@anthropic.com>
```

---

## 四、关键技术实现指南

### 4.1 派生指标SQL自动生成

**实现位置**：`util/SqlBuilderUtil.java`

**核心算法**：
```java
public static String buildDerivedMetricSql(
    String technicalCaliber,      // 原子指标计算逻辑
    String sourceTableFullName,   // 来源表全名
    String businessConditions,    // 业务限定JSON
    String timePeriodCode,        // 时间周期
    String statisticalDimensions  // 统计维度
) {
    // 1. SELECT子句（维度 + 指标计算逻辑）
    // 2. FROM子句（来源表）
    // 3. WHERE子句（业务限定 + 时间周期）
    // 4. GROUP BY子句（统计维度）
}
```

### 4.2 数据源密码加密

**实现位置**：`util/AesUtil.java`

**使用示例**：
```java
// 创建数据源时加密
String encryptedPassword = AesUtil.encrypt(plainPassword);
dataSource.setPassword(encryptedPassword);

// 使用数据源时解密
String plainPassword = AesUtil.decrypt(dataSource.getPassword());
```

### 4.3 元数据同步

**实现位置**：`service/impl/MetadataServiceImpl.java`

**流程**：
```java
1. 读取数据源连接信息（解密密码）
2. 建立JDBC连接
3. 执行 SHOW TABLES FROM database
4. 对每张表执行 DESC table_name
5. 批量保存到 metadata_table 和 metadata_field
6. 更新 last_sync_time
```

---

## 五、测试指南

### 5.1 单元测试

**测试框架**：JUnit 5 + Mockito

**测试位置**：`src/test/java/`

**示例**：
```java
@SpringBootTest
class AtomicMetricServiceTest {
    @Test
    void testCreateAtomicMetric() {
        // 测试原子指标创建
    }
}
```

### 5.2 接口测试

**工具**：Knife4j在线测试 + Postman

**访问地址**：http://localhost:8080/api/doc.html

### 5.3 性能测试

**工具**：JMeter

**指标**：
- 并发用户：50
- 响应时间：<2秒
- 成功率：>99%

---

## 六、部署指南

### 6.1 环境准备

```bash
# 1. 安装Java 17
java -version

# 2. 安装MySQL 8.0
mysql --version

# 3. 安装Redis 6.0（可选）
redis-server --version
```

### 6.2 数据库初始化

```bash
# 创建数据库并导入表结构
mysql -u root -p < src/main/resources/db/schema.sql

# 导入测试数据
mysql -u root -p < src/main/resources/db/data.sql
```

### 6.3 配置修改

编辑 `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/index_management
    username: root
    password: your_password
```

### 6.4 启动应用

```bash
# 方式1：Maven启动
mvn spring-boot:run

# 方式2：打包后启动
mvn clean package
java -jar target/index-management-system-1.0.0-SNAPSHOT.jar
```

---

## 七、故障排查

### 7.1 常见问题

**问题1：项目启动失败 - 连接数据库失败**
- 检查MySQL是否启动
- 检查数据库名称和用户名密码
- 检查防火墙设置

**问题2：Knife4j文档无法访问**
- 确认URL：http://localhost:8080/api/doc.html
- 检查Knife4j配置是否正确
- 查看控制台日志

**问题3：Redis连接失败**
- 检查Redis是否启动
- 检查Redis连接配置
- 如暂时不需要，可注释Redis配置

---

**文档更新时间**：2026-01-17
**下一步**：开始Phase 2 - 业务分类体系实现
