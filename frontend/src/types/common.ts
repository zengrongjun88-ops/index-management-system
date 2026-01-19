// 通用类型定义

/**
 * API响应通用结构
 */
export interface ApiResponse<T = any> {
  code: number;
  message: string;
  data: T;
  timestamp?: number;
}

/**
 * 分页请求参数
 */
export interface PageParams {
  pageNum: number;
  pageSize: number;
  [key: string]: any;
}

/**
 * 分页响应结果
 */
export interface PageResult<T> {
  list: T[];
  total: number;
  pageNum: number;
  pageSize: number;
  pages: number;
}

/**
 * 状态枚举
 */
export type MetricStatus = 'draft' | 'pending' | 'published' | 'offline';

/**
 * 数据类型枚举
 */
export type DataType = 'BIGINT' | 'DECIMAL' | 'VARCHAR' | 'DATE' | 'DATETIME';

/**
 * 聚合类型枚举
 */
export type AggregationType = 'SUM' | 'COUNT' | 'AVG' | 'MAX' | 'MIN' | 'COUNT_DISTINCT';

/**
 * 数据源类型枚举
 */
export type DataSourceType = 'MySQL' | 'Hive' | 'Doris' | 'PostgreSQL' | 'ClickHouse';

/**
 * 环境类型
 */
export type EnvironmentType = 'dev' | 'test' | 'prod';
