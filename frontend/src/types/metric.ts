import type { MetricStatus, DataType, AggregationType } from './common';

/**
 * 原子指标
 */
export interface AtomicMetric {
  id?: number;
  metricCode: string;
  metricName: string;
  businessProcessId: number;
  dataType: DataType;
  dataLength?: number;
  dataPrecision?: number;
  aggregationType: AggregationType;
  businessCaliber: string;
  technicalCaliber?: string;
  calculationLogic: string;
  sourceTable: string;
  sourceField: string;
  filterCondition?: string;
  responsiblePerson: string;
  unit?: string;
  status: MetricStatus;
  remark?: string;
  createTime?: string;
  updateTime?: string;
  // 关联数据
  businessProcessName?: string;
}

/**
 * 派生指标
 */
export interface DerivedMetric {
  id?: number;
  metricCode: string;
  metricName: string;
  businessProcessId: number;
  atomicMetricIds: number[];
  timePeriod: TimePeriod;
  qualifiers: Qualifier[];
  calculationFormula: string;
  businessCaliber: string;
  technicalCaliber?: string;
  responsiblePerson: string;
  status: MetricStatus;
  remark?: string;
  createTime?: string;
  updateTime?: string;
  // 关联数据
  businessProcessName?: string;
  atomicMetrics?: AtomicMetric[];
}

/**
 * 时间周期
 */
export interface TimePeriod {
  type: 'LAST_N_DAYS' | 'THIS_WEEK' | 'THIS_MONTH' | 'THIS_QUARTER' | 'THIS_YEAR' | 'CUSTOM';
  value?: number;
  startDate?: string;
  endDate?: string;
}

/**
 * 限定条件
 */
export interface Qualifier {
  id?: number;
  qualifierType: 'DIMENSION' | 'CONDITION';
  qualifierName: string;
  qualifierValue: string;
  filterCondition: string;
  remark?: string;
}
