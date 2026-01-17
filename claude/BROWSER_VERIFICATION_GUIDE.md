# 大数据指标管理系统 - 浏览器验证指南

> **版本**: v1.0.0
> **更新时间**: 2026-01-17
> **当前进度**: Phase 1 已完成 ✅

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

## 五、功能验证（Phase 2-5 待实现）

### 5.1 业务分类管理（Phase 2）

- [ ] 创建业务板块
- [ ] 创建数据域
- [ ] 创建业务过程
- [ ] 三级分类查询

### 5.2 数据源管理（Phase 3）

- [ ] 创建数据源（密码加密）
- [ ] 测试数据源连接
- [ ] 同步元数据表
- [ ] 同步元数据字段

### 5.3 原子指标管理（Phase 4）

- [ ] 创建原子指标
- [ ] SQL校验
- [ ] 状态管理（draft → published）
- [ ] 按编码查询

### 5.4 派生指标管理（Phase 5）

- [ ] 创建派生指标
- [ ] SQL自动生成
- [ ] 生成SQL预览
- [ ] 时间周期计算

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

## 八、验证报告模板

### Phase 1 验证报告

**验证时间**：2026-01-17
**验证人**：___________

| 验证项 | 状态 | 备注 |
|-------|------|------|
| Java环境 | ☐ 通过 ☐ 失败 | |
| 数据库创建 | ☐ 通过 ☐ 失败 | |
| 项目启动 | ☐ 通过 ☐ 失败 | |
| Knife4j文档 | ☐ 通过 ☐ 失败 | |
| 健康检查接口 | ☐ 通过 ☐ 失败 | |
| 系统信息接口 | ☐ 通过 ☐ 失败 | |
| 数据库表验证 | ☐ 通过 ☐ 失败 | |
| 测试数据验证 | ☐ 通过 ☐ 失败 | |
| MyBatis Plus配置 | ☐ 通过 ☐ 失败 | |

**总体结论**：☐ 通过 ☐ 失败

**问题记录**：
```
（记录发现的问题）
```

**签字确认**：___________

---

**文档更新时间**：2026-01-17
**下一步**：Phase 2 验证 - 业务分类体系
