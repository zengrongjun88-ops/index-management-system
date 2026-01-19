import React, { useState, useEffect } from 'react';
import { Table, Button, Space, Modal, Form, Input, Select, message, Popconfirm } from 'antd';
import { PlusOutlined, EditOutlined, DeleteOutlined } from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';
import type { DataDomain } from '@/types/business';
import { getDomainList, createDomain, updateDomain, deleteDomain } from '@/api/business';
import { getSectorList } from '@/api/business';

const DataDomainPage: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [dataSource, setDataSource] = useState<DataDomain[]>([]);
  const [sectorList, setSectorList] = useState<any[]>([]);
  const [modalVisible, setModalVisible] = useState(false);
  const [editingRecord, setEditingRecord] = useState<DataDomain | null>(null);
  const [form] = Form.useForm();

  useEffect(() => {
    fetchData();
    fetchSectors();
  }, []);

  const fetchData = async () => {
    setLoading(true);
    try {
      const data = await getDomainList();
      setDataSource(data);
    } catch (error) {
      console.error('获取数据域列表失败:', error);
    } finally {
      setLoading(false);
    }
  };

  const fetchSectors = async () => {
    try {
      const data = await getSectorList();
      setSectorList(data);
    } catch (error) {
      console.error('获取业务板块列表失败:', error);
    }
  };

  const handleAdd = () => {
    setEditingRecord(null);
    form.resetFields();
    setModalVisible(true);
  };

  const handleEdit = (record: DataDomain) => {
    setEditingRecord(record);
    form.setFieldsValue(record);
    setModalVisible(true);
  };

  const handleDelete = async (id: number) => {
    try {
      await deleteDomain(id);
      message.success('删除成功');
      fetchData();
    } catch (error) {
      console.error('删除失败:', error);
    }
  };

  const handleOk = async () => {
    try {
      const values = await form.validateFields();
      if (editingRecord) {
        await updateDomain(editingRecord.id!, values);
        message.success('更新成功');
      } else {
        await createDomain(values);
        message.success('创建成功');
      }
      setModalVisible(false);
      fetchData();
    } catch (error) {
      console.error('操作失败:', error);
    }
  };

  const columns: ColumnsType<DataDomain> = [
    {
      title: '数据域编码',
      dataIndex: 'domainCode',
      key: 'domainCode',
      width: 150,
    },
    {
      title: '数据域名称',
      dataIndex: 'domainName',
      key: 'domainName',
      width: 200,
    },
    {
      title: '所属板块',
      dataIndex: 'sectorName',
      key: 'sectorName',
      width: 150,
    },
    {
      title: '描述',
      dataIndex: 'description',
      key: 'description',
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
      width: 150,
      fixed: 'right',
      render: (_, record) => (
        <Space size="small">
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
        <h2>数据域管理</h2>
      </div>

      <div className="table-operations">
        <Button type="primary" icon={<PlusOutlined />} onClick={handleAdd}>
          新增数据域
        </Button>
      </div>

      <Table
        columns={columns}
        dataSource={dataSource}
        rowKey="id"
        loading={loading}
        pagination={{
          showSizeChanger: true,
          showQuickJumper: true,
          showTotal: (total) => `共 ${total} 条`,
        }}
      />

      <Modal
        title={editingRecord ? '编辑数据域' : '新增数据域'}
        open={modalVisible}
        onOk={handleOk}
        onCancel={() => setModalVisible(false)}
        width={600}
      >
        <Form form={form} layout="vertical">
          <Form.Item
            name="sectorId"
            label="所属板块"
            rules={[{ required: true, message: '请选择所属板块' }]}
          >
            <Select placeholder="请选择所属板块">
              {sectorList.map((item) => (
                <Select.Option key={item.id} value={item.id}>
                  {item.sectorName}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>
          <Form.Item
            name="domainCode"
            label="数据域编码"
            rules={[{ required: true, message: '请输入数据域编码' }]}
          >
            <Input placeholder="请输入数据域编码" />
          </Form.Item>
          <Form.Item
            name="domainName"
            label="数据域名称"
            rules={[{ required: true, message: '请输入数据域名称' }]}
          >
            <Input placeholder="请输入数据域名称" />
          </Form.Item>
          <Form.Item name="description" label="描述">
            <Input.TextArea rows={3} placeholder="请输入描述" />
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

export default DataDomainPage;
