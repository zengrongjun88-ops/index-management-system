-- 大数据指标管理系统 - 测试数据脚本
-- 版本: 1.0.0
-- 创建时间: 2026-01-17

USE index_management;

-- ============================================
-- 1. 业务板块测试数据
-- ============================================
INSERT INTO business_sector (sector_code, sector_name, description, responsible_dept, responsible_person, sort_order, status, create_by) VALUES
('ECOMMERCE', '电商业务', '涵盖线上商城、订单、支付等业务', '电商事业部', '张三', 1, 1, 'system'),
('FINANCE', '金融业务', '支付、信贷、理财等金融服务', '金融事业部', '李四', 2, 1, 'system'),
('LOGISTICS', '物流业务', '仓储、配送、物流管理', '物流事业部', '王五', 3, 1, 'system');

-- ============================================
-- 2. 数据域测试数据
-- ============================================
INSERT INTO data_domain (domain_code, domain_name, sector_id, description, core_entities, data_sources, responsible_person, status, create_by) VALUES
('TRADE', '交易域', 1, '涵盖订单、交易、支付等业务过程', '["订单","商品","用户"]', '["MySQL-trade","Hive-dwd"]', '赵六', 1, 'system'),
('USER', '用户域', 1, '用户注册、登录、画像等', '["用户","会员"]', '["MySQL-user"]', '钱七', 1, 'system'),
('MARKETING', '营销域', 1, '优惠券、活动、推广等', '["优惠券","活动"]', '["MySQL-marketing"]', '孙八', 1, 'system'),
('PAYMENT', '支付域', 2, '支付订单、支付流水', '["支付订单"]', '["MySQL-payment"]', '周九', 1, 'system');

-- ============================================
-- 3. 业务过程测试数据
-- ============================================
INSERT INTO business_process (process_code, process_name, domain_id, description, business_rules, trigger_condition, fact_tables, dimension_tables, core_metrics, responsible_person, status, create_by) VALUES
('PLACE_ORDER', '下单', 1, '用户在APP或网站提交订单的过程', '1. 用户选择商品加入购物车\n2. 填写收货地址\n3. 选择支付方式\n4. 提交订单', '用户点击提交订单按钮', '["dwd_trade_order_detail"]', '["dim_user","dim_product","dim_date"]', '["订单数","订单金额","客单价"]', '刘十', 1, 'system'),
('PAY_ORDER', '支付', 1, '用户完成订单支付', '1. 选择支付方式\n2. 输入支付密码\n3. 完成支付', '订单状态为待支付', '["dwd_trade_payment"]', '["dim_user","dim_date"]', '["支付金额","支付成功率"]', '吴一', 1, 'system');

-- ============================================
-- 4. 数据源测试数据（密码已加密）
-- ============================================
INSERT INTO data_source (source_code, source_name, source_type, connection_url, username, password, database_name, connection_params, environment, status, responsible_person, remark, create_by) VALUES
('DS_MYSQL_TRADE', '交易数据库', 'MySQL', 'jdbc:mysql://localhost:3306/trade_db', 'root', 'encrypted_password_here', 'trade_db', '{"useSSL":"false"}', 'dev', 1, 'DBA团队', '开发环境交易库', 'system'),
('DS_MYSQL_USER', '用户数据库', 'MySQL', 'jdbc:mysql://localhost:3306/user_db', 'root', 'encrypted_password_here', 'user_db', '{"useSSL":"false"}', 'dev', 1, 'DBA团队', '开发环境用户库', 'system');

-- ============================================
-- 5. 元数据表测试数据
-- ============================================
INSERT INTO metadata_table (table_code, table_name, source_id, database_name, table_type, storage_format, partition_fields, primary_keys, update_frequency, row_count, storage_size, description, responsible_person, last_sync_time, create_by) VALUES
('dwd_trade_order_detail', '订单明细表', 1, 'trade_db', 'fact', 'Parquet', 'dt', 'order_id,sku_id', 'day', 1000000, '50GB', '存储订单商品明细信息', '数据开发团队', NOW(), 'system'),
('dwd_trade_order_info', '订单信息表', 1, 'trade_db', 'fact', 'Parquet', 'dt', 'order_id', 'day', 500000, '20GB', '存储订单主信息', '数据开发团队', NOW(), 'system'),
('dim_user_info', '用户维度表', 2, 'user_db', 'dimension', 'Parquet', '', 'user_id', 'day', 10000000, '5GB', '用户基础信息维度表', '数据开发团队', NOW(), 'system');

-- ============================================
-- 6. 元数据字段测试数据
-- ============================================
INSERT INTO metadata_field (table_id, field_name, field_name_cn, field_type, field_length, is_primary_key, is_partition, is_nullable, default_value, field_comment) VALUES
-- dwd_trade_order_detail 字段
(1, 'order_id', '订单ID', 'BIGINT', NULL, 1, 0, 0, NULL, '订单唯一标识'),
(1, 'sku_id', '商品SKU_ID', 'BIGINT', NULL, 1, 0, 0, NULL, '商品SKU标识'),
(1, 'user_id', '用户ID', 'BIGINT', NULL, 0, 0, 0, NULL, '用户唯一标识'),
(1, 'pay_amount', '实付金额', 'DECIMAL(18,2)', NULL, 0, 0, 0, NULL, '用户实际支付金额'),
(1, 'product_name', '商品名称', 'VARCHAR', 200, 0, 0, 1, NULL, '商品名称'),
(1, 'category_id', '类目ID', 'BIGINT', NULL, 0, 0, 1, NULL, '商品类目ID'),
(1, 'dt', '日期分区', 'STRING', 10, 0, 1, 0, NULL, '数据日期分区字段'),
-- dim_user_info 字段
(3, 'user_id', '用户ID', 'BIGINT', NULL, 1, 0, 0, NULL, '用户唯一标识'),
(3, 'user_name', '用户名', 'VARCHAR', 50, 0, 0, 1, NULL, '用户名'),
(3, 'user_level', '用户等级', 'VARCHAR', 20, 0, 0, 1, 'normal', '用户等级：VIP, SVIP, normal'),
(3, 'register_time', '注册时间', 'DATETIME', NULL, 0, 0, 1, NULL, '用户注册时间');

-- ============================================
-- 7. 原子指标测试数据
-- ============================================
INSERT INTO atomic_metric (metric_code, metric_name, metric_name_en, business_caliber, technical_caliber, data_type, unit, source_table_id, source_field, statistical_granularity, domain_id, responsible_person, status, create_by) VALUES
('order_amount', '订单金额', 'order_amount', '用户下单的实付金额，不含退款', 'SUM(pay_amount)', 'numeric', '元', 1, 'pay_amount', 'summary', 1, '指标管理员', 'published', 'system'),
('order_count', '订单数', 'order_count', '订单总数量', 'COUNT(DISTINCT order_id)', 'numeric', '个', 1, 'order_id', 'summary', 1, '指标管理员', 'published', 'system'),
('user_count', '用户数', 'user_count', '下单用户数', 'COUNT(DISTINCT user_id)', 'numeric', '人', 1, 'user_id', 'summary', 2, '指标管理员', 'published', 'system');

-- ============================================
-- 8. 派生指标测试数据
-- ============================================
INSERT INTO derived_metric (metric_code, metric_name, atomic_metric_id, business_conditions, time_period, statistical_dimensions, calculated_sql, update_frequency, effective_time, domain_id, responsible_person, status, create_by) VALUES
('order_amount_app_7d', '近7日APP端订单金额', 1, '{"channel":"APP"}', 'last_7d', 'category_id',
'SELECT\n  category_id,\n  SUM(pay_amount) AS metric_value\nFROM trade_db.dwd_trade_order_detail\nWHERE channel = ''APP''\n  AND dt >= DATE_SUB(CURRENT_DATE, INTERVAL 7 DAY)\nGROUP BY category_id',
'day', NOW(), 1, '业务分析师', 'published', 'system'),

('order_count_vip_30d', '近30日VIP用户订单数', 2, '{"user_level":"VIP"}', 'last_30d', '',
'SELECT\n  COUNT(DISTINCT order_id) AS metric_value\nFROM trade_db.dwd_trade_order_detail\nWHERE user_level = ''VIP''\n  AND dt >= DATE_SUB(CURRENT_DATE, INTERVAL 30 DAY)',
'day', NOW(), 1, '业务分析师', 'published', 'system');

-- ============================================
-- 测试数据插入完成
-- ============================================
