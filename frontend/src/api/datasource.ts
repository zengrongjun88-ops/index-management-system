import request from '@/utils/request';
import type { DataSource, MetadataTable, MetadataField, MetadataSyncRequest } from '@/types/datasource';
import type { PageParams, PageResult } from '@/types/common';

// ========== 数据源 API ==========

/**
 * 分页查询数据源
 */
export function getDataSourcePage(params: PageParams): Promise<PageResult<DataSource>> {
  return request.post('/datasources/page', params);
}

/**
 * 查询所有数据源
 */
export function getDataSourceList(): Promise<DataSource[]> {
  return request.get('/datasources');
}

/**
 * 根据ID查询数据源
 */
export function getDataSourceById(id: number): Promise<DataSource> {
  return request.get(`/datasources/${id}`);
}

/**
 * 新增数据源
 */
export function createDataSource(data: DataSource): Promise<number> {
  return request.post('/datasources', data);
}

/**
 * 更新数据源
 */
export function updateDataSource(id: number, data: DataSource): Promise<void> {
  return request.put(`/datasources/${id}`, data);
}

/**
 * 删除数据源
 */
export function deleteDataSource(id: number): Promise<void> {
  return request.delete(`/datasources/${id}`);
}

/**
 * 测试数据源连接
 */
export function testConnection(id: number): Promise<{ success: boolean; message: string }> {
  return request.post(`/datasources/${id}/test-connection`);
}

// ========== 元数据 API ==========

/**
 * 同步元数据
 */
export function syncMetadata(data: MetadataSyncRequest): Promise<void> {
  return request.post(`/metadata/sync/${data.sourceId}`, data);
}

/**
 * 分页查询元数据表
 */
export function getMetadataTablePage(params: PageParams): Promise<PageResult<MetadataTable>> {
  return request.post('/metadata/tables/page', params);
}

/**
 * 查询表的字段列表
 */
export function getTableFields(tableId: number): Promise<MetadataField[]> {
  return request.get(`/metadata/tables/${tableId}/fields`);
}
