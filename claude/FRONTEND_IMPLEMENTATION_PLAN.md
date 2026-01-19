# 前端工程实施计划

> **创建时间**: 2026-01-18
> **项目名称**: 大数据指标管理系统前端工程
> **技术栈**: React 18 + TypeScript + Vite + Ant Design 5.x

---

## 📋 项目概述

### 目标
构建完整的企业级前端应用,包含7个核心模块,与Spring Boot后端API集成,实现完整的指标管理功能。

### 技术选型
- **框架**: React 18.2.0 + TypeScript 5.0
- **构建工具**: Vite 5.0
- **UI组件库**: Ant Design 5.x
- **路由**: React Router v6
- **状态管理**: React Context API + useReducer
- **HTTP请求**: Axios 1.6
- **图表库**: ECharts 5.4
- **代码编辑器**: Monaco Editor (用于SQL编辑)
- **CSS方案**: CSS Modules + Less

---

## 🎯 实施阶段

### 阶段1: 项目初始化与基础配置 (预计2小时)

#### 1.1 创建项目
```bash
npm create vite@latest frontend -- --template react-ts
cd frontend
npm install
```

#### 1.2 安装核心依赖
```bash
# UI组件库
npm install antd@5.x
npm install @ant-design/icons

# 路由
npm install react-router-dom@6

# HTTP请求
npm install axios

# 图表库
npm install echarts echarts-for-react

# 工具库
npm install dayjs lodash-es
npm install @types/lodash-es -D

# CSS预处理器
npm install less -D
```

#### 1.3 项目结构搭建
```
frontend/
├── public/
├── src/
│   ├── api/                    # API接口
│   │   ├── request.ts          # Axios配置
│   │   ├── business.ts         # 业务分类API
│   │   ├── datasource.ts       # 数据源API
│   │   ├── metadata.ts         # 元数据API
│   │   ├── atomicMetric.ts     # 原子指标API
│   │   └── derivedMetric.ts    # 派生指标API
│   ├── assets/                 # 静态资源
│   ├── components/             # 通用组件
│   │   ├── Layout/             # 布局组件
│   │   │   ├── Header.tsx
│   │   │   ├── Sidebar.tsx
│   │   │   ├── Breadcrumb.tsx
│   │   │   └── MainLayout.tsx
│   │   ├── PageHeader.tsx      # 页面头部
│   │   ├── CodeEditor.tsx      # 代码编辑器
│   │   └── QualifierEditor.tsx # 限定条件编辑器
│   ├── pages/                  # 页面组件
│   │   ├── Dashboard/          # 仪表板
│   │   ├── Business/           # 业务分类
│   │   │   ├── SectorList.tsx
│   │   │   ├── DomainList.tsx
│   │   │   └── ProcessList.tsx
│   │   ├── DataSource/         # 数据源管理
│   │   │   ├── DataSourceList.tsx
│   │   │   ├── MetadataSync.tsx
│   │   │   └── MetadataQuery.tsx
│   │   └── Metrics/            # 指标管理
│   │       ├── Atomic/         # 原子指标
│   │       └── Derived/        # 派生指标
│   ├── routes/                 # 路由配置
│   │   └── index.tsx
│   ├── styles/                 # 全局样式
│   │   ├── variables.less      # Less变量
│   │   └── global.less         # 全局样式
│   ├── types/                  # TypeScript类型定义
│   │   ├── business.ts
│   │   ├── datasource.ts
│   │   ├── metadata.ts
│   │   ├── atomicMetric.ts
│   │   └── derivedMetric.ts
│   ├── utils/                  # 工具函数
│   │   ├── request.ts
│   │   └── common.ts
│   ├── App.tsx
│   ├── main.tsx
│   └── vite-env.d.ts
├── .env
├── .env.development
├── .env.production
├── .gitignore
├── package.json
├── tsconfig.json
├── vite.config.ts
└── README.md
```

#### 1.4 配置文件
- `vite.config.ts`: Vite配置(代理、路径别名等)
- `tsconfig.json`: TypeScript配置
- `.env.development`: 开发环境配置
- `.env.production`: 生产环境配置

---

### 阶段2: 布局组件开发 (预计3小时)

#### 2.1 MainLayout组件
- Header + Sidebar + Content布局
- 响应式设计
- 支持Sidebar折叠/展开

#### 2.2 Header组件
- Logo和系统名称
- 用户信息和下拉菜单
- 通知图标(可选)

#### 2.3 Sidebar组件
- 菜单项配置
- 路由跳转
- 当前菜单高亮
- 支持二级菜单

#### 2.4 Breadcrumb组件
- 动态面包屑
- 基于路由自动生成

---

### 阶段3: 页面模块开发

#### 3.1 Dashboard仪表板 (预计2小时)
- 统计卡片(4个)
- 指标分类统计(饼图)
- 指标使用Top10(柱状图)
- 最近创建指标列表

#### 3.2 业务分类管理 (预计4小时)
- **业务板块管理**:
  - 列表展示(Table)
  - 新增/编辑表单(Modal)
  - 删除确认
  - 搜索功能
- **数据域管理**: 同业务板块
- **业务过程管理**:
  - 分页查询
  - 高级筛选

#### 3.3 数据源管理 (预计4小时)
- **数据源列表**:
  - CRUD操作
  - 连接测试
  - 密码安全输入
- **元数据同步**:
  - 选择数据源
  - 同步进度展示
  - 日志查看
- **元数据查询**:
  - 表列表
  - 字段详情(Drawer)

#### 3.4 原子指标管理 (预计5小时)
- **列表页**:
  - 高级筛选
  - 批量操作
  - 状态标签
  - 导出功能
- **表单页**:
  - 多步骤表单或单页表单
  - 字段验证
  - SQL编辑器
- **详情页**:
  - Tab切换(基本信息/被引用情况/版本历史)
  - 状态流转按钮

#### 3.5 派生指标管理 (预计6小时)
- **列表页**: 同原子指标
- **表单页**:
  - 5步分步表单
  - 原子指标选择
  - 限定条件编辑器
  - 时间周期选择
  - 计算公式编辑
- **详情页**: 同原子指标

---

### 阶段4: API集成与Mock数据 (预计3小时)

#### 4.1 Axios配置
```typescript
// src/api/request.ts
import axios from 'axios';

const request = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api',
  timeout: 10000,
});

// 请求拦截器
request.interceptors.request.use(
  (config) => {
    // 添加token等
    return config;
  },
  (error) => Promise.reject(error)
);

// 响应拦截器
request.interceptors.response.use(
  (response) => response.data,
  (error) => {
    // 统一错误处理
    return Promise.reject(error);
  }
);

export default request;
```

#### 4.2 API接口定义
为每个模块创建API文件,定义接口方法:
- `business.ts`: 业务分类相关API
- `datasource.ts`: 数据源相关API
- `atomicMetric.ts`: 原子指标相关API
- `derivedMetric.ts`: 派生指标相关API

#### 4.3 Mock数据服务
方案1: 使用MSW (Mock Service Worker)
方案2: 使用Vite插件 vite-plugin-mock
方案3: 直接在API层返回Mock数据(开发阶段)

---

### 阶段5: 联调测试 (预计4小时)

#### 5.1 启动后端服务
```bash
cd ../
mvn spring-boot:run
```

#### 5.2 前端启动
```bash
cd frontend
npm run dev
```

#### 5.3 功能测试
- 业务分类CRUD
- 数据源管理
- 元数据同步
- 原子指标管理
- 派生指标管理
- 状态流转
- 数据导出

#### 5.4 问题修复
记录并修复联调过程中发现的问题

---

### 阶段6: 功能验收 (预计2小时)

#### 6.1 验收清单
- [ ] 所有页面正常渲染
- [ ] 路由跳转正常
- [ ] CRUD操作成功
- [ ] 表单验证正常
- [ ] 搜索筛选功能正常
- [ ] 分页功能正常
- [ ] 状态流转正常
- [ ] 错误提示友好
- [ ] Loading状态正常
- [ ] 响应式布局正常

#### 6.2 性能检查
- [ ] 首页加载时间 < 2s
- [ ] 列表页加载时间 < 1.5s
- [ ] 页面切换流畅
- [ ] 无明显卡顿

#### 6.3 兼容性测试
- [ ] Chrome浏览器
- [ ] Edge浏览器
- [ ] Safari浏览器(Mac)

---

### 阶段7: 代码提交 (预计1小时)

#### 7.1 代码整理
- 删除调试代码
- 统一代码格式
- 补充注释

#### 7.2 Git提交
```bash
git add frontend/
git commit -m "feat(frontend): 完成前端工程开发

- 初始化React+TypeScript+Vite项目
- 实现Layout布局组件
- 完成Dashboard仪表板
- 完成业务分类管理模块
- 完成数据源管理模块
- 完成原子指标管理模块
- 完成派生指标管理模块
- 完成API集成和联调测试
- 通过功能验收"

git push origin main
```

---

## 📊 进度追踪

| 阶段 | 任务 | 预计时间 | 实际时间 | 状态 |
|------|------|---------|---------|------|
| 1 | 项目初始化 | 2h | - | ⬜ |
| 2 | 布局组件 | 3h | - | ⬜ |
| 3.1 | Dashboard | 2h | - | ⬜ |
| 3.2 | 业务分类 | 4h | - | ⬜ |
| 3.3 | 数据源 | 4h | - | ⬜ |
| 3.4 | 原子指标 | 5h | - | ⬜ |
| 3.5 | 派生指标 | 6h | - | ⬜ |
| 4 | API集成 | 3h | - | ⬜ |
| 5 | 联调测试 | 4h | - | ⬜ |
| 6 | 功能验收 | 2h | - | ⬜ |
| 7 | 代码提交 | 1h | - | ⬜ |
| **总计** | | **36h** | | |

---

## ⚠️ 风险和注意事项

### 技术风险
1. **Ant Design版本兼容**: 确保使用5.x版本,避免4.x的API差异
2. **TypeScript类型**: 后端DTO类型需要精确定义
3. **路由配置**: React Router v6语法与v5不同

### 开发注意事项
1. **API地址**: 开发环境使用代理避免跨域
2. **状态管理**: 简单场景使用Context,复杂场景考虑Redux
3. **性能优化**: 大列表使用虚拟滚动,图表懒加载
4. **错误处理**: 统一的错误提示和日志记录

### 测试注意事项
1. **Mock数据**: 确保Mock数据结构与后端一致
2. **边界情况**: 测试空数据、大数据量、错误响应
3. **用户体验**: Loading、Empty、Error状态完整

---

## 📚 参考文档

- [Ant Design 5.x官方文档](https://ant.design/)
- [React Router v6文档](https://reactrouter.com/)
- [Vite官方文档](https://vitejs.dev/)
- [TypeScript官方文档](https://www.typescriptlang.org/)
- [项目前端设计文档](../frontend-design/README.md)

---

**最后更新**: 2026-01-18
**文档版本**: v1.0.0
**负责人**: Claude AI (Sonnet 4.5)
