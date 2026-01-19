import React, { useState, useEffect } from 'react';
import { Table, Button, Space, Modal, Form, Input, Select, message, Popconfirm } from 'antd';
import { PlusOutlined, EditOutlined, DeleteOutlined } from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';
import type { BusinessProcess } from '@/types/business';
import { getProcessPage, createProcess, updateProcess, deleteProcess } from '@/api/business';
import { getDomainList } from '@/api/business';
import type { PageParams } from '@/types/common';

const BusinessProcessPage: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [dataSource, setDataSource] = useState<BusinessProcess[]>([]);
  const [domainList, setDomainList] = useState<any[]>([]);
  const [total, setTotal] = useState(0);
  const [pageParams, setPageParams] = useState<PageParams>({
    pageNum: 1,
    pageSize: 10,
  });
  const [modalVisible, setModalVisible] = useState(false);
  const [editingRecord, setEditingRecord] = useState<BusinessProcess | null>(null);
  const [form] = Form.useForm();

  useEffect(() => {
    fetchData();
    fetchDomains();
  }, [pageParams]);

  const fetchData = async () => {
    setLoading(true);
    try {
      const result = await getProcessPage(pageParams);
      setDataSource(result.list);
      setTotal(result.total);
    } catch (error) {
      console.error('获取业务过程列表失败:', error);
    } finally {
      setLoading(false);
    }
  };

  const fetchDomains = async () => {
    try {
      const data = await getDomainList();
      setDomainList(data);
    } catch (error) {
      console.error('获取数据域列表失败:', error);
    }
  };

  const handleAdd = () => {
    setEditingRecord(null);
    form.resetFields();
    setModalVisible(true);
  };

  const handleEdit = (record: BusinessProcess) => {
    setEditingRecord(record);
    form.setFieldsValue(record);
    setModalVisible(true);
  };

  const handleDelete = async (id: number) => {
    try {
      await deleteProcess(id);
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
        await updateProcess(editingRecord.id!, values);
        message.success('更新成功');
      } else {
        await createProcess(values);
        message.success('创建成功');
      }
      setModalVisible(false);
      fetchData();
    } catch (error) {
      console.error('操作失败:', error);
    }
  };

  const columns: ColumnsType<BusinessProcess> = [
    {
      title: '过程编码',
      dataIndex: 'processCode',
      key: 'processCode',
      width: 150,
    },
    {
      title: '过程名称',
      dataIndex: 'processName',
      key: 'processName',
      width: 200,
    },
    {
      title: '所属数据域',
      dataIndex: 'domainName',
      key: 'domainName',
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
        <h2>业务过程管理</h2>
      </div>

      <div className="table-operations">
        <Button type="primary" icon={<PlusOutlined />} onClick={handleAdd}>
          新增业务过程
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
        title={editingRecord ? '编辑业务过程' : '新增业务过程'}
        open={modalVisible}
        onOk={handleOk}
        onCancel={() => setModalVisible(false)}
        width={700}
      >
        <Form form={form} layout="vertical">
          <Form.Item
            name="domainId"
            label="所属数据域"
            rules={[{ required: true, message: '请选择所属数据域' }]}
          >
            <Select placeholder="请选择所属数据域">
              {domainList.map((item) => (
                <Select.Option key={item.id} value={item.id}>
                  {item.domainName}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>
          <Form.Item
            name="processCode"
            label="过程编码"
            rules={[{ required: true, message: '请输入过程编码' }]}
          >
            <Input placeholder="请输入过程编码" />
          </Form.Item>
          <Form.Item
            name="processName"
            label="过程名称"
            rules={[{ required: true, message: '请输入过程名称' }]}
          >
            <Input placeholder="请输入过程名称" />
          </Form.Item>
          <Form.Item
            name="description"
            label="描述"
            rules={[{ required: true, message: '请输入描述' }]}
          >
            <Input.TextArea rows={3} placeholder="请输入描述" />
          </Form.Item>
          <Form.Item name="businessRules" label="业务规则">
            <Input.TextArea rows={2} placeholder="请输入业务规则" />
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

export default BusinessProcessPage;
