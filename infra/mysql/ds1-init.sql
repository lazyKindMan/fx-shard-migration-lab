CREATE DATABASE IF NOT EXISTS fx_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE fx_db;

-- 这里用 10 张物理表模拟 “1 逻辑表 -> 10 分表”
DROP TABLE IF EXISTS t_fx_order_0;
CREATE TABLE t_fx_order_0 (
                              id BIGINT NOT NULL,
                              order_id VARCHAR(64) NOT NULL,
                              merchant_id VARCHAR(64) NOT NULL,
                              ccy_pair VARCHAR(16) NOT NULL,
                              order_status VARCHAR(32) NOT NULL,
                              amount DECIMAL(18,2) NOT NULL,
                              created_at DATETIME NOT NULL,
                              updated_at DATETIME NOT NULL,
                              PRIMARY KEY (id),
                              KEY idx_merchant (merchant_id),
                              KEY idx_ccy_pair (ccy_pair),
                              KEY idx_order_id (order_id)
) ENGINE=InnoDB;

DROP TABLE IF EXISTS t_fx_order_1;
CREATE TABLE t_fx_order_1 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_2;
CREATE TABLE t_fx_order_2 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_3;
CREATE TABLE t_fx_order_3 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_4;
CREATE TABLE t_fx_order_4 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_5;
CREATE TABLE t_fx_order_5 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_6;
CREATE TABLE t_fx_order_6 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_7;
CREATE TABLE t_fx_order_7 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_8;
CREATE TABLE t_fx_order_8 LIKE t_fx_order_0;
DROP TABLE IF EXISTS t_fx_order_9;
CREATE TABLE t_fx_order_9 LIKE t_fx_order_0;
