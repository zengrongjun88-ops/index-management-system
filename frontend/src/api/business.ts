import request from '@/utils/request';
import type { BusinessSector, DataDomain, BusinessProcess } from '@/types/business';
import type { PageParams, PageResult } from '@/types/common';

// ========== 业务板块 API ==========

/**
 * 查询业务板块列表
 */
export function getSectorList(): Promise<BusinessSector[]> {
  return request.get('/business/sectors');
}

/**
 * 根据ID查询业务板块
 */
export function getSectorById(id: number): Promise<BusinessSector> {
  return request.get(`/business/sectors/${id}`);
}

/**
 * 新增业务板块
 */
export function createSector(data: BusinessSector): Promise<number> {
  return request.post('/business/sectors', data);
}

/**
 * 更新业务板块
 */
export function updateSector(id: number, data: BusinessSector): Promise<void> {
  return request.put(`/business/sectors/${id}`, data);
}

/**
 * 删除业务板块
 */
export function deleteSector(id: number): Promise<void> {
  return request.delete(`/business/sectors/${id}`);
}

// ========== 数据域 API ==========

/**
 * 查询数据域列表
 */
export function getDomainList(sectorId?: number): Promise<DataDomain[]> {
  return request.get('/business/domains', { params: { sectorId } });
}

/**
 * 根据ID查询数据域
 */
export function getDomainById(id: number): Promise<DataDomain> {
  return request.get(`/business/domains/${id}`);
}

/**
 * 新增数据域
 */
export function createDomain(data: DataDomain): Promise<number> {
  return request.post('/business/domains', data);
}

/**
 * 更新数据域
 */
export function updateDomain(id: number, data: DataDomain): Promise<void> {
  return request.put(`/business/domains/${id}`, data);
}

/**
 * 删除数据域
 */
export function deleteDomain(id: number): Promise<void> {
  return request.delete(`/business/domains/${id}`);
}

// ========== 业务过程 API ==========

/**
 * 分页查询业务过程
 */
export function getProcessPage(params: PageParams): Promise<PageResult<BusinessProcess>> {
  return request.post('/business/processes/page', params);
}

/**
 * 根据ID查询业务过程
 */
export function getProcessById(id: number): Promise<BusinessProcess> {
  return request.get(`/business/processes/${id}`);
}

/**
 * 新增业务过程
 */
export function createProcess(data: BusinessProcess): Promise<number> {
  return request.post('/business/processes', data);
}

/**
 * 更新业务过程
 */
export function updateProcess(id: number, data: BusinessProcess): Promise<void> {
  return request.put(`/business/processes/${id}`, data);
}

/**
 * 删除业务过程
 */
export function deleteProcess(id: number): Promise<void> {
  return request.delete(`/business/processes/${id}`);
}
