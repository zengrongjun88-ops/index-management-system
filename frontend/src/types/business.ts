/**
 * 业务板块
 */
export interface BusinessSector {
  id?: number;
  sectorCode: string;
  sectorName: string;
  description?: string;
  responsibleDept?: string;
  responsiblePerson: string;
  sortOrder?: number;
  createTime?: string;
  updateTime?: string;
}

/**
 * 数据域
 */
export interface DataDomain {
  id?: number;
  sectorId: number;
  domainCode: string;
  domainName: string;
  description?: string;
  coreEntities?: string[];
  dataSources?: string[];
  responsiblePerson: string;
  sortOrder?: number;
  createTime?: string;
  updateTime?: string;
  // 关联数据
  sectorName?: string;
}

/**
 * 业务过程
 */
export interface BusinessProcess {
  id?: number;
  domainId: number;
  processCode: string;
  processName: string;
  description: string;
  businessRules?: string;
  triggerCondition?: string;
  factTables?: string[];
  dimensionTables?: string[];
  coreMetrics?: string[];
  responsiblePerson: string;
  sortOrder?: number;
  createTime?: string;
  updateTime?: string;
  // 关联数据
  domainName?: string;
  sectorName?: string;
}
