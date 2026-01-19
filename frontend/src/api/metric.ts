import request from '@/utils/request';
import type { AtomicMetric, DerivedMetric } from '@/types/metric';
import type { PageParams, PageResult } from '@/types/common';

// ========== 原子指标 API ==========

/**
 * 分页查询原子指标
 */
export function getAtomicMetricPage(params: PageParams): Promise<PageResult<AtomicMetric>> {
  return request.post('/metrics/atomic/page', params);
}

/**
 * 根据ID查询原子指标
 */
export function getAtomicMetricById(id: number): Promise<AtomicMetric> {
  return request.get(`/metrics/atomic/${id}`);
}

/**
 * 新增原子指标
 */
export function createAtomicMetric(data: AtomicMetric): Promise<number> {
  return request.post('/metrics/atomic', data);
}

/**
 * 更新原子指标
 */
export function updateAtomicMetric(id: number, data: AtomicMetric): Promise<void> {
  return request.put(`/metrics/atomic/${id}`, data);
}

/**
 * 删除原子指标
 */
export function deleteAtomicMetric(id: number): Promise<void> {
  return request.delete(`/metrics/atomic/${id}`);
}

/**
 * 提交审核
 */
export function submitReviewAtomicMetric(id: number): Promise<void> {
  return request.post(`/metrics/atomic/${id}/submit-review`);
}

/**
 * 审核通过
 */
export function approveAtomicMetric(id: number, remark?: string): Promise<void> {
  return request.post(`/metrics/atomic/${id}/approve`, { remark });
}

/**
 * 审核驳回
 */
export function rejectAtomicMetric(id: number, remark: string): Promise<void> {
  return request.post(`/metrics/atomic/${id}/reject`, { remark });
}

/**
 * 发布
 */
export function publishAtomicMetric(id: number): Promise<void> {
  return request.post(`/metrics/atomic/${id}/publish`);
}

/**
 * 下线
 */
export function offlineAtomicMetric(id: number, reason?: string): Promise<void> {
  return request.post(`/metrics/atomic/${id}/offline`, { reason });
}

// ========== 派生指标 API ==========

/**
 * 分页查询派生指标
 */
export function getDerivedMetricPage(params: PageParams): Promise<PageResult<DerivedMetric>> {
  return request.post('/metrics/derived/page', params);
}

/**
 * 根据ID查询派生指标
 */
export function getDerivedMetricById(id: number): Promise<DerivedMetric> {
  return request.get(`/metrics/derived/${id}`);
}

/**
 * 新增派生指标
 */
export function createDerivedMetric(data: DerivedMetric): Promise<number> {
  return request.post('/metrics/derived', data);
}

/**
 * 更新派生指标
 */
export function updateDerivedMetric(id: number, data: DerivedMetric): Promise<void> {
  return request.put(`/metrics/derived/${id}`, data);
}

/**
 * 删除派生指标
 */
export function deleteDerivedMetric(id: number): Promise<void> {
  return request.delete(`/metrics/derived/${id}`);
}

/**
 * 状态流转（同原子指标）
 */
export function submitReviewDerivedMetric(id: number): Promise<void> {
  return request.post(`/metrics/derived/${id}/submit-review`);
}

export function approveDerivedMetric(id: number, remark?: string): Promise<void> {
  return request.post(`/metrics/derived/${id}/approve`, { remark });
}

export function rejectDerivedMetric(id: number, remark: string): Promise<void> {
  return request.post(`/metrics/derived/${id}/reject`, { remark });
}

export function publishDerivedMetric(id: number): Promise<void> {
  return request.post(`/metrics/derived/${id}/publish`);
}

export function offlineDerivedMetric(id: number, reason?: string): Promise<void> {
  return request.post(`/metrics/derived/${id}/offline`, { reason });
}
