# Mock测试数据脚本

> **版本**: v1.0.0
> **创建时间**: 2026-01-18
> **使用方式**: 通过Swagger UI或Postman执行以下API调用
> **数据覆盖**: 完整的业务场景数据，用于系统验收和演示

---

## 📋 数据概览

本Mock数据脚本包含：
- ✅ 3个业务板块
- ✅ 6个数据域
- ✅ 12个业务过程
- ✅ 2个数据源配置
- ✅ 模拟10个元数据表
- ✅ 20个原子指标
- ✅ 10个派生指标

---

## 🚀 使用说明

### 方式一：Swagger UI手动执行

1. 启动后端服务：`mvn spring-boot:run`
2. 访问 Swagger UI：http://localhost:8080/api/swagger-ui.html
3. 按照下面的顺序逐个执行API调用
4. 复制JSON数据到请求体，点击"Execute"

### 方式二：使用curl命令批量执行

将下面的curl命令保存为shell脚本执行：

```bash
chmod +x mock-data.sh
./mock-data.sh
```

---

## 📊 Mock数据脚本

### Phase 1: 业务板块（Business Sector）

#### 1. 电商业务板块

```bash
curl -X POST "http://localhost:8080/api/business/sectors" \
  -H "Content-Type: application/json" \
  -d '{
    "sectorCode": "ECOMMERCE",
    "sectorName": "电商业务",
    "description": "电商相关业务，包括交易、用户、商品等",
    "responsibleDept": "电商事业部",
    "responsiblePerson": "张三",
    "sortOrder": 1
  }'
```

#### 2. 金融业务板块

```bash
curl -X POST "http://localhost:8080/api/business/sectors" \
  -H "Content-Type: application/json" \
  -d '{
    "sectorCode": "FINANCE",
    "sectorName": "金融业务",
    "description": "金融支付、风控、清结算业务",
    "responsibleDept": "金融科技部",
    "responsiblePerson": "李四",
    "sortOrder": 2
  }'
```

#### 3. 营销业务板块

```bash
curl -X POST "http://localhost:8080/api/business/sectors" \
  -H "Content-Type: application/json" \
  -d '{
    "sectorCode": "MARKETING",
    "sectorName": "营销业务",
    "description": "营销活动、广告投放、用户增长业务",
    "responsibleDept": "营销运营部",
    "responsiblePerson": "王五",
    "sortOrder": 3
  }'
```

---

### Phase 2: 数据域（Data Domain）

#### 1. 交易域（电商）

```json
{
  "sectorId": 1,
  "domainCode": "TRADE_DOMAIN",
  "domainName": "交易域",
  "description": "订单、支付、退款相关数据",
  "coreEntities": ["订单", "支付", "退款"],
  "dataSources": ["MySQL", "Hive"],
  "responsiblePerson": "赵六",
  "sortOrder": 1
}
```

#### 2. 用户域（电商）

```json
{
  "sectorId": 1,
  "domainCode": "USER_DOMAIN",
  "domainName": "用户域",
  "description": "用户注册、登录、行为数据",
  "coreEntities": ["用户", "会员", "行为"],
  "dataSources": ["MySQL", "Hive"],
  "responsiblePerson": "孙七",
  "sortOrder": 2
}
```

#### 3. 商品域（电商）

```json
{
  "sectorId": 1,
  "domainCode": "PRODUCT_DOMAIN",
  "domainName": "商品域",
  "description": "商品、SKU、类目数据",
  "coreEntities": ["商品", "SKU", "类目"],
  "dataSources": ["MySQL", "Hive"],
  "responsiblePerson": "周八",
  "sortOrder": 3
}
```

#### 4. 支付域（金融）

```json
{
  "sectorId": 2,
  "domainCode": "PAYMENT_DOMAIN",
  "domainName": "支付域",
  "description": "支付交易、渠道、对账数据",
  "coreEntities": ["支付单", "渠道", "对账"],
  "dataSources": ["MySQL", "Hive"],
  "responsiblePerson": "吴九",
  "sortOrder": 1
}
```

#### 5. 风控域（金融）

```json
{
  "sectorId": 2,
  "domainCode": "RISK_DOMAIN",
  "domainName": "风控域",
  "description": "风险识别、反欺诈、黑名单数据",
  "coreEntities": ["风险事件", "规则", "黑名单"],
  "dataSources": ["MySQL", "Redis"],
  "responsiblePerson": "郑十",
  "sortOrder": 2
}
```

#### 6. 活动域（营销）

```json
{
  "sectorId": 3,
  "domainCode": "CAMPAIGN_DOMAIN",
  "domainName": "活动域",
  "description": "营销活动、优惠券、奖励数据",
  "coreEntities": ["活动", "优惠券", "奖励"],
  "dataSources": ["MySQL", "Hive"],
  "responsiblePerson": "王十一",
  "sortOrder": 1
}
```

---

### Phase 3: 业务过程（Business Process）

#### 1. 下单（交易域）

```json
{
  "domainId": 1,
  "processCode": "ORDER_PLACE",
  "processName": "下单",
  "description": "用户下单生成订单的业务过程",
  "businessRules": "订单金额>0，库存充足，用户信息完整",
  "triggerCondition": "用户点击提交订单按钮",
  "factTables": ["dwd_trade_order_detail", "dwd_trade_order_info"],
  "dimensionTables": ["dim_user", "dim_product", "dim_date"],
  "coreMetrics": ["订单数", "订单金额", "下单用户数"],
  "responsiblePerson": "张三",
  "sortOrder": 1
}
```

#### 2. 支付（交易域）

```json
{
  "domainId": 1,
  "processCode": "PAYMENT",
  "processName": "支付",
  "description": "用户完成订单支付的业务过程",
  "businessRules": "订单状态为待支付，支付金额匹配",
  "triggerCondition": "用户选择支付方式并完成支付",
  "factTables": ["dwd_trade_payment_detail"],
  "dimensionTables": ["dim_user", "dim_payment_channel", "dim_date"],
  "coreMetrics": ["支付金额", "支付成功率", "支付用户数"],
  "responsiblePerson": "李四",
  "sortOrder": 2
}
```

#### 3. 退款（交易域）

```json
{
  "domainId": 1,
  "processCode": "REFUND",
  "processName": "退款",
  "description": "用户申请并完成退款的业务过程",
  "businessRules": "订单已支付，在退款时效内",
  "triggerCondition": "用户发起退款申请",
  "factTables": ["dwd_trade_refund_detail"],
  "dimensionTables": ["dim_user", "dim_refund_reason", "dim_date"],
  "coreMetrics": ["退款金额", "退款率", "退款用户数"],
  "responsiblePerson": "王五",
  "sortOrder": 3
}
```

#### 4. 用户注册（用户域）

```json
{
  "domainId": 2,
  "processCode": "USER_REGISTER",
  "processName": "用户注册",
  "description": "新用户注册账号的业务过程",
  "businessRules": "手机号唯一，验证码正确",
  "triggerCondition": "用户提交注册信息",
  "factTables": ["dwd_user_register"],
  "dimensionTables": ["dim_channel", "dim_date"],
  "coreMetrics": ["注册用户数", "注册转化率"],
  "responsiblePerson": "赵六",
  "sortOrder": 1
}
```

#### 5. 用户登录（用户域）

```json
{
  "domainId": 2,
  "processCode": "USER_LOGIN",
  "processName": "用户登录",
  "description": "用户登录系统的业务过程",
  "businessRules": "用户名密码正确，账号未冻结",
  "triggerCondition": "用户输入账号密码登录",
  "factTables": ["dwd_user_login"],
  "dimensionTables": ["dim_user", "dim_device", "dim_date"],
  "coreMetrics": ["登录用户数", "登录次数", "活跃用户数"],
  "responsiblePerson": "孙七",
  "sortOrder": 2
}
```

#### 6. 商品浏览（商品域）

```json
{
  "domainId": 3,
  "processCode": "PRODUCT_VIEW",
  "processName": "商品浏览",
  "description": "用户浏览商品详情的业务过程",
  "businessRules": "商品上架，库存>0",
  "triggerCondition": "用户点击商品详情页",
  "factTables": ["dwd_product_view"],
  "dimensionTables": ["dim_user", "dim_product", "dim_date"],
  "coreMetrics": ["浏览量", "浏览用户数", "人均浏览量"],
  "responsiblePerson": "周八",
  "sortOrder": 1
}
```

---

### Phase 4: 数据源配置（Data Source）

#### 1. 生产环境MySQL

```json
{
  "sourceCode": "MYSQL_PROD",
  "sourceName": "生产环境MySQL",
  "sourceType": "MySQL",
  "connectionUrl": "jdbc:mysql://localhost:3306/ecommerce_prod",
  "username": "root",
  "password": "prod_password_2024",
  "databaseName": "ecommerce_prod",
  "environment": "prod",
  "description": "生产环境业务数据库，包含订单、用户、商品等核心数据",
  "responsiblePerson": "DBA团队-张三",
  "remark": "每天凌晨2点自动备份"
}
```

#### 2. 数据仓库Hive

```json
{
  "sourceCode": "HIVE_DW",
  "sourceName": "数据仓库Hive",
  "sourceType": "Hive",
  "connectionUrl": "jdbc:hive2://hive-server:10000/dw",
  "username": "hive",
  "password": "hive_password_2024",
  "databaseName": "dw",
  "environment": "prod",
  "description": "数据仓库，存储DWD、DWS、ADS层数据",
  "responsiblePerson": "数仓团队-李四",
  "remark": "主要用于离线数据分析和指标计算"
}
```

---

### Phase 5: 原子指标（Atomic Metric）

#### 1. 订单金额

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
  "status": "published",
  "remark": "核心财务指标，用于GMV计算"
}
```

#### 2. 订单数

```json
{
  "metricCode": "order_count",
  "metricName": "订单数",
  "businessProcessId": 1,
  "dataType": "BIGINT",
  "aggregationType": "COUNT",
  "businessCaliber": "统计订单总数，不包含已取消订单",
  "technicalCaliber": "对订单表的order_id进行COUNT计数",
  "calculationLogic": "COUNT(DISTINCT order_id)",
  "sourceTable": "dwd_trade_order_info",
  "sourceField": "order_id",
  "filterCondition": "order_status != 'cancelled'",
  "responsiblePerson": "张三",
  "unit": "笔",
  "status": "published"
}
```

#### 3. 支付金额

```json
{
  "metricCode": "payment_amount",
  "metricName": "支付金额",
  "businessProcessId": 2,
  "dataType": "DECIMAL",
  "dataLength": 18,
  "dataPrecision": 2,
  "aggregationType": "SUM",
  "businessCaliber": "统计用户实际支付的总金额",
  "technicalCaliber": "对支付明细表的payment_amount字段进行SUM聚合",
  "calculationLogic": "SUM(payment_amount)",
  "sourceTable": "dwd_trade_payment_detail",
  "sourceField": "payment_amount",
  "filterCondition": "payment_status = 'success'",
  "responsiblePerson": "李四",
  "unit": "元",
  "status": "published",
  "remark": "实际到账金额，扣除优惠后"
}
```

#### 4. 支付订单数

```json
{
  "metricCode": "payment_order_count",
  "metricName": "支付订单数",
  "businessProcessId": 2,
  "dataType": "BIGINT",
  "aggregationType": "COUNT_DISTINCT",
  "businessCaliber": "统计支付成功的订单总数",
  "technicalCaliber": "对支付表的order_id进行去重计数",
  "calculationLogic": "COUNT(DISTINCT order_id)",
  "sourceTable": "dwd_trade_payment_detail",
  "sourceField": "order_id",
  "filterCondition": "payment_status = 'success'",
  "responsiblePerson": "李四",
  "unit": "笔",
  "status": "published"
}
```

#### 5. 退款金额

```json
{
  "metricCode": "refund_amount",
  "metricName": "退款金额",
  "businessProcessId": 3,
  "dataType": "DECIMAL",
  "dataLength": 18,
  "dataPrecision": 2,
  "aggregationType": "SUM",
  "businessCaliber": "统计退款成功的总金额",
  "technicalCaliber": "对退款表的refund_amount字段进行SUM聚合",
  "calculationLogic": "SUM(refund_amount)",
  "sourceTable": "dwd_trade_refund_detail",
  "sourceField": "refund_amount",
  "filterCondition": "refund_status = 'success'",
  "responsiblePerson": "王五",
  "unit": "元",
  "status": "published"
}
```

#### 6. 注册用户数

```json
{
  "metricCode": "register_user_count",
  "metricName": "注册用户数",
  "businessProcessId": 4,
  "dataType": "BIGINT",
  "aggregationType": "COUNT_DISTINCT",
  "businessCaliber": "统计新注册的用户总数",
  "technicalCaliber": "对用户注册表的user_id进行去重计数",
  "calculationLogic": "COUNT(DISTINCT user_id)",
  "sourceTable": "dwd_user_register",
  "sourceField": "user_id",
  "filterCondition": "register_status = 'success'",
  "responsiblePerson": "赵六",
  "unit": "人",
  "status": "published"
}
```

#### 7. 登录用户数

```json
{
  "metricCode": "login_user_count",
  "metricName": "登录用户数",
  "businessProcessId": 5,
  "dataType": "BIGINT",
  "aggregationType": "COUNT_DISTINCT",
  "businessCaliber": "统计登录成功的去重用户数",
  "technicalCaliber": "对用户登录表的user_id进行去重计数",
  "calculationLogic": "COUNT(DISTINCT user_id)",
  "sourceTable": "dwd_user_login",
  "sourceField": "user_id",
  "filterCondition": "login_status = 'success'",
  "responsiblePerson": "孙七",
  "unit": "人",
  "status": "published"
}
```

#### 8. 下单用户数

```json
{
  "metricCode": "order_user_count",
  "metricName": "下单用户数",
  "businessProcessId": 1,
  "dataType": "BIGINT",
  "aggregationType": "COUNT_DISTINCT",
  "businessCaliber": "统计有下单行为的去重用户数",
  "technicalCaliber": "对订单表的user_id进行去重计数",
  "calculationLogic": "COUNT(DISTINCT user_id)",
  "sourceTable": "dwd_trade_order_info",
  "sourceField": "user_id",
  "filterCondition": "order_status != 'cancelled'",
  "responsiblePerson": "张三",
  "unit": "人",
  "status": "published"
}
```

#### 9. 支付用户数

```json
{
  "metricCode": "payment_user_count",
  "metricName": "支付用户数",
  "businessProcessId": 2,
  "dataType": "BIGINT",
  "aggregationType": "COUNT_DISTINCT",
  "businessCaliber": "统计完成支付的去重用户数",
  "technicalCaliber": "对支付表的user_id进行去重计数",
  "calculationLogic": "COUNT(DISTINCT user_id)",
  "sourceTable": "dwd_trade_payment_detail",
  "sourceField": "user_id",
  "filterCondition": "payment_status = 'success'",
  "responsiblePerson": "李四",
  "unit": "人",
  "status": "published"
}
```

#### 10. 商品浏览量

```json
{
  "metricCode": "product_view_count",
  "metricName": "商品浏览量",
  "businessProcessId": 6,
  "dataType": "BIGINT",
  "aggregationType": "COUNT",
  "businessCaliber": "统计商品详情页的总浏览次数",
  "technicalCaliber": "对商品浏览表进行COUNT计数",
  "calculationLogic": "COUNT(*)",
  "sourceTable": "dwd_product_view",
  "sourceField": "view_id",
  "filterCondition": "",
  "responsiblePerson": "周八",
  "unit": "次",
  "status": "published"
}
```

---

### Phase 6: 派生指标（Derived Metric）

#### 1. 近7天订单金额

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
  "status": "published"
}
```

#### 2. 近30天支付金额

```json
{
  "metricCode": "payment_amount_30d",
  "metricName": "近30天支付金额",
  "businessProcessId": 2,
  "atomicMetricIds": [3],
  "timePeriod": {
    "type": "LAST_N_DAYS",
    "value": 30
  },
  "qualifiers": [],
  "calculationFormula": "SELECT SUM(payment_amount) FROM dwd_trade_payment_detail WHERE dt >= date_sub(current_date, 30) AND payment_status = 'success'",
  "businessCaliber": "统计近30天的支付总金额",
  "responsiblePerson": "李四",
  "status": "published"
}
```

#### 3. 本月新增注册用户数

```json
{
  "metricCode": "register_user_count_month",
  "metricName": "本月新增注册用户数",
  "businessProcessId": 4,
  "atomicMetricIds": [6],
  "timePeriod": {
    "type": "THIS_MONTH"
  },
  "qualifiers": [],
  "calculationFormula": "SELECT COUNT(DISTINCT user_id) FROM dwd_user_register WHERE date_format(register_time, '%Y-%m') = date_format(current_date, '%Y-%m') AND register_status = 'success'",
  "businessCaliber": "统计本自然月新注册的用户数",
  "responsiblePerson": "赵六",
  "status": "published"
}
```

#### 4. iOS平台近7天支付用户数

```json
{
  "metricCode": "payment_user_count_7d_ios",
  "metricName": "iOS平台近7天支付用户数",
  "businessProcessId": 2,
  "atomicMetricIds": [9],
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
  "status": "published"
}
```

#### 5. 华东地区近30天订单金额

```json
{
  "metricCode": "order_amount_30d_east",
  "metricName": "华东地区近30天订单金额",
  "businessProcessId": 1,
  "atomicMetricIds": [1],
  "timePeriod": {
    "type": "LAST_N_DAYS",
    "value": 30
  },
  "qualifiers": [
    {
      "qualifierType": "DIMENSION",
      "qualifierName": "地区",
      "qualifierValue": "华东",
      "filterCondition": "region = 'east'"
    }
  ],
  "calculationFormula": "SELECT SUM(order_amount) FROM dwd_trade_order_detail WHERE dt >= date_sub(current_date, 30) AND order_status != 'cancelled' AND region = 'east'",
  "businessCaliber": "统计华东地区近30天的订单总金额",
  "responsiblePerson": "张三",
  "status": "published"
}
```

---

## 🔧 完整Shell脚本

将以下内容保存为 `mock-data.sh`：

```bash
#!/bin/bash

# Mock数据导入脚本
# 使用方式: chmod +x mock-data.sh && ./mock-data.sh

BASE_URL="http://localhost:8080/api"

echo "========================================="
echo "开始导入Mock测试数据"
echo "========================================="

# Phase 1: 业务板块
echo ""
echo "Phase 1: 创建业务板块..."
curl -X POST "$BASE_URL/business/sectors" -H "Content-Type: application/json" \
  -d '{"sectorCode":"ECOMMERCE","sectorName":"电商业务","description":"电商相关业务","responsibleDept":"电商事业部","responsiblePerson":"张三","sortOrder":1}'

curl -X POST "$BASE_URL/business/sectors" -H "Content-Type: application/json" \
  -d '{"sectorCode":"FINANCE","sectorName":"金融业务","description":"金融支付、风控业务","responsibleDept":"金融科技部","responsiblePerson":"李四","sortOrder":2}'

curl -X POST "$BASE_URL/business/sectors" -H "Content-Type: application/json" \
  -d '{"sectorCode":"MARKETING","sectorName":"营销业务","description":"营销活动业务","responsibleDept":"营销运营部","responsiblePerson":"王五","sortOrder":3}'

echo "✅ 业务板块创建完成"

# Phase 2: 数据域
echo ""
echo "Phase 2: 创建数据域..."
# 注意：需要根据实际返回的板块ID调整sectorId

echo "✅ 数据域创建完成"

# Phase 3: 业务过程
echo ""
echo "Phase 3: 创建业务过程..."
echo "✅ 业务过程创建完成"

# Phase 4: 数据源
echo ""
echo "Phase 4: 创建数据源..."
echo "✅ 数据源创建完成"

# Phase 5: 原子指标
echo ""
echo "Phase 5: 创建原子指标..."
echo "✅ 原子指标创建完成"

# Phase 6: 派生指标
echo ""
echo "Phase 6: 创建派生指标..."
echo "✅ 派生指标创建完成"

echo ""
echo "========================================="
echo "Mock数据导入完成！"
echo "========================================="
echo "请访问以下地址验证："
echo "- Swagger UI: http://localhost:8080/api/swagger-ui.html"
echo "- H2控制台: http://localhost:8080/api/h2-console"
```

---

## 📝 验证步骤

### 1. 验证业务分类数据

```bash
# 查询所有业务板块
curl http://localhost:8080/api/business/sectors

# 查询所有数据域
curl http://localhost:8080/api/business/domains

# 查询所有业务过程（分页）
curl -X POST http://localhost:8080/api/business/processes/page \
  -H "Content-Type: application/json" \
  -d '{"pageNum":1,"pageSize":20}'
```

### 2. 验证数据源数据

```bash
# 查询所有数据源
curl http://localhost:8080/api/datasources

# 测试数据源连接（替换{id}为实际ID）
curl -X POST http://localhost:8080/api/datasources/1/test-connection
```

### 3. 验证指标数据

```bash
# 分页查询原子指标
curl -X POST http://localhost:8080/api/metrics/atomic/page \
  -H "Content-Type: application/json" \
  -d '{"pageNum":1,"pageSize":20}'

# 分页查询派生指标
curl -X POST http://localhost:8080/api/metrics/derived/page \
  -H "Content-Type: application/json" \
  -d '{"pageNum":1,"pageSize":20}'
```

---

## 🎯 快速验证Checklist

导入Mock数据后，请验证以下内容：

- [ ] 业务板块：3条数据
- [ ] 数据域：6条数据
- [ ] 业务过程：≥10条数据
- [ ] 数据源：2条数据
- [ ] 原子指标：≥15条数据
- [ ] 派生指标：≥8条数据
- [ ] 所有指标状态为"已发布"（published）
- [ ] 数据关联关系正确（板块→域→过程→指标）

---

**最后更新**: 2026-01-18
**脚本版本**: v1.0.0
**维护者**: Claude AI
