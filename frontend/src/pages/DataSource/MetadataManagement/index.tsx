import React, { useState, useEffect } from 'react';
import { Table, Button, Card, Form, Select, message, Tag } from 'antd';
import { SyncOutlined, DatabaseOutlined } from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';
import type { MetadataTable, MetadataField } from '@/types/datasource';
import type { PageParams } from '@/types/common';
import {
  getDataSourceList,
  getMetadataTablePage,
  getTableFields,
  syncMetadata
} from '@/api/datasource';

const MetadataManagementPage: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [dataSourceList, setDataSourceList] = useState<any[]>([]);
  const [selectedSourceId, setSelectedSourceId] = useState<number>();
  const [tableData, setTableData] = useState<MetadataTable[]>([]);
  const [total, setTotal] = useState(0);
  const [pageParams, setPageParams] = useState<PageParams>({
    pageNum: 1,
    pageSize: 10,
  });
  const [expandedRowKeys, setExpandedRowKeys] = useState<number[]>([]);
  const [fieldsData, setFieldsData] = useState<Record<number, MetadataField[]>>({});

  useEffect(() => {
    fetchDataSources();
  }, []);

  useEffect(() => {
    if (selectedSourceId) {
      fetchTableData();
    }
  }, [selectedSourceId, pageParams]);

  const fetchDataSources = async () => {
    try {
      const data = await getDataSourceList();
      setDataSourceList(data);
      if (data.length > 0) {
        setSelectedSourceId(data[0].id);
      }
    } catch (error) {
      console.error('获取数据源列表失败:', error);
    }
  };

  const fetchTableData = async () => {
    setLoading(true);
    try {
      const result = await getMetadataTablePage({
        ...pageParams,
        sourceId: selectedSourceId,
      });
      setTableData(result.list);
      setTotal(result.total);
    } catch (error) {
      console.error('获取元数据表列表失败:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleSync = async () => {
    if (!selectedSourceId) {
      message.warning('请先选择数据源');
      return;
    }
    try {
      await syncMetadata({ sourceId: selectedSourceId });
      message.success('元数据同步成功');
      fetchTableData();
    } catch (error) {
      console.error('元数据同步失败:', error);
    }
  };

  const handleExpand = async (expanded: boolean, record: MetadataTable) => {
    if (expanded && !fieldsData[record.id!]) {
      try {
        const fields = await getTableFields(record.id!);
        setFieldsData((prev) => ({ ...prev, [record.id!]: fields }));
      } catch (error) {
        console.error('获取字段列表失败:', error);
      }
    }
    setExpandedRowKeys(expanded ? [record.id!] : []);
  };

  const fieldColumns: ColumnsType<MetadataField> = [
    {
      title: '字段名',
      dataIndex: 'fieldName',
      key: 'fieldName',
    },
    {
      title: '字段类型',
      dataIndex: 'fieldType',
      key: 'fieldType',
    },
    {
      title: '字段注释',
      dataIndex: 'fieldComment',
      key: 'fieldComment',
    },
    {
      title: '是否主键',
      dataIndex: 'isPrimaryKey',
      key: 'isPrimaryKey',
      render: (val) => (val ? <Tag color="blue">是</Tag> : <Tag>否</Tag>),
    },
    {
      title: '是否可空',
      dataIndex: 'isNullable',
      key: 'isNullable',
      render: (val) => (val ? <Tag>是</Tag> : <Tag color="orange">否</Tag>),
    },
  ];

  const tableColumns: ColumnsType<MetadataTable> = [
    {
      title: '表名',
      dataIndex: 'tableName',
      key: 'tableName',
      width: 250,
    },
    {
      title: '表注释',
      dataIndex: 'tableComment',
      key: 'tableComment',
      ellipsis: true,
    },
    {
      title: '数据库',
      dataIndex: 'databaseName',
      key: 'databaseName',
      width: 150,
    },
    {
      title: '表类型',
      dataIndex: 'tableType',
      key: 'tableType',
      width: 120,
      render: (type) => <Tag>{type || 'TABLE'}</Tag>,
    },
    {
      title: '更新时间',
      dataIndex: 'updateTime',
      key: 'updateTime',
      width: 180,
    },
  ];

  const expandedRowRender = (record: MetadataTable) => {
    const fields = fieldsData[record.id!] || [];
    return (
      <Table
        columns={fieldColumns}
        dataSource={fields}
        rowKey="id"
        pagination={false}
        size="small"
      />
    );
  };

  return (
    <div className="page-container">
      <div className="page-header">
        <h2>元数据管理</h2>
      </div>

      <Card style={{ marginBottom: 16 }}>
        <Form layout="inline">
          <Form.Item label="数据源">
            <Select
              style={{ width: 300 }}
              value={selectedSourceId}
              onChange={setSelectedSourceId}
              placeholder="请选择数据源"
            >
              {dataSourceList.map((item) => (
                <Select.Option key={item.id} value={item.id}>
                  <DatabaseOutlined /> {item.sourceName}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>
          <Form.Item>
            <Button
              type="primary"
              icon={<SyncOutlined />}
              onClick={handleSync}
              disabled={!selectedSourceId}
            >
              同步元数据
            </Button>
          </Form.Item>
        </Form>
      </Card>

      <Table
        columns={tableColumns}
        dataSource={tableData}
        rowKey="id"
        loading={loading}
        expandable={{
          expandedRowRender,
          expandedRowKeys,
          onExpand: handleExpand,
        }}
        pagination={{
          current: pageParams.pageNum,
          pageSize: pageParams.pageSize,
          total,
          showSizeChanger: true,
          showQuickJumper: true,
          showTotal: (total) => `共 ${total} 条`,
          onChange: (page, pageSize) => {
            setPageParams({ pageNum: page, pageSize });
          },
        }}
      />
    </div>
  );
};

export default MetadataManagementPage;
