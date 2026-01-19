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
  Card,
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
  CloudDownloadOutlined,
  MinusCircleOutlined
} from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';
import type { DerivedMetric } from '@/types/metric';
import type { MetricStatus, PageParams } from '@/types/common';
import {
  getDerivedMetricPage,
  createDerivedMetric,
  updateDerivedMetric,
  deleteDerivedMetric,
  submitReviewDerivedMetric,
  approveDerivedMetric,
  rejectDerivedMetric,
  publishDerivedMetric,
  offlineDerivedMetric
} from '@/api/metric';
import { getAtomicMetricPage } from '@/api/metric';
import { getProcessPage } from '@/api/business';

const DerivedMetricPage: React.FC = () => {
  const [loading, setLoading] = useState(false);
  const [dataSource, setDataSource] = useState<DerivedMetric[]>([]);
  const [processList, setProcessList] = useState<any[]>([]);
  const [atomicMetricList, setAtomicMetricList] = useState<any[]>([]);
  const [total, setTotal] = useState(0);
  const [pageParams, setPageParams] = useState<PageParams>({
    pageNum: 1,
    pageSize: 10,
  });
  const [modalVisible, setModalVisible] = useState(false);
  const [editingRecord, setEditingRecord] = useState<DerivedMetric | null>(null);
  const [form] = Form.useForm();

  useEffect(() => {
    fetchData();
    fetchProcessList();
    fetchAtomicMetricList();
  }, [pageParams]);

  const fetchData = async () => {
    setLoading(true);
    try {
      const result = await getDerivedMetricPage(pageParams);
      setDataSource(result.list);
      setTotal(result.total);
    } catch (error) {
      console.error('获取派生指标列表失败:', error);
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

  const fetchAtomicMetricList = async () => {
    try {
      const result = await getAtomicMetricPage({ pageNum: 1, pageSize: 1000 });
      setAtomicMetricList(result.list);
    } catch (error) {
      console.error('获取原子指标列表失败:', error);
    }
  };

  const handleAdd = () => {
    setEditingRecord(null);
    form.resetFields();
    form.setFieldsValue({
      status: 'draft',
      timePeriod: { type: 'LAST_N_DAYS' },
      qualifiers: [],
    });
    setModalVisible(true);
  };

  const handleEdit = (record: DerivedMetric) => {
    if (record.status !== 'draft') {
      message.warning('只有草稿状态的指标才能编辑');
      return;
    }
    setEditingRecord(record);
    form.setFieldsValue({
      ...record,
      qualifiers: record.qualifiers || [],
    });
    setModalVisible(true);
  };

  const handleDelete = async (id: number) => {
    try {
      await deleteDerivedMetric(id);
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
        await updateDerivedMetric(editingRecord.id!, values);
        message.success('更新成功');
      } else {
        await createDerivedMetric(values);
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
      await submitReviewDerivedMetric(id);
      message.success('提交审核成功');
      fetchData();
    } catch (error) {
      console.error('提交审核失败:', error);
    }
  };

  const handleApprove = async (id: number) => {
    try {
      await approveDerivedMetric(id);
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
          await rejectDerivedMetric(id, remark);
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
      await publishDerivedMetric(id);
      message.success('发布成功');
      fetchData();
    } catch (error) {
      console.error('发布失败:', error);
    }
  };

  const handleOffline = async (id: number) => {
    try {
      await offlineDerivedMetric(id);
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

  const renderActions = (record: DerivedMetric) => {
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

  const columns: ColumnsType<DerivedMetric> = [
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
      title: '计算公式',
      dataIndex: 'calculationFormula',
      key: 'calculationFormula',
      width: 250,
      ellipsis: true,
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
        <h2>派生指标管理</h2>
      </div>

      <div className="table-operations">
        <Button type="primary" icon={<PlusOutlined />} onClick={handleAdd}>
          新增派生指标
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
        title={editingRecord ? '编辑派生指标' : '新增派生指标'}
        open={modalVisible}
        onOk={handleOk}
        onCancel={() => setModalVisible(false)}
        width={1000}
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

          <Form.Item
            name="atomicMetricIds"
            label="关联原子指标"
            rules={[{ required: true, message: '请选择关联原子指标' }]}
          >
            <Select mode="multiple" placeholder="请选择关联原子指标">
              {atomicMetricList.map((item) => (
                <Select.Option key={item.id} value={item.id}>
                  {item.metricName}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>

          <Card title="时间周期" size="small" style={{ marginBottom: 16 }}>
            <Row gutter={16}>
              <Col span={12}>
                <Form.Item
                  name={['timePeriod', 'type']}
                  label="周期类型"
                  rules={[{ required: true, message: '请选择周期类型' }]}
                >
                  <Select placeholder="请选择周期类型">
                    <Select.Option value="LAST_N_DAYS">最近N天</Select.Option>
                    <Select.Option value="THIS_WEEK">本周</Select.Option>
                    <Select.Option value="THIS_MONTH">本月</Select.Option>
                    <Select.Option value="THIS_QUARTER">本季度</Select.Option>
                    <Select.Option value="THIS_YEAR">本年</Select.Option>
                    <Select.Option value="CUSTOM">自定义</Select.Option>
                  </Select>
                </Form.Item>
              </Col>
              <Col span={12}>
                <Form.Item
                  noStyle
                  shouldUpdate={(prevValues, currentValues) =>
                    prevValues.timePeriod?.type !== currentValues.timePeriod?.type
                  }
                >
                  {({ getFieldValue }) => {
                    const type = getFieldValue(['timePeriod', 'type']);
                    if (type === 'LAST_N_DAYS') {
                      return (
                        <Form.Item name={['timePeriod', 'value']} label="天数">
                          <InputNumber style={{ width: '100%' }} placeholder="请输入天数" />
                        </Form.Item>
                      );
                    }
                    return null;
                  }}
                </Form.Item>
              </Col>
            </Row>
          </Card>

          <Card title="限定条件" size="small" style={{ marginBottom: 16 }}>
            <Form.List name="qualifiers">
              {(fields, { add, remove }) => (
                <>
                  {fields.map((field) => (
                    <Space key={field.key} style={{ display: 'flex', marginBottom: 8 }} align="baseline">
                      <Form.Item
                        {...field}
                        name={[field.name, 'qualifierType']}
                        rules={[{ required: true, message: '请选择类型' }]}
                        style={{ marginBottom: 0 }}
                      >
                        <Select placeholder="类型" style={{ width: 120 }}>
                          <Select.Option value="DIMENSION">维度</Select.Option>
                          <Select.Option value="CONDITION">条件</Select.Option>
                        </Select>
                      </Form.Item>
                      <Form.Item
                        {...field}
                        name={[field.name, 'qualifierName']}
                        rules={[{ required: true, message: '请输入名称' }]}
                        style={{ marginBottom: 0 }}
                      >
                        <Input placeholder="名称" style={{ width: 150 }} />
                      </Form.Item>
                      <Form.Item
                        {...field}
                        name={[field.name, 'qualifierValue']}
                        rules={[{ required: true, message: '请输入值' }]}
                        style={{ marginBottom: 0 }}
                      >
                        <Input placeholder="值" style={{ width: 150 }} />
                      </Form.Item>
                      <Form.Item
                        {...field}
                        name={[field.name, 'filterCondition']}
                        rules={[{ required: true, message: '请输入过滤条件' }]}
                        style={{ marginBottom: 0 }}
                      >
                        <Input placeholder="过滤条件" style={{ width: 200 }} />
                      </Form.Item>
                      <MinusCircleOutlined onClick={() => remove(field.name)} />
                    </Space>
                  ))}
                  <Form.Item>
                    <Button type="dashed" onClick={() => add()} block icon={<PlusOutlined />}>
                      添加限定条件
                    </Button>
                  </Form.Item>
                </>
              )}
            </Form.List>
          </Card>

          <Form.Item
            name="calculationFormula"
            label="计算公式"
            rules={[{ required: true, message: '请输入计算公式' }]}
          >
            <Input.TextArea rows={3} placeholder="请输入计算公式，如：(A + B) / C" />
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

          <Form.Item
            name="responsiblePerson"
            label="负责人"
            rules={[{ required: true, message: '请输入负责人' }]}
          >
            <Input placeholder="请输入负责人" />
          </Form.Item>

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

export default DerivedMetricPage;
