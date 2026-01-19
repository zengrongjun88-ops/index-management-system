import type { DataSourceType, EnvironmentType } from './common';

/**
 * 数据源
 */
export interface DataSource {
  id?: number;
  sourceCode: string;
  sourceName: string;
  sourceType: DataSourceType;
  connectionUrl: string;
  username: string;
  password?: string;
  databaseName?: string;
  environment: EnvironmentType;
  description?: string;
  responsiblePerson: string;
  remark?: string;
  createTime?: string;
  updateTime?: string;
}

/**
 * 元数据表
 */
export interface MetadataTable {
  id?: number;
  sourceId: number;
  tableName: string;
  tableComment?: string;
  databaseName?: string;
  tableType?: string;
  createTime?: string;
  updateTime?: string;
  // 关联数据
  sourceName?: string;
}

/**
 * 元数据字段
 */
export interface MetadataField {
  id?: number;
  tableId: number;
  fieldName: string;
  fieldType: string;
  fieldComment?: string;
  isNullable?: boolean;
  isPrimaryKey?: boolean;
  defaultValue?: string;
  createTime?: string;
  // 关联数据
  tableName?: string;
}

/**
 * 元数据同步请求
 */
export interface MetadataSyncRequest {
  sourceId: number;
  databases?: string[];
  syncMode?: 'full' | 'incremental';
}
