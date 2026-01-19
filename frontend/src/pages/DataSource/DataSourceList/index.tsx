import React, { useState, useEffect } from 'react';
import { Table, Button, Space, Modal, Form, Input, Select, message, Popconfirm, Tag } from 'antd';
import { PlusOutlined, EditOutlined, DeleteOutlined, ApiOutlined } from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';
import type { DataSource } from '@/types/datasource';
import type { PageParams } from '@/types/common';
import {
  getDataSourcePage,
  createDataSource,
  updateDataSource,
  deleteDataSource,
  testConnection
} from '@/api/datasource';

const DataSourceListPage: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [dataSource, setDataSource] = useState<DataSource[]>([]);
  const [total, setTotal] = useState(0);
  const [pageParams, setPageParams] = useState<PageParams>({
    pageNum: 1,
    pageSize: 10,
  });
  const [modalVisible, setModalVisible] = useState(false);
  const [editingRecord, setEditingRecord] = useState<DataSource | null>(null);
  const [form] = Form.useForm();

  useEffect(() => {
    fetchData();
  }, [pageParams]);

  const fetchData = async () => {
    setLoading(true);
    try {
      const result = await getDataSourcePage(pageParams);
      setDataSource(result.list);
      setTotal(result.total);
    } catch (error) {
      console.error('获取数据源列表失败:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleAdd = () => {
    setEditingRecord(null);
    form.resetFields();
    setModalVisible(true);
  };

  const handleEdit = (record: DataSource) => {
    setEditingRecord(record);
    form.setFieldsValue(record);
    setModalVisible(true);
  };

  const handleDelete = async (id: number) => {
    try {
      await deleteDataSource(id);
      message.success('删除成功');
      fetchData();
    } catch (error) {
      console.error('删除失败:', error);
    }
  };

  const handleTestConnection = async (id: number) => {
    try {
      const result = await testConnection(id);
      if (result.success) {
        message.success('连接测试成功');
      } else {
        message.error(`连接测试失败: ${result.message}`);
      }
    } catch (error) {
      console.error('连接测试失败:', error);
    }
  };

  const handleOk = async () => {
    try {
      const values = await form.validateFields();
      if (editingRecord) {
        await updateDataSource(editingRecord.id!, values);
        message.success('更新成功');
      } else {
        await createDataSource(values);
        message.success('创建成功');
      }
      setModalVisible(false);
      fetchData();
    } catch (error) {
      console.error('操作失败:', error);
    }
  };

  const columns: ColumnsType<DataSource> = [
    {
      title: '数据源编码',
      dataIndex: 'sourceCode',
      key: 'sourceCode',
      width: 150,
    },
    {
      title: '数据源名称',
      dataIndex: 'sourceName',
      key: 'sourceName',
      width: 200,
    },
    {
      title: '类型',
      dataIndex: 'sourceType',
      key: 'sourceType',
      width: 120,
      render: (type) => {
        const colorMap: Record<string, string> = {
          MySQL: 'blue',
          PostgreSQL: 'cyan',
          Oracle: 'orange',
          Hive: 'green',
          ClickHouse: 'purple',
        };
        return <Tag color={colorMap[type] || 'default'}>{type}</Tag>;
      },
    },
    {
      title: '环境',
      dataIndex: 'environment',
      key: 'environment',
      width: 100,
      render: (env) => {
        const colorMap: Record<string, string> = {
          DEV: 'blue',
          TEST: 'orange',
          PROD: 'red',
        };
        return <Tag color={colorMap[env]}>{env}</Tag>;
      },
    },
    {
      title: '连接地址',
      dataIndex: 'connectionUrl',
      key: 'connectionUrl',
      ellipsis: true,
    },
    {
      title: '负责人',
      dataIndex: 'responsiblePerson',
      key: 'responsiblePerson',
      width: 120,
    },
    {
      title: '操作',
      key: 'action',
      width: 220,
      fixed: 'right',
      render: (_, record) => (
        <Space size="small">
          <Button
            type="link"
            size="small"
            icon={<ApiOutlined />}
            onClick={() => handleTestConnection(record.id!)}
          >
            测试
          </Button>
          <Button
            type="link"
            size="small"
            icon={<EditOutlined />}
            onClick={() => handleEdit(record)}
          >
            编辑
          </Button>
          <Popconfirm
            title="确定删除吗？"
            onConfirm={() => handleDelete(record.id!)}
            okText="确定"
            cancelText="取消"
          >
            <Button type="link" size="small" danger icon={<DeleteOutlined />}>
              删除
            </Button>
          </Popconfirm>
        </Space>
      ),
    },
  ];

  return (
    <div className="page-container">
      <div className="page-header">
        <h2>数据源管理</h2>
      </div>

      <div className="table-operations">
        <Button type="primary" icon={<PlusOutlined />} onClick={handleAdd}>
          新增数据源
        </Button>
      </div>

      <Table
        columns={columns}
        dataSource={dataSource}
        rowKey="id"
        loading={loading}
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

      <Modal
        title={editingRecord ? '编辑数据源' : '新增数据源'}
        open={modalVisible}
        onOk={handleOk}
        onCancel={() => setModalVisible(false)}
        width={700}
      >
        <Form form={form} layout="vertical">
          <Form.Item
            name="sourceCode"
            label="数据源编码"
            rules={[{ required: true, message: '请输入数据源编码' }]}
          >
            <Input placeholder="请输入数据源编码" />
          </Form.Item>
          <Form.Item
            name="sourceName"
            label="数据源名称"
            rules={[{ required: true, message: '请输入数据源名称' }]}
          >
            <Input placeholder="请输入数据源名称" />
          </Form.Item>
          <Form.Item
            name="sourceType"
            label="数据源类型"
            rules={[{ required: true, message: '请选择数据源类型' }]}
          >
            <Select placeholder="请选择数据源类型">
              <Select.Option value="MySQL">MySQL</Select.Option>
              <Select.Option value="PostgreSQL">PostgreSQL</Select.Option>
              <Select.Option value="Oracle">Oracle</Select.Option>
              <Select.Option value="Hive">Hive</Select.Option>
              <Select.Option value="ClickHouse">ClickHouse</Select.Option>
            </Select>
          </Form.Item>
          <Form.Item
            name="environment"
            label="环境"
            rules={[{ required: true, message: '请选择环境' }]}
          >
            <Select placeholder="请选择环境">
              <Select.Option value="DEV">开发环境</Select.Option>
              <Select.Option value="TEST">测试环境</Select.Option>
              <Select.Option value="PROD">生产环境</Select.Option>
            </Select>
          </Form.Item>
          <Form.Item
            name="connectionUrl"
            label="连接地址"
            rules={[{ required: true, message: '请输入连接地址' }]}
          >
            <Input placeholder="jdbc:mysql://localhost:3306/dbname" />
          </Form.Item>
          <Form.Item
            name="username"
            label="用户名"
            rules={[{ required: true, message: '请输入用户名' }]}
          >
            <Input placeholder="请输入用户名" />
          </Form.Item>
          <Form.Item name="password" label="密码">
            <Input.Password placeholder="请输入密码" />
          </Form.Item>
          <Form.Item name="databaseName" label="数据库名">
            <Input placeholder="请输入数据库名" />
          </Form.Item>
          <Form.Item name="description" label="描述">
            <Input.TextArea rows={2} placeholder="请输入描述" />
          </Form.Item>
          <Form.Item
            name="responsiblePerson"
            label="负责人"
            rules={[{ required: true, message: '请输入负责人' }]}
          >
            <Input placeholder="请输入负责人" />
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
};

export default DataSourceListPage;
