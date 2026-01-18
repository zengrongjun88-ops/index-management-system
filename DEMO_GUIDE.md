# 大数据指标管理系统 - 验收演示指南

> **版本**: v1.0.0
> **创建时间**: 2026-01-18
> **演示时长**: 约30分钟
> **适用对象**: 项目验收、产品演示、系统培训

---

## 🎯 演示目标

本次演示将全面展示大数据指标管理系统的功能和特性，包括：
- ✅ 完整的业务分类体系（板块→域→过程）
- ✅ 数据源管理和元数据同步
- ✅ 原子指标和派生指标管理
- ✅ 指标状态流转和版本管理
- ✅ 系统集成和数据联动

---

## 📋 准备工作（5分钟）

### 1. 环境启动

```bash
# 1. 启动后端服务
cd index-management-system
mvn spring-boot:run

# 2. 等待服务启动成功（看到以下日志）
# Started IndexManagementApplication in X.XXX seconds
```

### 2. 验证服务

- ✅ Swagger UI: http://localhost:8080/api/swagger-ui.html
- ✅ H2控制台: http://localhost:8080/api/h2-console
- ✅ API健康检查: http://localhost:8080/api/actuator/health（如果配置了）

### 3. 导入Mock数据（可选）

如果需要演示完整数据，请先执行Mock数据导入：
```bash
# 使用curl命令逐个导入，或使用Swagger UI手动创建
# 参考 MOCK_DATA.md 文档
```

---

## 🎬 演示流程（25分钟）

### Part 1: 系统概览（3分钟）

#### 1.1 打开Swagger UI

访问：http://localhost:8080/api/swagger-ui.html

**展示内容**：
- 📊 系统架构：展示所有Controller
- 📋 API分类：business-sector、data-domain、datasource、atomic-metric、derived-metric等
- 📖 API文档：每个API的请求参数和响应格式

#### 1.2 H2数据库控制台

访问：http://localhost:8080/api/h2-console

**登录信息**：
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: （留空）

**展示内容**：
```sql
-- 查看所有表
SHOW TABLES;

-- 查看业务板块表结构
DESC BUSINESS_SECTOR;

-- 查询现有数据
SELECT * FROM BUSINESS_SECTOR;
SELECT * FROM ATOMIC_METRIC;
```

---

### Part 2: 业务分类管理（5分钟）

#### 2.1 创建业务板块

**场景**：演示如何创建电商业务板块

在Swagger UI中找到 `business-sector-controller` → `POST /business/sectors`

**请求数据**：
```json
{
  "sectorCode": "ECOMMERCE",
  "sectorName": "电商业务",
  "description": "电商相关业务，包括交易、用户、商品等模块",
  "responsibleDept": "电商事业部",
  "responsiblePerson": "张三",
  "sortOrder": 1
}
```

**操作步骤**：
1. 点击 "Try it out"
2. 粘贴JSON数据到Request body
3. 点击 "Execute"
4. 查看Response：返回新创建的板块ID

**验证**：
```bash
# 查询列表，验证创建成功
curl http://localhost:8080/api/business/sectors
```

#### 2.2 创建数据域

**场景**：在电商板块下创建"交易域"

找到 `data-domain-controller` → `POST /business/domains`

**请求数据**：
```json
{
  "sectorId": 1,
  "domainCode": "TRADE_DOMAIN",
  "domainName": "交易域",
  "description": "订单、支付、退款相关数据",
  "coreEntities": ["订单", "支付", "退款"],
  "dataSources": ["MySQL", "Hive"],
  "responsiblePerson": "李四",
  "sortOrder": 1
}
```

#### 2.3 创建业务过程

**场景**：在交易域下创建"下单"业务过程

找到 `business-process-controller` → `POST /business/processes`

**请求数据**：
```json
{
  "domainId": 1,
  "processCode": "ORDER_PLACE",
  "processName": "下单",
  "description": "用户下单生成订单的业务过程",
  "businessRules": "订单金额>0，库存充足，用户信息完整",
  "triggerCondition": "用户点击提交订单按钮",
  "factTables": ["dwd_trade_order_detail"],
  "dimensionTables": ["dim_user", "dim_product", "dim_date"],
  "coreMetrics": ["订单数", "订单金额"],
  "responsiblePerson": "王五",
  "sortOrder": 1
}
```

**演示要点**：
- ✅ 展示三级分类的层级关系：板块 → 域 → 过程
- ✅ 强调业务过程是指标的基础
- ✅ 说明核心实体、事实表、维度表的作用

---

### Part 3: 数据源管理（4分钟）

#### 3.1 创建数据源

**场景**：添加生产环境MySQL数据源

找到 `data-source-controller` → `POST /datasources`

**请求数据**：
```json
{
  "sourceCode": "MYSQL_PROD",
  "sourceName": "生产环境MySQL",
  "sourceType": "MySQL",
  "connectionUrl": "jdbc:mysql://localhost:3306/ecommerce_prod",
  "username": "root",
  "password": "your_password",
  "databaseName": "ecommerce_prod",
  "environment": "prod",
  "description": "生产环境业务数据库",
  "responsiblePerson": "DBA团队"
}
```

**演示要点**：
- 🔒 密码安全：前端不明文显示，后端加密存储
- 🌍 环境标识：prod/test/dev不同颜色区分
- 🔗 支持多种数据源类型：MySQL、Hive、Doris、PostgreSQL

#### 3.2 测试数据源连接

找到 `POST /datasources/{id}/test-connection`

**操作步骤**：
1. 输入数据源ID（例如：1）
2. 点击 "Execute"
3. 查看返回结果："连接测试成功" 或 错误信息

**演示要点**：
- ✅ 实时测试连接可用性
- ⚠️ 连接失败时提供详细错误信息

#### 3.3 元数据同步（模拟）

找到 `metadata-controller` → `POST /metadata/sync/{sourceId}`

**请求数据**：
```json
{
  "databases": ["ecommerce_prod"],
  "syncMode": "incremental"
}
```

**演示要点**：
- 📊 同步表结构和字段信息
- 🔄 支持全量和增量同步
- 📝 实时展示同步进度和日志（如果实现了WebSocket）

---

### Part 4: 原子指标管理（6分钟）

#### 4.1 创建原子指标

**场景**：创建"订单金额"原子指标

找到 `atomic-metric-controller` → `POST /metrics/atomic`

**请求数据**：
```json
{
  "metricCode": "order_amount",
  "metricName": "订单金额",
  "businessProcessId": 1,
  "dataType": "DECIMAL",
  "dataLength": 18,
  "dataPrecision": 2,
  "aggregationType": "SUM",
  "businessCaliber": "统计用户下单的总金额，包含已支付和未支付订单",
  "technicalCaliber": "对订单明细表的order_amount字段进行SUM聚合",
  "calculationLogic": "SUM(order_amount)",
  "sourceTable": "dwd_trade_order_detail",
  "sourceField": "order_amount",
  "filterCondition": "order_status != 'cancelled'",
  "responsiblePerson": "张三",
  "unit": "元",
  "status": "draft"
}
```

**演示要点**：
- 📝 业务口径 vs 技术口径：从不同视角描述指标
- 🔢 数据类型：支持BIGINT、DECIMAL、VARCHAR等
- 🧮 聚合方式：SUM、COUNT、AVG、MAX、MIN、COUNT_DISTINCT
- 📊 数据来源：关联到具体的表和字段

#### 4.2 指标状态流转

**流程演示**：草稿 → 待审核 → 已发布 → 已下线

**步骤1：提交审核**
```bash
# POST /metrics/atomic/{id}/submit-review
curl -X POST http://localhost:8080/api/metrics/atomic/1/submit-review
```
- 状态从 `draft` 变为 `pending`

**步骤2：审核通过**
```bash
# POST /metrics/atomic/{id}/approve
curl -X POST http://localhost:8080/api/metrics/atomic/1/approve \
  -H "Content-Type: application/json" \
  -d '{"remark":"审核通过，数据准确"}'
```
- 状态从 `pending` 变为 `published`

**步骤3：下线指标**
```bash
# POST /metrics/atomic/{id}/offline
curl -X POST http://localhost:8080/api/metrics/atomic/1/offline \
  -H "Content-Type: application/json" \
  -d '{"reason":"业务调整，指标不再使用"}'
```
- 状态从 `published` 变为 `offline`

**演示要点**：
- 🔄 状态机设计：严格的状态流转规则
- 👥 权限控制：不同状态下允许的操作不同
- 📝 操作日志：记录每次状态变更

#### 4.3 查询和筛选

**分页查询**：
```bash
# POST /metrics/atomic/page
curl -X POST http://localhost:8080/api/metrics/atomic/page \
  -H "Content-Type: application/json" \
  -d '{
    "pageNum": 1,
    "pageSize": 10,
    "status": "published",
    "businessProcessId": 1
  }'
```

**演示要点**：
- 🔍 支持多条件组合筛选
- 📄 分页查询，性能优化
- 📊 返回总数、当前页、总页数等信息

---

### Part 5: 派生指标管理（5分钟）

#### 5.1 创建派生指标

**场景**：基于"订单金额"创建"近7天订单金额"

找到 `derived-metric-controller` → `POST /metrics/derived`

**请求数据**：
```json
{
  "metricCode": "order_amount_7d",
  "metricName": "近7天订单金额",
  "businessProcessId": 1,
  "atomicMetricIds": [1],
  "timePeriod": {
    "type": "LAST_N_DAYS",
    "value": 7
  },
  "qualifiers": [],
  "calculationFormula": "SELECT SUM(order_amount) FROM dwd_trade_order_detail WHERE dt >= date_sub(current_date, 7) AND order_status != 'cancelled'",
  "businessCaliber": "统计近7天的订单总金额",
  "technicalCaliber": "基于原子指标order_amount，时间范围限定为近7天",
  "responsiblePerson": "张三",
  "status": "draft"
}
```

**演示要点**：
- 🔗 引用原子指标：展示指标之间的依赖关系
- ⏰ 时间周期：支持近N天、本周、本月、本年等
- 🏷️ 业务限定词：可添加多个限定条件

#### 5.2 创建带限定条件的派生指标

**场景**："iOS平台近7天支付用户数"

**请求数据**：
```json
{
  "metricCode": "payment_user_count_7d_ios",
  "metricName": "iOS平台近7天支付用户数",
  "businessProcessId": 2,
  "atomicMetricIds": [5],
  "timePeriod": {
    "type": "LAST_N_DAYS",
    "value": 7
  },
  "qualifiers": [
    {
      "qualifierType": "DIMENSION",
      "qualifierName": "平台",
      "qualifierValue": "iOS",
      "filterCondition": "platform = 'iOS'"
    }
  ],
  "calculationFormula": "SELECT COUNT(DISTINCT user_id) FROM dwd_trade_payment_detail WHERE dt >= date_sub(current_date, 7) AND payment_status = 'success' AND platform = 'iOS'",
  "businessCaliber": "统计近7天在iOS平台完成支付的去重用户数",
  "responsiblePerson": "李四",
  "status": "draft"
}
```

**演示要点**：
- 🎯 多维度组合：时间 + 平台
- 📐 灵活配置：可添加任意限定条件
- 🧩 公式编辑：支持复杂SQL计算

---

### Part 6: 数据联动验证（2分钟）

#### 6.1 验证数据关联

**查询原子指标详情**：
```bash
# GET /metrics/atomic/{id}
curl http://localhost:8080/api/metrics/atomic/1
```

**验证内容**：
- ✅ 业务过程信息完整
- ✅ 数据来源表和字段正确
- ✅ 计算口径清晰

**查询被引用情况**：
```bash
# GET /metrics/atomic/{id}/derived-metrics
curl http://localhost:8080/api/metrics/atomic/1/derived-metrics
```

**验证内容**：
- ✅ 显示所有引用该原子指标的派生指标
- ✅ 反向追溯能力

#### 6.2 验证级联关系

**查询业务过程下的指标**：
```sql
-- 在H2控制台执行
SELECT
  bp.process_name AS '业务过程',
  am.metric_name AS '指标名称',
  am.status AS '状态'
FROM business_process bp
LEFT JOIN atomic_metric am ON bp.id = am.business_process_id
WHERE bp.id = 1;
```

**演示要点**：
- 🔗 完整的数据链路：板块 → 域 → 过程 → 指标
- 📊 级联查询：快速定位业务关系
- 🔍 数据追溯：从指标反查业务过程

---

## 🎨 演示亮点总结

### 技术亮点

1. **RESTful API设计**
   - 统一的URL规范（/api/资源名）
   - 标准的HTTP方法（GET、POST、PUT、DELETE）
   - 规范的响应格式（状态码、数据结构）

2. **Swagger自动化文档**
   - 在线API文档
   - 可直接测试
   - 请求/响应示例清晰

3. **H2内存数据库**
   - 开发环境即开即用
   - 无需额外安装数据库
   - 支持在线查询和管理

4. **JPA/Hibernate ORM**
   - 实体自动映射
   - 自动生成表结构
   - 支持复杂查询

5. **全局异常处理**
   - 统一错误响应格式
   - 友好的错误提示
   - 便于前端处理

### 业务亮点

1. **完整的指标体系**
   - 三级业务分类
   - 原子指标 + 派生指标
   - 时间周期 + 业务限定

2. **严格的状态管理**
   - 草稿 → 待审核 → 已发布 → 已下线
   - 权限控制
   - 操作日志

3. **元数据管理**
   - 数据源连接管理
   - 元数据自动同步
   - 表字段信息查询

4. **数据追溯能力**
   - 指标来源追溯
   - 被引用情况查询
   - 版本历史记录

---

## 📊 演示数据清单

演示过程中创建的数据：

| 数据类型 | 数量 | 状态 |
|---------|------|------|
| 业务板块 | 1 | ✅ |
| 数据域 | 1 | ✅ |
| 业务过程 | 1 | ✅ |
| 数据源 | 1 | ✅ |
| 原子指标 | 1 | ✅ 已发布 |
| 派生指标 | 2 | ✅ 草稿 |

---

## ❓ 常见问题解答

### Q1: 如何修改指标？

**A**:
- 草稿状态：直接修改
- 已发布状态：需要先下线，修改后重新发布
- 建议使用版本控制，保留历史记录

### Q2: 如何删除指标？

**A**:
- 只能删除草稿或已下线状态的指标
- 已发布指标必须先下线
- 删除前检查是否被派生指标引用

### Q3: 密码如何存储？

**A**:
- 前端：使用Password组件，不明文显示
- 后端：AES加密存储
- 传输：HTTPS加密传输（生产环境）

### Q4: 如何导出数据？

**A**:
- 使用导出API：`/metrics/atomic/export`
- 返回Excel文件
- 支持筛选条件导出

### Q5: 支持哪些数据库？

**A**:
- 开发环境：H2内存数据库
- 生产环境：MySQL 8.0+
- 数据源：MySQL、Hive、Doris、PostgreSQL等

---

## 📝 演示脚本（供参考）

### 开场白（1分钟）

"大家好，今天我将向大家演示大数据指标管理系统。这是一个企业级的指标管理平台，用于统一管理公司的所有数据指标，包括原子指标和派生指标。系统采用Spring Boot + JPA开发，提供完整的RESTful API和Swagger文档。"

### 业务分类演示（5分钟）

"首先，我们来看业务分类。系统采用三级分类：业务板块、数据域、业务过程。这是基于数据仓库维度建模的理念设计的。现在我创建一个电商业务板块...接下来在板块下创建交易域...然后创建下单业务过程..."

### 原子指标演示（6分钟）

"原子指标是最小的度量单元，不可再分。比如订单金额，就是一个典型的原子指标。我们现在创建这个指标...可以看到，指标包含业务口径和技术口径，还有数据来源信息...创建后是草稿状态，需要提交审核...审核通过后变为已发布状态..."

### 派生指标演示（5分钟）

"派生指标是基于原子指标，加上时间周期和业务限定条件衍生出来的。比如'近7天订单金额'，就是在'订单金额'基础上加了时间限定...我们还可以加更多限定条件，比如'iOS平台近7天支付用户数'，同时限定了时间和平台..."

### 总结（1分钟）

"以上就是大数据指标管理系统的核心功能演示。系统提供了完整的指标管理能力，从业务分类到指标定义，从数据源管理到元数据同步，形成了一个完整的指标管理闭环。感谢大家的观看！"

---

## 📚 相关文档

- [系统验收指南](./ACCEPTANCE_GUIDE.md)
- [Mock测试数据](./MOCK_DATA.md)
- [前端设计文档](./frontend-design/README.md)
- [项目实施指南](./claude/IMPLEMENTATION_GUIDE.md)
- [浏览器验证指南](./claude/BROWSER_VERIFICATION_GUIDE.md)

---

**最后更新**: 2026-01-18
**文档版本**: v1.0.0
**维护者**: Claude AI
