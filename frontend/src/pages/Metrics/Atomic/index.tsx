import React, { useState, useEffect } from 'react';
import {
  Table,
  Button,
  Space,
  Modal,
  Form,
  Input,
  Select,
  message,
  Popconfirm,
  Tag,
  Row,
  Col,
  InputNumber
} from 'antd';
import {
  PlusOutlined,
  EditOutlined,
  DeleteOutlined,
  CheckOutlined,
  CloseOutlined,
  SendOutlined,
  CloudUploadOutlined,
  CloudDownloadOutlined
} from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';
import type { AtomicMetric } from '@/types/metric';
import type { MetricStatus, PageParams } from '@/types/common';
import {
  getAtomicMetricPage,
  createAtomicMetric,
  updateAtomicMetric,
  deleteAtomicMetric,
  submitReviewAtomicMetric,
  approveAtomicMetric,
  rejectAtomicMetric,
  publishAtomicMetric,
  offlineAtomicMetric
} from '@/api/metric';
import { getProcessPage } from '@/api/business';

const AtomicMetricPage: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [dataSource, setDataSource] = useState<AtomicMetric[]>([]);
  const [processList, setProcessList] = useState<any[]>([]);
  const [total, setTotal] = useState(0);
  const [pageParams, setPageParams] = useState<PageParams>({
    pageNum: 1,
    pageSize: 10,
  });
  const [modalVisible, setModalVisible] = useState(false);
  const [editingRecord, setEditingRecord] = useState<AtomicMetric | null>(null);
  const [form] = Form.useForm();

  useEffect(() => {
    fetchData();
    fetchProcessList();
  }, [pageParams]);

  const fetchData = async () => {
    setLoading(true);
    try {
      const result = await getAtomicMetricPage(pageParams);
      setDataSource(result.list);
      setTotal(result.total);
    } catch (error) {
      console.error('获取原子指标列表失败:', error);
    } finally {
      setLoading(false);
    }
  };

  const fetchProcessList = async () => {
    try {
      const result = await getProcessPage({ pageNum: 1, pageSize: 1000 });
      setProcessList(result.list);
    } catch (error) {
      console.error('获取业务过程列表失败:', error);
    }
  };

  const handleAdd = () => {
    setEditingRecord(null);
    form.resetFields();
    form.setFieldsValue({ status: 'draft' });
    setModalVisible(true);
  };

  const handleEdit = (record: AtomicMetric) => {
    if (record.status !== 'draft') {
      message.warning('只有草稿状态的指标才能编辑');
      return;
    }
    setEditingRecord(record);
    form.setFieldsValue(record);
    setModalVisible(true);
  };

  const handleDelete = async (id: number) => {
    try {
      await deleteAtomicMetric(id);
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
        await updateAtomicMetric(editingRecord.id!, values);
        message.success('更新成功');
      } else {
        await createAtomicMetric(values);
        message.success('创建成功');
      }
      setModalVisible(false);
      fetchData();
    } catch (error) {
      console.error('操作失败:', error);
    }
  };

  const handleSubmitReview = async (id: number) => {
    try {
      await submitReviewAtomicMetric(id);
      message.success('提交审核成功');
      fetchData();
    } catch (error) {
      console.error('提交审核失败:', error);
    }
  };

  const handleApprove = async (id: number) => {
    try {
      await approveAtomicMetric(id);
      message.success('审核通过');
      fetchData();
    } catch (error) {
      console.error('审核失败:', error);
    }
  };

  const handleReject = async (id: number) => {
    Modal.confirm({
      title: '驳回原因',
      content: (
        <Input.TextArea
          id="rejectRemark"
          rows={3}
          placeholder="请输入驳回原因"
        />
      ),
      onOk: async () => {
        const remark = (document.getElementById('rejectRemark') as HTMLTextAreaElement)?.value;
        if (!remark) {
          message.error('请输入驳回原因');
          return;
        }
        try {
          await rejectAtomicMetric(id, remark);
          message.success('已驳回');
          fetchData();
        } catch (error) {
          console.error('驳回失败:', error);
        }
      },
    });
  };

  const handlePublish = async (id: number) => {
    try {
      await publishAtomicMetric(id);
      message.success('发布成功');
      fetchData();
    } catch (error) {
      console.error('发布失败:', error);
    }
  };

  const handleOffline = async (id: number) => {
    try {
      await offlineAtomicMetric(id);
      message.success('下线成功');
      fetchData();
    } catch (error) {
      console.error('下线失败:', error);
    }
  };

  const renderStatusTag = (status: MetricStatus) => {
    const statusConfig: Record<MetricStatus, { color: string; text: string }> = {
      draft: { color: 'default', text: '草稿' },
      pending: { color: 'processing', text: '待审核' },
      published: { color: 'success', text: '已发布' },
      offline: { color: 'error', text: '已下线' },
    };
    const config = statusConfig[status];
    return <Tag color={config.color}>{config.text}</Tag>;
  };

  const renderActions = (record: AtomicMetric) => {
    const actions = [];

    if (record.status === 'draft') {
      actions.push(
        <Button
          key="edit"
          type="link"
          size="small"
          icon={<EditOutlined />}
          onClick={() => handleEdit(record)}
        >
          编辑
        </Button>,
        <Button
          key="submit"
          type="link"
          size="small"
          icon={<SendOutlined />}
          onClick={() => handleSubmitReview(record.id!)}
        >
          提交审核
        </Button>,
        <Popconfirm
          key="delete"
          title="确定删除吗？"
          onConfirm={() => handleDelete(record.id!)}
          okText="确定"
          cancelText="取消"
        >
          <Button type="link" size="small" danger icon={<DeleteOutlined />}>
            删除
          </Button>
        </Popconfirm>
      );
    } else if (record.status === 'pending') {
      actions.push(
        <Button
          key="approve"
          type="link"
          size="small"
          icon={<CheckOutlined />}
          onClick={() => handleApprove(record.id!)}
        >
          通过
        </Button>,
        <Button
          key="reject"
          type="link"
          size="small"
          danger
          icon={<CloseOutlined />}
          onClick={() => handleReject(record.id!)}
        >
          驳回
        </Button>
      );
    } else if (record.status === 'published') {
      actions.push(
        <Button
          key="publish"
          type="link"
          size="small"
          icon={<CloudUploadOutlined />}
          onClick={() => handlePublish(record.id!)}
        >
          重新发布
        </Button>,
        <Button
          key="offline"
          type="link"
          size="small"
          danger
          icon={<CloudDownloadOutlined />}
          onClick={() => handleOffline(record.id!)}
        >
          下线
        </Button>
      );
    }

    return <Space size="small">{actions}</Space>;
  };

  const columns: ColumnsType<AtomicMetric> = [
    {
      title: '指标编码',
      dataIndex: 'metricCode',
      key: 'metricCode',
      width: 150,
      fixed: 'left',
    },
    {
      title: '指标名称',
      dataIndex: 'metricName',
      key: 'metricName',
      width: 200,
      fixed: 'left',
    },
    {
      title: '业务过程',
      dataIndex: 'businessProcessName',
      key: 'businessProcessName',
      width: 150,
    },
    {
      title: '聚合类型',
      dataIndex: 'aggregationType',
      key: 'aggregationType',
      width: 100,
    },
    {
      title: '数据类型',
      dataIndex: 'dataType',
      key: 'dataType',
      width: 100,
    },
    {
      title: '来源表',
      dataIndex: 'sourceTable',
      key: 'sourceTable',
      width: 150,
    },
    {
      title: '来源字段',
      dataIndex: 'sourceField',
      key: 'sourceField',
      width: 120,
    },
    {
      title: '负责人',
      dataIndex: 'responsiblePerson',
      key: 'responsiblePerson',
      width: 100,
    },
    {
      title: '状态',
      dataIndex: 'status',
      key: 'status',
      width: 100,
      render: renderStatusTag,
    },
    {
      title: '操作',
      key: 'action',
      width: 250,
      fixed: 'right',
      render: (_, record) => renderActions(record),
    },
  ];

  return (
    <div className="page-container">
      <div className="page-header">
        <h2>原子指标管理</h2>
      </div>

      <div className="table-operations">
        <Button type="primary" icon={<PlusOutlined />} onClick={handleAdd}>
          新增原子指标
        </Button>
      </div>

      <Table
        columns={columns}
        dataSource={dataSource}
        rowKey="id"
        loading={loading}
        scroll={{ x: 1500 }}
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
        title={editingRecord ? '编辑原子指标' : '新增原子指标'}
        open={modalVisible}
        onOk={handleOk}
        onCancel={() => setModalVisible(false)}
        width={900}
      >
        <Form form={form} layout="vertical">
          <Row gutter={16}>
            <Col span={12}>
              <Form.Item
                name="metricCode"
                label="指标编码"
                rules={[{ required: true, message: '请输入指标编码' }]}
              >
                <Input placeholder="请输入指标编码" />
              </Form.Item>
            </Col>
            <Col span={12}>
              <Form.Item
                name="metricName"
                label="指标名称"
                rules={[{ required: true, message: '请输入指标名称' }]}
              >
                <Input placeholder="请输入指标名称" />
              </Form.Item>
            </Col>
          </Row>

          <Row gutter={16}>
            <Col span={12}>
              <Form.Item
                name="businessProcessId"
                label="业务过程"
                rules={[{ required: true, message: '请选择业务过程' }]}
              >
                <Select placeholder="请选择业务过程">
                  {processList.map((item) => (
                    <Select.Option key={item.id} value={item.id}>
                      {item.processName}
                    </Select.Option>
                  ))}
                </Select>
              </Form.Item>
            </Col>
            <Col span={12}>
              <Form.Item
                name="aggregationType"
                label="聚合类型"
                rules={[{ required: true, message: '请选择聚合类型' }]}
              >
                <Select placeholder="请选择聚合类型">
                  <Select.Option value="SUM">求和</Select.Option>
                  <Select.Option value="COUNT">计数</Select.Option>
                  <Select.Option value="AVG">平均值</Select.Option>
                  <Select.Option value="MAX">最大值</Select.Option>
                  <Select.Option value="MIN">最小值</Select.Option>
                  <Select.Option value="COUNT_DISTINCT">去重计数</Select.Option>
                </Select>
              </Form.Item>
            </Col>
          </Row>

          <Row gutter={16}>
            <Col span={8}>
              <Form.Item
                name="dataType"
                label="数据类型"
                rules={[{ required: true, message: '请选择数据类型' }]}
              >
                <Select placeholder="请选择数据类型">
                  <Select.Option value="BIGINT">BIGINT</Select.Option>
                  <Select.Option value="DECIMAL">DECIMAL</Select.Option>
                  <Select.Option value="VARCHAR">VARCHAR</Select.Option>
                  <Select.Option value="DATE">DATE</Select.Option>
                  <Select.Option value="DATETIME">DATETIME</Select.Option>
                </Select>
              </Form.Item>
            </Col>
            <Col span={8}>
              <Form.Item name="dataLength" label="数据长度">
                <InputNumber style={{ width: '100%' }} placeholder="请输入数据长度" />
              </Form.Item>
            </Col>
            <Col span={8}>
              <Form.Item name="dataPrecision" label="数据精度">
                <InputNumber style={{ width: '100%' }} placeholder="请输入数据精度" />
              </Form.Item>
            </Col>
          </Row>

          <Row gutter={16}>
            <Col span={12}>
              <Form.Item
                name="sourceTable"
                label="来源表"
                rules={[{ required: true, message: '请输入来源表' }]}
              >
                <Input placeholder="请输入来源表" />
              </Form.Item>
            </Col>
            <Col span={12}>
              <Form.Item
                name="sourceField"
                label="来源字段"
                rules={[{ required: true, message: '请输入来源字段' }]}
              >
                <Input placeholder="请输入来源字段" />
              </Form.Item>
            </Col>
          </Row>

          <Form.Item
            name="calculationLogic"
            label="计算逻辑"
            rules={[{ required: true, message: '请输入计算逻辑' }]}
          >
            <Input.TextArea rows={2} placeholder="请输入计算逻辑" />
          </Form.Item>

          <Form.Item name="filterCondition" label="过滤条件">
            <Input.TextArea rows={2} placeholder="请输入过滤条件" />
          </Form.Item>

          <Form.Item
            name="businessCaliber"
            label="业务口径"
            rules={[{ required: true, message: '请输入业务口径' }]}
          >
            <Input.TextArea rows={2} placeholder="请输入业务口径" />
          </Form.Item>

          <Form.Item name="technicalCaliber" label="技术口径">
            <Input.TextArea rows={2} placeholder="请输入技术口径" />
          </Form.Item>

          <Row gutter={16}>
            <Col span={12}>
              <Form.Item
                name="responsiblePerson"
                label="负责人"
                rules={[{ required: true, message: '请输入负责人' }]}
              >
                <Input placeholder="请输入负责人" />
              </Form.Item>
            </Col>
            <Col span={12}>
              <Form.Item name="unit" label="单位">
                <Input placeholder="请输入单位" />
              </Form.Item>
            </Col>
          </Row>

          <Form.Item name="remark" label="备注">
            <Input.TextArea rows={2} placeholder="请输入备注" />
          </Form.Item>

          <Form.Item name="status" hidden>
            <Input />
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
};

export default AtomicMetricPage;
