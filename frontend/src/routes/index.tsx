import { createBrowserRouter, Navigate } from 'react-router-dom';
import MainLayout from '@/components/Layout/MainLayout';
import Dashboard from '@/pages/Dashboard';
import BusinessSector from '@/pages/Business/Sector';
import DataDomain from '@/pages/Business/Domain';
import BusinessProcess from '@/pages/Business/Process';
import DataSourceList from '@/pages/DataSource/DataSourceList';
import MetadataManagement from '@/pages/DataSource/MetadataManagement';
import AtomicMetric from '@/pages/Metrics/Atomic';
import DerivedMetric from '@/pages/Metrics/Derived';

const router = createBrowserRouter([
  {
    path: '/',
    element: <MainLayout />,
    children: [
      {
        index: true,
        element: <Navigate to="/dashboard" replace />,
      },
      {
        path: 'dashboard',
        element: <Dashboard />,
      },
      {
        path: 'business',
        children: [
          {
            index: true,
            element: <Navigate to="/business/sector" replace />,
          },
          {
            path: 'sector',
            element: <BusinessSector />,
          },
          {
            path: 'domain',
            element: <DataDomain />,
          },
          {
            path: 'process',
            element: <BusinessProcess />,
          },
        ],
      },
      {
        path: 'datasource',
        children: [
          {
            index: true,
            element: <Navigate to="/datasource/list" replace />,
          },
          {
            path: 'list',
            element: <DataSourceList />,
          },
          {
            path: 'metadata',
            element: <MetadataManagement />,
          },
        ],
      },
      {
        path: 'metrics',
        children: [
          {
            index: true,
            element: <Navigate to="/metrics/atomic" replace />,
          },
          {
            path: 'atomic',
            element: <AtomicMetric />,
          },
          {
            path: 'derived',
            element: <DerivedMetric />,
          },
        ],
      },
    ],
  },
]);

export default router;
