# 大数据指标管理系统 - 浏览器验证指南

> **版本**: v2.0.0
> **更新时间**: 2026-01-17
> **当前进度**: Phase 1-5 MVP已完成 ✅✅✅✅✅

---

## 一、Phase 1 验证清单

### ✅ 环境验证

- [ ] **Java环境**：`java -version` 显示 Java 17
- [ ] **MySQL数据库**：已安装MySQL 8.0+
- [ ] **数据库创建**：已执行 `schema.sql` 创建8张表
- [ ] **测试数据**：已执行 `data.sql` 插入测试数据
- [ ] **Redis（可选）**：已安装Redis 6.0+

### ✅ 项目编译与启动

#### 1. 编译项目
```bash
mvn clean compile
```

**预期结果**：
```
[INFO] BUILD SUCCESS
[INFO] Total time: XX s
```

#### 2. 启动项目
```bash
mvn spring-boot:run
```

**预期输出**：
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::               (v2.7.18)

2026-01-17 10:00:00 [main] INFO  IndexManagementApplication - Starting IndexManagementApplication
2026-01-17 10:00:05 [main] INFO  IndexManagementApplication - Started IndexManagementApplication in 5.0 seconds
```

**验证点**：
- ✅ 无报错信息
- ✅ 显示 "Started IndexManagementApplication"
- ✅ 端口8080已监听

---

## 二、API接口验证

### 2.1 访问Knife4j API文档

**访问地址**：
```
http://localhost:8080/api/doc.html
```

**预期结果**：
- ✅ 页面成功加载
- ✅ 显示"大数据指标管理系统API文档"
- ✅ 显示"系统健康检查"分组

**截图示例**：
```
┌─────────────────────────────────────────┐
│ Knife4j 接口文档                         │
│                                          │
│ 大数据指标管理系统API文档                 │
│ 版本: 1.0.0                              │
│                                          │
│ ▼ 系统健康检查                           │
│   - GET /api/health/check   健康检查     │
│   - GET /api/health/info    获取系统信息  │
│                                          │
└─────────────────────────────────────────┘
```

### 2.2 测试健康检查接口

#### 测试1：健康检查

**请求**：
```
GET http://localhost:8080/api/health/check
```

**操作步骤**：
1. 在Knife4j页面点击 `/api/health/check`
2. 点击"调试"
3. 点击"发送"

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "status": "UP",
    "application": "Index Management System",
    "version": "1.0.0-SNAPSHOT",
    "timestamp": "2026-01-17 10:00:00",
    "message": "系统运行正常"
  },
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 响应状态码：200
- ✅ code字段：200
- ✅ data.status：UP
- ✅ data.application：Index Management System

#### 测试2：系统信息

**请求**：
```
GET http://localhost:8080/api/health/info
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "applicationName": "大数据指标管理系统",
    "version": "1.0.0-SNAPSHOT",
    "springBootVersion": "2.7.18",
    "mybatisPlusVersion": "3.5.5",
    "javaVersion": "17.0.x",
    "osName": "Mac OS X",
    "serverTime": "2026-01-17 10:00:00"
  },
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 响应状态码：200
- ✅ springBootVersion：2.7.18
- ✅ mybatisPlusVersion：3.5.5
- ✅ javaVersion：17.x

---

## 三、数据库验证

### 3.1 验证表创建

**SQL查询**：
```sql
USE index_management;
SHOW TABLES;
```

**预期结果**（8张表）：
```
+---------------------------+
| Tables_in_index_management |
+---------------------------+
| atomic_metric             |
| business_process          |
| business_sector           |
| data_domain               |
| data_source               |
| derived_metric            |
| metadata_field            |
| metadata_table            |
+---------------------------+
8 rows in set
```

**验证点**：
- ✅ 8张表全部创建成功
- ✅ 表名符合命名规范（小写下划线分隔）

### 3.2 验证测试数据

#### 查询业务板块
```sql
SELECT * FROM business_sector;
```

**预期结果**：
```
+----+-------------+-------------+----------------+
| id | sector_code | sector_name | status         |
+----+-------------+-------------+----------------+
|  1 | ECOMMERCE   | 电商业务     | 1              |
|  2 | FINANCE     | 金融业务     | 1              |
|  3 | LOGISTICS   | 物流业务     | 1              |
+----+-------------+-------------+----------------+
```

**验证点**：
- ✅ 插入了3条测试数据
- ✅ 数据编码、名称、状态正确

#### 查询原子指标
```sql
SELECT metric_code, metric_name, status FROM atomic_metric;
```

**预期结果**：
```
+--------------+------------+-----------+
| metric_code  | metric_name| status    |
+--------------+------------+-----------+
| order_amount | 订单金额   | published |
| order_count  | 订单数     | published |
| user_count   | 用户数     | published |
+--------------+------------+-----------+
```

**验证点**：
- ✅ 插入了3条原子指标
- ✅ 状态为published

---

## 四、配置验证

### 4.1 MyBatis Plus配置验证

**验证SQL日志**：

启动项目后，查看控制台日志，应该能看到：
```
==>  Preparing: SELECT ... FROM ...
==> Parameters: ...
<==    Columns: id, name, ...
<==        Row: 1, test, ...
<==      Total: 1
```

**验证点**：
- ✅ SQL日志正常输出
- ✅ 参数绑定正确

### 4.2 Redis配置验证（可选）

**前提**：Redis已启动

**验证方式**：
1. 查看启动日志，应该有：
```
RedisConnectionFactory initialized
```

2. 无Redis连接错误日志

**验证点**：
- ✅ 无Redis连接异常
- ✅ RedisTemplate初始化成功

---

## 五、功能验证（Phase 2-5 已完成）

### 5.1 业务分类管理（Phase 2）- 21个API ✅

#### 业务板块管理 (7个API)

**测试1：创建业务板块**
```
POST http://localhost:8080/api/business/sectors
Content-Type: application/json

{
  "sectorCode": "TEST_SECTOR",
  "sectorName": "测试板块",
  "description": "这是一个测试业务板块",
  "responsibleDept": "技术部",
  "responsiblePerson": "张三",
  "sortOrder": 1
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": 1,
  "timestamp": 1705463400000
}
```

**测试2：查询业务板块列表**
```
GET http://localhost:8080/api/business/sectors
```

**预期响应**：返回所有业务板块列表

**测试3：根据ID查询业务板块**
```
GET http://localhost:8080/api/business/sectors/{id}
```

**测试4：根据编码查询业务板块**
```
GET http://localhost:8080/api/business/sectors/code/{sectorCode}
```

**测试5：更新业务板块**
```
PUT http://localhost:8080/api/business/sectors/{id}
Content-Type: application/json

{
  "sectorName": "更新后的板块名称",
  "description": "更新后的描述"
}
```

**测试6：删除业务板块**
```
DELETE http://localhost:8080/api/business/sectors/{id}
```

**测试7：统计业务板块下的数据域数量**
```
GET http://localhost:8080/api/business/sectors/{id}/domain-count
```

#### 数据域管理 (7个API)

**测试8：创建数据域**
```
POST http://localhost:8080/api/business/domains
Content-Type: application/json

{
  "domainCode": "TRADE_DOMAIN",
  "domainName": "交易域",
  "sectorId": 1,
  "description": "电商交易相关数据域",
  "coreEntities": "[\"订单\",\"支付\",\"退款\"]",
  "dataSources": "[\"MySQL\",\"Hive\"]",
  "responsiblePerson": "李四"
}
```

**测试9-14**：同业务板块，包括查询列表、根据ID查询、根据编码查询、按板块查询、更新、删除

**关键验证点**：
- ✅ 数据域与业务板块的关联关系
- ✅ 级联查询功能（按板块查询域列表）
- ✅ 删除前检查下级业务过程

#### 业务过程管理 (7个API)

**测试15：创建业务过程**
```
POST http://localhost:8080/api/business/processes
Content-Type: application/json

{
  "processCode": "ORDER_PLACE",
  "processName": "下单",
  "domainId": 1,
  "description": "用户下单业务过程",
  "businessRules": "订单金额>0，库存充足",
  "triggerCondition": "用户点击提交订单",
  "factTables": "[\"dwd_trade_order_detail\"]",
  "dimensionTables": "[\"dim_user\",\"dim_product\"]",
  "coreMetrics": "[\"订单金额\",\"订单数\"]",
  "responsiblePerson": "王五"
}
```

**关键验证点**：
- ✅ 三级分类体系（板块→域→过程）
- ✅ 编码唯一性校验
- ✅ 删除前的关联检查

---

### 5.2 数据源管理（Phase 3）- 13个API ✅

#### 数据源管理 (8个API)

**测试1：创建数据源（密码自动加密）**
```
POST http://localhost:8080/api/datasources
Content-Type: application/json

{
  "sourceCode": "MYSQL_PROD",
  "sourceName": "生产环境MySQL",
  "sourceType": "MySQL",
  "connectionUrl": "jdbc:mysql://localhost:3306/trade_db",
  "username": "root",
  "password": "123456",
  "databaseName": "trade_db",
  "environment": "prod",
  "responsiblePerson": "DBA"
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": 1,
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 密码已AES加密存储（查询数据库验证）
- ✅ 返回数据源ID

**测试2：测试数据源连接**
```
POST http://localhost:8080/api/datasources/{id}/test-connection
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": "连接测试成功",
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 密码自动解密
- ✅ JDBC连接成功

**测试3-8**：分页查询、根据ID查询、根据编码查询、更新、删除、查询列表

#### 元数据管理 (5个API)

**测试9：同步元数据**
```
POST http://localhost:8080/api/metadata/sync/{sourceId}
Content-Type: application/json

{
  "databases": ["trade_db"],
  "syncMode": "full"
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "syncedTables": 10,
    "syncedFields": 120,
    "duration": "2.5s"
  },
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 使用SHOW TABLES同步表列表
- ✅ 使用DESC table_name同步字段信息
- ✅ 批量插入metadata_table和metadata_field

**测试10：分页查询元数据表**
```
POST http://localhost:8080/api/metadata/tables/page
Content-Type: application/json

{
  "pageNum": 1,
  "pageSize": 10,
  "sourceId": 1,
  "tableCode": "order"
}
```

**测试11：查询表详情**
```
GET http://localhost:8080/api/metadata/tables/{tableId}
```

**测试12：查询表的字段列表**
```
GET http://localhost:8080/api/metadata/tables/{tableId}/fields
```

**测试13：分页查询字段**
```
POST http://localhost:8080/api/metadata/fields/page
```

**关键验证点**：
- ✅ 密码AES加密/解密正常
- ✅ JDBC动态连接外部数据源
- ✅ 元数据同步功能完整

---

### 5.3 原子指标管理（Phase 4）- 9个API ✅

**测试1：创建原子指标**
```
POST http://localhost:8080/api/atomic-metrics
Content-Type: application/json

{
  "metricCode": "order_amount",
  "metricName": "订单金额",
  "metricNameEn": "order_amount",
  "businessCaliber": "统计所有已支付订单的金额总和",
  "technicalCaliber": "SUM(pay_amount)",
  "dataType": "numeric",
  "unit": "元",
  "sourceTableId": 1,
  "sourceField": "pay_amount",
  "statisticalGranularity": "summary",
  "domainId": 1,
  "responsiblePerson": "张三"
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": 1,
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 指标编码唯一性校验
- ✅ 数据源表关联校验
- ✅ 默认状态为draft

**测试2：SQL校验**
```
POST http://localhost:8080/api/atomic-metrics/validate-sql
Content-Type: application/json

{
  "sql": "SUM(pay_amount)"
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": "SQL校验通过",
  "timestamp": 1705463400000
}
```

**验证点**：
- ✅ 危险操作检测（DELETE、DROP、TRUNCATE）
- ✅ 聚合函数检测（SUM、COUNT、AVG等）

**测试3：更新指标状态**
```
PUT http://localhost:8080/api/atomic-metrics/{id}/status/{status}
```

**支持的状态流转**：
- draft → pending
- pending → published
- published → offline

**测试4-9**：分页查询、根据ID查询、根据编码查询、更新、删除、按域查询

**关键验证点**：
- ✅ 原子指标完整CRUD
- ✅ SQL基础校验
- ✅ 状态管理正常
- ✅ 编码唯一性约束

---

### 5.4 派生指标管理（Phase 5）- 9个API ✅

**测试1：创建派生指标（自动生成SQL）**
```
POST http://localhost:8080/api/derived-metrics
Content-Type: application/json

{
  "metricCode": "app_vip_7d_order_amount",
  "metricName": "近7日APP端VIP用户订单金额",
  "atomicMetricId": 1,
  "businessConditions": "{\"channel\":\"APP\",\"user_level\":\"VIP\"}",
  "timePeriod": "last_7d",
  "statisticalDimensions": "category_id,city",
  "updateFrequency": "day",
  "domainId": 1,
  "responsiblePerson": "李四"
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": 1,
  "timestamp": 1705463400000
}
```

**自动生成的SQL**（存储在calculated_sql字段）：
```sql
SELECT
  category_id,
  city,
  SUM(pay_amount) AS metric_value
FROM trade_db.dwd_trade_order_detail
WHERE channel = 'APP'
  AND user_level = 'VIP'
  AND dt >= DATE_SUB(CURRENT_DATE, INTERVAL 7 DAY)
GROUP BY category_id, city
```

**验证点**：
- ✅ SQL自动生成功能
- ✅ 业务限定JSON解析（WHERE条件）
- ✅ 时间周期计算（last_7d → SQL函数）
- ✅ 统计维度GROUP BY

**测试2：生成SQL预览**
```
POST http://localhost:8080/api/derived-metrics/generate-sql
Content-Type: application/json

{
  "atomicMetricId": 1,
  "businessConditions": "{\"channel\":\"APP\"}",
  "timePeriod": "last_30d",
  "statisticalDimensions": "category_id"
}
```

**预期响应**：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": "SELECT\n  category_id,\n  SUM(pay_amount) AS metric_value\nFROM ...",
  "timestamp": 1705463400000
}
```

**测试3：根据原子指标查询派生指标**
```
GET http://localhost:8080/api/derived-metrics/by-atomic/{atomicMetricId}
```

**测试4-9**：分页查询、根据ID查询、根据编码查询、更新、删除、更新状态

**支持的时间周期**：
- `last_1d` - 最近1天
- `last_7d` - 最近7天
- `last_30d` - 最近30天
- `natural_week` - 自然周
- `natural_month` - 自然月

**关键验证点**：
- ✅ 派生指标完整CRUD
- ✅ SQL自动生成引擎正常
- ✅ 支持5种时间周期
- ✅ 业务限定JSON解析正确
- ✅ 统计维度GROUP BY正确
- ✅ 与原子指标关联正常

---

## 六、性能验证

### 6.1 响应时间

**测试工具**：Knife4j或Postman

**验证点**：
- ✅ 健康检查接口响应时间 < 100ms
- ✅ 系统信息接口响应时间 < 100ms
- ✅ 后续CRUD接口响应时间 < 2秒

### 6.2 并发测试（可选）

**测试工具**：JMeter

**测试场景**：
- 并发用户：50
- 请求次数：100
- 目标接口：`/api/health/check`

**验证点**：
- ✅ 成功率 > 99%
- ✅ 平均响应时间 < 1秒
- ✅ 无异常日志

---

## 七、错误排查

### 7.1 启动失败

**问题**：项目无法启动

**排查步骤**：
1. 检查端口8080是否被占用：`lsof -i :8080`
2. 检查数据库连接配置
3. 检查Java版本：`java -version`
4. 查看启动日志中的错误信息

### 7.2 API文档无法访问

**问题**：http://localhost:8080/api/doc.html 无法访问

**排查步骤**：
1. 确认项目已启动
2. 确认URL正确（包含/api前缀）
3. 检查Knife4j配置是否正确
4. 清除浏览器缓存

### 7.3 数据库连接失败

**问题**：启动时报数据库连接异常

**排查步骤**：
1. 确认MySQL已启动：`ps aux | grep mysql`
2. 确认数据库已创建：`SHOW DATABASES LIKE 'index_management';`
3. 确认用户名密码正确
4. 测试连接：`mysql -u root -p index_management`

---

## 八、MVP完整验证报告模板

### MVP验证报告 (Phase 1-5)

**验证时间**：2026-01-17
**验证人**：___________
**MVP版本**：v2.0.0

#### Phase 1 - 基础框架验证

| 验证项 | 状态 | 备注 |
|-------|------|------|
| Java环境 | ☐ 通过 ☐ 失败 | |
| 数据库创建（8张表） | ☐ 通过 ☐ 失败 | |
| 项目启动 | ☐ 通过 ☐ 失败 | |
| Knife4j文档 | ☐ 通过 ☐ 失败 | |
| 健康检查接口 | ☐ 通过 ☐ 失败 | |
| MyBatis Plus配置 | ☐ 通过 ☐ 失败 | |

#### Phase 2 - 业务分类体系验证（21个API）

| 验证项 | 状态 | 备注 |
|-------|------|------|
| 业务板块CRUD | ☐ 通过 ☐ 失败 | |
| 数据域CRUD | ☐ 通过 ☐ 失败 | |
| 业务过程CRUD | ☐ 通过 ☐ 失败 | |
| 三级分类关联查询 | ☐ 通过 ☐ 失败 | |
| 编码唯一性校验 | ☐ 通过 ☐ 失败 | |
| 级联删除检查 | ☐ 通过 ☐ 失败 | |

#### Phase 3 - 数据源管理验证（13个API）

| 验证项 | 状态 | 备注 |
|-------|------|------|
| 数据源CRUD | ☐ 通过 ☐ 失败 | |
| 密码AES加密 | ☐ 通过 ☐ 失败 | |
| 数据源连接测试 | ☐ 通过 ☐ 失败 | |
| 元数据同步（表） | ☐ 通过 ☐ 失败 | |
| 元数据同步（字段） | ☐ 通过 ☐ 失败 | |
| 元数据分页查询 | ☐ 通过 ☐ 失败 | |

#### Phase 4 - 原子指标验证（9个API）

| 验证项 | 状态 | 备注 |
|-------|------|------|
| 原子指标CRUD | ☐ 通过 ☐ 失败 | |
| SQL基础校验 | ☐ 通过 ☐ 失败 | |
| 状态管理 | ☐ 通过 ☐ 失败 | |
| 编码唯一性 | ☐ 通过 ☐ 失败 | |
| 数据源表关联 | ☐ 通过 ☐ 失败 | |
| 分页查询 | ☐ 通过 ☐ 失败 | |

#### Phase 5 - 派生指标验证（9个API）

| 验证项 | 状态 | 备注 |
|-------|------|------|
| 派生指标CRUD | ☐ 通过 ☐ 失败 | |
| SQL自动生成 | ☐ 通过 ☐ 失败 | |
| 业务限定解析 | ☐ 通过 ☐ 失败 | |
| 时间周期计算（5种） | ☐ 通过 ☐ 失败 | |
| 统计维度GROUP BY | ☐ 通过 ☐ 失败 | |
| SQL预览生成 | ☐ 通过 ☐ 失败 | |

#### MVP统计数据

| 统计项 | 数值 |
|-------|------|
| 总文件数 | 73 |
| 总代码行数 | ~6530 |
| API接口数 | 54 |
| 数据库表数 | 8 |
| 核心功能模块数 | 5 |

#### 核心功能验证

- ☐ 三级业务分类体系（板块→域→过程）
- ☐ 数据源密码AES加密
- ☐ JDBC动态元数据同步
- ☐ 原子指标全生命周期管理
- ☐ 派生指标SQL自动生成引擎
- ☐ 5种时间周期支持
- ☐ 业务限定JSON解析
- ☐ 统一异常处理
- ☐ 统一Result响应封装
- ☐ MyBatis Plus分页查询

**总体结论**：☐ MVP验收通过 ☐ 需要修改

**优点记录**：
```
（记录MVP的优点）
```

**问题记录**：
```
（记录发现的问题）
```

**改进建议**：
```
（记录改进建议）
```

**签字确认**：___________

---

## 九、API接口完整清单

### 汇总统计

| 模块 | 接口数 | 路径前缀 |
|------|-------|---------|
| 健康检查 | 2 | /api/health |
| 业务板块 | 7 | /api/business/sectors |
| 数据域 | 7 | /api/business/domains |
| 业务过程 | 7 | /api/business/processes |
| 数据源 | 8 | /api/datasources |
| 元数据 | 5 | /api/metadata |
| 原子指标 | 9 | /api/atomic-metrics |
| 派生指标 | 9 | /api/derived-metrics |
| **合计** | **54** | - |

### 完整API列表

#### 1. 健康检查 (2个)
- GET /api/health/check - 健康检查
- GET /api/health/info - 系统信息

#### 2. 业务板块管理 (7个)
- POST /api/business/sectors - 创建业务板块
- PUT /api/business/sectors/{id} - 更新业务板块
- DELETE /api/business/sectors/{id} - 删除业务板块
- GET /api/business/sectors/{id} - 根据ID查询
- GET /api/business/sectors/code/{code} - 根据编码查询
- GET /api/business/sectors - 查询列表
- GET /api/business/sectors/{id}/domain-count - 统计数据域数量

#### 3. 数据域管理 (7个)
- POST /api/business/domains - 创建数据域
- PUT /api/business/domains/{id} - 更新数据域
- DELETE /api/business/domains/{id} - 删除数据域
- GET /api/business/domains/{id} - 根据ID查询
- GET /api/business/domains/code/{code} - 根据编码查询
- GET /api/business/domains/by-sector/{sectorId} - 按板块查询
- GET /api/business/domains/{id}/process-count - 统计业务过程数量

#### 4. 业务过程管理 (7个)
- POST /api/business/processes - 创建业务过程
- PUT /api/business/processes/{id} - 更新业务过程
- DELETE /api/business/processes/{id} - 删除业务过程
- GET /api/business/processes/{id} - 根据ID查询
- GET /api/business/processes/code/{code} - 根据编码查询
- GET /api/business/processes/by-domain/{domainId} - 按数据域查询
- POST /api/business/processes/page - 分页查询

#### 5. 数据源管理 (8个)
- POST /api/datasources - 创建数据源
- PUT /api/datasources/{id} - 更新数据源
- DELETE /api/datasources/{id} - 删除数据源
- GET /api/datasources/{id} - 根据ID查询
- GET /api/datasources/code/{code} - 根据编码查询
- POST /api/datasources/page - 分页查询
- POST /api/datasources/{id}/test-connection - 测试连接
- GET /api/datasources - 查询列表

#### 6. 元数据管理 (5个)
- POST /api/metadata/sync/{sourceId} - 同步元数据
- POST /api/metadata/tables/page - 分页查询表
- GET /api/metadata/tables/{tableId} - 查询表详情
- GET /api/metadata/tables/{tableId}/fields - 查询表字段
- POST /api/metadata/fields/page - 分页查询字段

#### 7. 原子指标管理 (9个)
- POST /api/atomic-metrics - 创建原子指标
- PUT /api/atomic-metrics/{id} - 更新原子指标
- DELETE /api/atomic-metrics/{id} - 删除原子指标
- GET /api/atomic-metrics/{id} - 根据ID查询
- GET /api/atomic-metrics/code/{code} - 根据编码查询
- POST /api/atomic-metrics/page - 分页查询
- POST /api/atomic-metrics/validate-sql - 校验SQL
- PUT /api/atomic-metrics/{id}/status/{status} - 更新状态
- GET /api/atomic-metrics/by-domain/{domainId} - 按域查询

#### 8. 派生指标管理 (9个)
- POST /api/derived-metrics - 创建派生指标
- PUT /api/derived-metrics/{id} - 更新派生指标
- DELETE /api/derived-metrics/{id} - 删除派生指标
- GET /api/derived-metrics/{id} - 根据ID查询
- GET /api/derived-metrics/code/{code} - 根据编码查询
- POST /api/derived-metrics/page - 分页查询
- POST /api/derived-metrics/generate-sql - 生成SQL预览
- PUT /api/derived-metrics/{id}/status/{status} - 更新状态
- GET /api/derived-metrics/by-atomic/{atomicMetricId} - 按原子指标查询

---

**文档更新时间**：2026-01-17
**MVP版本**：v2.0.0
**下一步**：根据验证报告进行优化迭代
