import React from 'react';
import { Layout, Menu } from 'antd';
import { useNavigate, useLocation } from 'react-router-dom';
import {
  DashboardOutlined,
  ApartmentOutlined,
  DatabaseOutlined,
  FundOutlined,
  BarChartOutlined,
} from '@ant-design/icons';
import type { MenuProps } from 'antd';
import './Sidebar.less';

const { Sider } = Layout;

interface SidebarProps {
  collapsed: boolean;
}

type MenuItem = Required<MenuProps>['items'][number];

const Sidebar: React.FC<SidebarProps> = ({ collapsed }) => {
  const navigate = useNavigate();
  const location = useLocation();

  const menuItems: MenuItem[] = [
    {
      key: '/dashboard',
      icon: <DashboardOutlined />,
      label: '仪表板',
    },
    {
      key: '/business',
      icon: <ApartmentOutlined />,
      label: '业务分类',
      children: [
        {
          key: '/business/sector',
          label: '业务板块',
        },
        {
          key: '/business/domain',
          label: '数据域',
        },
        {
          key: '/business/process',
          label: '业务过程',
        },
      ],
    },
    {
      key: '/datasource',
      icon: <DatabaseOutlined />,
      label: '数据源管理',
      children: [
        {
          key: '/datasource/list',
          label: '数据源列表',
        },
        {
          key: '/datasource/metadata',
          label: '元数据管理',
        },
      ],
    },
    {
      key: '/metrics',
      icon: <FundOutlined />,
      label: '指标管理',
      children: [
        {
          key: '/metrics/atomic',
          label: '原子指标',
        },
        {
          key: '/metrics/derived',
          label: '派生指标',
        },
      ],
    },
    {
      key: '/analysis',
      icon: <BarChartOutlined />,
      label: '指标分析',
    },
  ];

  const handleMenuClick: MenuProps['onClick'] = ({ key }) => {
    navigate(key);
  };

  // 获取当前选中的菜单项
  const getSelectedKeys = () => {
    return [location.pathname];
  };

  // 获取当前展开的子菜单
  const getOpenKeys = () => {
    const path = location.pathname;
    if (path.startsWith('/business')) {
      return ['/business'];
    } else if (path.startsWith('/datasource')) {
      return ['/datasource'];
    } else if (path.startsWith('/metrics')) {
      return ['/metrics'];
    }
    return [];
  };

  return (
    <Sider
      trigger={null}
      collapsible
      collapsed={collapsed}
      className="layout-sider"
      width={240}
    >
      <Menu
        mode="inline"
        selectedKeys={getSelectedKeys()}
        defaultOpenKeys={getOpenKeys()}
        items={menuItems}
        onClick={handleMenuClick}
        className="sidebar-menu"
      />
    </Sider>
  );
};

export default Sidebar;
