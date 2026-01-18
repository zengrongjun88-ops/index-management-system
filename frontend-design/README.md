# 大数据指标管理系统 - 前端设计文档

> **版本**: v1.0.0
> **更新时间**: 2026-01-18
> **文档状态**: ✅ 已完成
> **适用范围**: 大数据指标管理系统前端应用

---

## 📚 文档索引

### 核心设计规范

| 序号 | 文档名称 | 文件名 | 状态 | 说明 |
|------|---------|--------|------|------|
| 00 | 设计规范 | [00-设计规范.md](./00-设计规范.md) | ✅ | 色彩、字体、间距、圆角、阴影、图标等设计规范 |
| 01 | 布局设计 | [01-布局设计.md](./01-布局设计.md) | ✅ | Header、Sidebar、Breadcrumb、Content布局设计 |

### 功能模块设计

| 序号 | 文档名称 | 文件名 | 路由路径 | 状态 | 说明 |
|------|---------|--------|---------|------|------|
| 02 | 仪表板设计 | [02-仪表板设计.md](./02-仪表板设计.md) | `/dashboard` | ✅ | 系统首页，数据概览和统计图表 |
| 03 | 业务分类设计 | [03-业务分类设计.md](./03-业务分类设计.md) | `/business/*` | ✅ | 业务板块、数据域、业务过程三级分类管理 |
| 04 | 数据源设计 | [04-数据源设计.md](./04-数据源设计.md) | `/datasources`, `/metadata/*` | ✅ | 数据源管理、元数据同步、元数据查询 |
| 05 | 原子指标设计 | [05-原子指标设计.md](./05-原子指标设计.md) | `/metrics/atomic` | ✅ | 原子指标CRUD、状态管理、版本控制 |
| 06 | 派生指标设计 | [06-派生指标设计.md](./06-派生指标设计.md) | `/metrics/derived` | ✅ | 派生指标CRUD、限定条件管理、公式编辑 |

---

## 🗂️ 系统架构

### 技术栈

```
前端框架：React 18 + TypeScript
UI组件库：Ant Design 5.x
路由管理：React Router v6
状态管理：React Context / Redux Toolkit（可选）
数据请求：Axios + React Query
图表库：ECharts / Recharts
代码编辑器：Monaco Editor / CodeMirror
构建工具：Vite / Create React App
```

### 项目结构

```
frontend/
├── public/                     # 静态资源
├── src/
│   ├── api/                   # API接口
│   │   ├── request.ts         # Axios配置
│   │   ├── business.ts        # 业务分类API
│   │   ├── datasource.ts      # 数据源API
│   │   ├── metadata.ts        # 元数据API
│   │   ├── atomicMetric.ts    # 原子指标API
│   │   └── derivedMetric.ts   # 派生指标API
│   ├── assets/                # 静态资源（图片、字体等）
│   ├── components/            # 通用组件
│   │   ├── Layout/            # 布局组件
│   │   │   ├── Header.tsx
│   │   │   ├── Sidebar.tsx
│   │   │   ├── Breadcrumb.tsx
│   │   │   └── MainLayout.tsx
│   │   ├── PageHeader.tsx     # 页面头部组件
│   │   ├── CodeEditor.tsx     # 代码编辑器组件
│   │   └── QualifierEditor.tsx # 限定条件编辑器
│   ├── pages/                 # 页面组件
│   │   ├── Dashboard/         # 仪表板
│   │   ├── Business/          # 业务分类
│   │   │   ├── SectorList.tsx
│   │   │   ├── DomainList.tsx
│   │   │   └── ProcessList.tsx
│   │   ├── DataSource/        # 数据源管理
│   │   │   ├── DataSourceList.tsx
│   │   │   ├── MetadataSync.tsx
│   │   │   └── MetadataQuery.tsx
│   │   └── Metrics/           # 指标管理
│   │       ├── Atomic/        # 原子指标
│   │       │   ├── AtomicMetricList.tsx
│   │       │   ├── AtomicMetricForm.tsx
│   │       │   └── AtomicMetricDetail.tsx
│   │       └── Derived/       # 派生指标
│   │           ├── DerivedMetricList.tsx
│   │           ├── DerivedMetricForm.tsx
│   │           └── DerivedMetricDetail.tsx
│   ├── routes/                # 路由配置
│   │   └── index.tsx
│   ├── styles/                # 全局样式
│   │   ├── variables.css      # CSS变量
│   │   └── global.css         # 全局样式
│   ├── types/                 # TypeScript类型定义
│   │   ├── business.ts
│   │   ├── datasource.ts
│   │   ├── metadata.ts
│   │   ├── atomicMetric.ts
│   │   └── derivedMetric.ts
│   ├── utils/                 # 工具函数
│   │   ├── request.ts         # HTTP请求封装
│   │   └── common.ts          # 通用工具函数
│   ├── App.tsx                # 根组件
│   ├── main.tsx               # 入口文件
│   └── vite-env.d.ts          # Vite类型声明
├── .env                       # 环境变量
├── .env.development           # 开发环境变量
├── .env.production            # 生产环境变量
├── .gitignore
├── package.json
├── tsconfig.json              # TypeScript配置
├── vite.config.ts             # Vite配置
└── README.md
```

---

## 🎨 设计规范速查

### 色彩系统

| 用途 | 色值 | 说明 |
|------|------|------|
| 主色（Primary） | #1890ff | 主要操作按钮、重要链接 |
| 成功（Success） | #52c41a | 成功状态、完成操作 |
| 警告（Warning） | #faad14 | 警告提示、待审核状态 |
| 错误（Error） | #ff4d4f | 错误提示、失败状态、危险操作 |
| 信息（Info） | #1890ff | 信息提示、普通通知 |

### 指标状态色

| 状态 | 状态码 | 颜色 | 色值 |
|------|-------|------|------|
| 草稿 | draft | 灰色（Default） | #d9d9d9 |
| 待审核 | pending | 橙色（Warning） | #faad14 |
| 已发布 | published | 绿色（Success） | #52c41a |
| 已下线 | offline | 红色（Error） | #ff4d4f |

### 间距系统

| 间距名称 | 数值 | 用途 |
|---------|------|------|
| xs（超小） | 8px | 图标与文字间距 |
| sm（小） | 12px | 紧凑组件间距 |
| md（中） | 16px | **默认组件间距** |
| lg（大） | 24px | 卡片内边距、区块间距 |
| xl（超大） | 32px | 模块间距、页面内边距 |

### 响应式断点

| 断点名称 | 屏幕宽度 | 设备类型 |
|---------|---------|---------|
| xs | < 576px | 手机（竖屏） |
| sm | ≥ 576px | 手机（横屏） |
| md | ≥ 768px | 平板 |
| lg | ≥ 992px | 桌面（小屏） |
| xl | ≥ 1200px | 桌面（中屏） |
| xxl | ≥ 1600px | 桌面（大屏） |

---

## 📋 路由规划

### 完整路由表

```tsx
const routes = [
  {
    path: '/',
    element: <MainLayout />,
    children: [
      { index: true, element: <Navigate to="/dashboard" replace /> },
      { path: 'dashboard', element: <Dashboard /> },

      // 业务分类
      { path: 'business/sectors', element: <SectorList /> },
      { path: 'business/domains', element: <DomainList /> },
      { path: 'business/processes', element: <ProcessList /> },

      // 数据源管理
      { path: 'datasources', element: <DataSourceList /> },
      { path: 'metadata/sync', element: <MetadataSync /> },
      { path: 'metadata/tables', element: <MetadataQuery /> },

      // 原子指标
      { path: 'metrics/atomic', element: <AtomicMetricList /> },
      { path: 'metrics/atomic/create', element: <AtomicMetricForm /> },
      { path: 'metrics/atomic/:id', element: <AtomicMetricDetail /> },
      { path: 'metrics/atomic/:id/edit', element: <AtomicMetricForm /> },

      // 派生指标
      { path: 'metrics/derived', element: <DerivedMetricList /> },
      { path: 'metrics/derived/create', element: <DerivedMetricForm /> },
      { path: 'metrics/derived/:id', element: <DerivedMetricDetail /> },
      { path: 'metrics/derived/:id/edit', element: <DerivedMetricForm /> },

      // 系统管理
      { path: 'settings', element: <Settings /> },
      { path: 'about', element: <About /> },
    ],
  },
];
```

---

## 🔧 核心功能清单

### 1. 仪表板（Dashboard）

- [x] 统计卡片（总指标数、在用指标数、待审核指标、今日新增）
- [x] 指标分类统计（饼图）
- [x] 指标使用Top10（柱状图）
- [x] 最近创建指标列表
- [x] 快捷操作入口
- [x] 数据自动刷新（5分钟）

### 2. 业务分类管理

#### 业务板块（Business Sector）
- [x] 列表查询、新增、编辑、删除
- [x] 搜索功能
- [x] 查看下级数据域数量

#### 数据域（Data Domain）
- [x] 列表查询、新增、编辑、删除
- [x] 板块级联筛选
- [x] 核心实体管理
- [x] 查看下级业务过程数量

#### 业务过程（Business Process）
- [x] 列表查询、新增、编辑、删除
- [x] 板块→数据域级联筛选
- [x] 事实表、维度表管理
- [x] 分页查询

### 3. 数据源管理

#### 数据源列表
- [x] 数据源CRUD
- [x] 连接测试
- [x] 密码安全存储（前端不明文，后端加密）
- [x] 多数据源类型支持（MySQL、Hive、Doris等）

#### 元数据同步
- [x] 选择数据源
- [x] 同步模式（全量/增量）
- [x] 实时进度展示
- [x] 同步日志查看

#### 元数据查询
- [x] 表列表查询
- [x] 字段详情查看（Drawer）
- [x] 分页查询

### 4. 原子指标管理

- [x] 列表查询、新增、编辑、删除
- [x] 高级筛选（状态、业务过程、数据类型等）
- [x] 状态流转（草稿→待审核→已发布→已下线）
- [x] 批量操作（批量审核、批量发布、批量删除）
- [x] 详情查看（基本信息、被引用情况、版本历史、操作记录）
- [x] 导出Excel

### 5. 派生指标管理

- [x] 列表查询、新增、编辑、删除
- [x] 分步表单（5步）
- [x] 原子指标选择
- [x] 时间周期配置
- [x] 业务限定词管理
- [x] 计算公式编辑
- [x] 状态流转
- [x] 详情查看
- [x] 导出Excel

---

## 🎯 核心交互流程

### 1. 原子指标创建流程

```
用户点击「新增原子指标」
    ↓
进入表单页面
    ↓
填写基本信息（编码、名称、业务过程）
    ↓
选择数据类型、聚合方式
    ↓
填写业务口径、技术口径
    ↓
选择来源表、来源字段
    ↓
填写计算逻辑
    ↓
保存（状态：草稿）
    ↓
提交审核（状态：待审核）
    ↓
审核通过（状态：已发布）
```

### 2. 派生指标创建流程

```
用户点击「新增派生指标」
    ↓
步骤1：填写基本信息
    ↓
步骤2：选择原子指标（可多选）
    ↓
步骤3：配置限定条件
        ├─ 时间周期（必填）
        └─ 业务限定词（可选，可多个）
    ↓
步骤4：编写计算公式
    ↓
步骤5：确认提交
    ↓
保存（状态：草稿）
    ↓
提交审核、发布（同原子指标流程）
```

### 3. 元数据同步流程

```
用户点击「元数据同步」
    ↓
选择数据源
    ↓
选择同步模式（全量/增量）
    ↓
选择数据库（多选）
    ↓
点击「开始同步」
    ↓
实时展示同步进度
    ↓
显示同步日志
    ↓
同步完成
```

---

## 📊 数据流设计

### API调用流程

```
Component → API Service → Axios → Backend
    ↓
Backend Response
    ↓
API Service → Component → UI Update
```

### 状态管理

```
全局状态：
- 用户信息
- 系统配置
- 菜单状态

页面状态：
- 列表数据
- 分页信息
- 筛选条件
- 表单数据
```

---

## ✅ 验收清单

### 整体验收

- [ ] 所有页面响应式布局正常（桌面/平板/手机）
- [ ] 色彩使用符合设计规范
- [ ] 间距统一，遵循8px网格系统
- [ ] 字体大小、粗细、行高符合规范
- [ ] 圆角、阴影统一
- [ ] 图标使用统一（Ant Design Icons）
- [ ] 交互反馈及时（Loading、Message、Modal）
- [ ] 无障碍设计合格（键盘操作、色彩对比度）

### 功能验收

#### 仪表板
- [ ] 统计卡片数据准确
- [ ] 图表渲染正常
- [ ] 最近创建指标列表正常
- [ ] 快捷操作跳转正确

#### 业务分类
- [ ] 三级分类CRUD功能正常
- [ ] 级联关系正确
- [ ] 编码唯一性校验正常
- [ ] 删除前关联检查正常

#### 数据源
- [ ] 数据源CRUD功能正常
- [ ] 密码输入安全
- [ ] 连接测试功能正常
- [ ] 元数据同步进度实时更新
- [ ] 元数据查询功能正常

#### 原子指标
- [ ] 列表展示正常
- [ ] 高级筛选功能正常
- [ ] CRUD功能正常
- [ ] 状态流转正常
- [ ] 批量操作功能正常
- [ ] 详情页展示完整

#### 派生指标
- [ ] 分步表单流程正常
- [ ] 原子指标选择功能正常
- [ ] 限定条件管理正常
- [ ] 计算公式编辑器正常
- [ ] CRUD功能正常
- [ ] 状态流转正常

---

## 🚀 快速开始

### 环境要求

- Node.js >= 16.x
- npm >= 8.x 或 pnpm >= 7.x

### 安装依赖

```bash
cd frontend
npm install
# 或
pnpm install
```

### 开发环境运行

```bash
npm run dev
# 或
pnpm dev
```

### 构建生产版本

```bash
npm run build
# 或
pnpm build
```

### 预览生产版本

```bash
npm run preview
# 或
pnpm preview
```

---

## 📝 开发规范

### 代码风格

- 使用ESLint + Prettier进行代码格式化
- 组件命名采用大驼峰（PascalCase）
- 文件名采用大驼峰
- 变量和函数采用小驼峰（camelCase）
- 常量采用全大写下划线（UPPER_SNAKE_CASE）

### 组件开发规范

```tsx
// 组件文件结构
import React, { useState, useEffect } from 'react';
import { Button } from 'antd';
import type { ComponentProps } from './types';
import './index.css';

// 组件Props接口定义
interface Props {
  title: string;
  onSubmit: (data: any) => void;
}

// 组件实现
const MyComponent: React.FC<Props> = ({ title, onSubmit }) => {
  // Hooks
  const [loading, setLoading] = useState(false);

  // Effects
  useEffect(() => {
    // ...
  }, []);

  // Event Handlers
  const handleSubmit = () => {
    // ...
  };

  // Render
  return (
    <div className="my-component">
      <h1>{title}</h1>
      <Button onClick={handleSubmit}>Submit</Button>
    </div>
  );
};

export default MyComponent;
```

### API调用规范

```typescript
// src/api/example.ts
import request from './request';
import type { ExampleData, PageResult } from '@/types';

export const exampleApi = {
  // 列表查询
  list: (params?: any) => request.get<ExampleData[]>('/api/examples', { params }),

  // 分页查询
  page: (params: any) => request.post<PageResult<ExampleData>>('/api/examples/page', params),

  // 详情查询
  getById: (id: number) => request.get<ExampleData>(`/api/examples/${id}`),

  // 新增
  create: (data: Partial<ExampleData>) => request.post<number>('/api/examples', data),

  // 更新
  update: (id: number, data: Partial<ExampleData>) =>
    request.put<void>(`/api/examples/${id}`, data),

  // 删除
  delete: (id: number) => request.delete<void>(`/api/examples/${id}`),
};
```

---

## 📚 参考资源

- [Ant Design 官方文档](https://ant.design/)
- [React 官方文档](https://react.dev/)
- [TypeScript 官方文档](https://www.typescriptlang.org/)
- [ECharts 官方文档](https://echarts.apache.org/)
- [React Router 官方文档](https://reactrouter.com/)

---

## 📧 联系方式

如有问题或建议，请通过以下方式联系：

- 提交 Issue：[GitHub Issues](https://github.com/yourusername/index-management-system/issues)
- 邮箱：support@example.com

---

## 📄 许可证

本项目采用 MIT 许可证。详见 [LICENSE](../LICENSE) 文件。

---

**最后更新**: 2026-01-18
**文档版本**: v1.0.0
**维护者**: Claude AI
