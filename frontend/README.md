# Index Management System - Frontend

大数据指标管理系统前端应用

## 技术栈

- **React 19.2.0** - 前端框架
- **TypeScript 5.9.3** - 类型系统
- **Vite 7.2.4** - 构建工具
- **Ant Design 5.29.3** - UI组件库
- **React Router 6.30.3** - 路由管理
- **Axios 1.13.2** - HTTP请求
- **ECharts 6.0.0** - 图表库

## 快速开始

### 安装依赖
```bash
npm install
```

### 开发环境运行
```bash
npm run dev
```
访问: http://localhost:5173/

### 生产构建
```bash
npm run build
```

### 预览构建结果
```bash
npm run preview
```

## 项目结构

```
frontend/
├── src/
│   ├── api/              # API接口
│   ├── components/       # 通用组件
│   │   └── Layout/       # 布局组件
│   ├── pages/            # 页面组件
│   │   ├── Dashboard/    # 仪表板
│   │   ├── Business/     # 业务分类管理
│   │   ├── DataSource/   # 数据源管理
│   │   └── Metrics/      # 指标管理
│   ├── routes/           # 路由配置
│   ├── styles/           # 全局样式
│   ├── types/            # TypeScript类型
│   └── utils/            # 工具函数
├── .env.development      # 开发环境配置
├── .env.production       # 生产环境配置
├── package.json
└── vite.config.ts
```

## 核心功能

### 1. 仪表板
- 系统概览
- 统计卡片
- 图表展示

### 2. 业务分类管理
- 业务板块管理
- 数据域管理
- 业务过程管理

### 3. 数据源管理
- 数据源CRUD
- 连接测试
- 元数据同步
- 元数据查询

### 4. 指标管理
- 原子指标管理
  - 完整CRUD
  - 状态流转(草稿→待审核→已发布→已下线)
- 派生指标管理
  - 关联原子指标
  - 时间周期配置
  - 限定条件编辑
  - 计算公式定义

## 环境配置

### 开发环境 (.env.development)
```env
VITE_API_BASE_URL=/api
```

### 生产环境 (.env.production)
```env
VITE_API_BASE_URL=http://your-api-domain.com/api
```

## API代理

开发环境下,Vite会自动将`/api`请求代理到`http://localhost:8080`

配置见 `vite.config.ts`:
```typescript
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true,
    },
  },
}
```

## 代码规范

### ESLint
```bash
npm run lint
```

## 浏览器支持

- Chrome (推荐)
- Edge
- Firefox
- Safari

## 相关文档

- [前端构建总结](../claude/FRONTEND_BUILD_SUMMARY.md)
- [前端实施计划](../claude/FRONTEND_IMPLEMENTATION_PLAN.md)
- [项目架构设计](../claude/Architecture.MD)

## 常见问题

### 1. 端口被占用
修改 `vite.config.ts` 中的 `server.port` 配置

### 2. API请求失败
检查后端服务是否启动在 `http://localhost:8080`

### 3. 样式不生效
确保已安装Less: `npm install less -D`

## License

MIT

