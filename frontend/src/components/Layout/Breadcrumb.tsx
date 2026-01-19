import React, { type ReactNode } from 'react';
import { Breadcrumb as AntBreadcrumb } from 'antd';
import { useLocation, Link } from 'react-router-dom';
import { HomeOutlined } from '@ant-design/icons';
import './Breadcrumb.less';

const breadcrumbNameMap: Record<string, string> = {
  '/dashboard': '仪表板',
  '/business': '业务分类',
  '/business/sector': '业务板块',
  '/business/domain': '数据域',
  '/business/process': '业务过程',
  '/datasource': '数据源管理',
  '/datasource/list': '数据源列表',
  '/datasource/metadata': '元数据管理',
  '/metrics': '指标管理',
  '/metrics/atomic': '原子指标',
  '/metrics/derived': '派生指标',
  '/analysis': '指标分析',
};

const Breadcrumb: React.FC = () => {
  const location = useLocation();
  const pathSnippets = location.pathname.split('/').filter((i) => i);

  const breadcrumbItems: Array<{ title: ReactNode }> = [
    {
      title: (
        <Link to="/dashboard">
          <HomeOutlined />
        </Link>
      ),
    },
  ];

  pathSnippets.forEach((_, index) => {
    const url = `/${pathSnippets.slice(0, index + 1).join('/')}`;
    const title = breadcrumbNameMap[url];

    if (title) {
      if (index === pathSnippets.length - 1) {
        breadcrumbItems.push({
          title: title as ReactNode,
        });
      } else {
        breadcrumbItems.push({
          title: <Link to={url}>{title}</Link>,
        });
      }
    }
  });

  return (
    <div className="breadcrumb-wrapper">
      <AntBreadcrumb items={breadcrumbItems} />
    </div>
  );
};

export default Breadcrumb;
