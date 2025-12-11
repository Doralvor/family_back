-- 为购置物品表添加分组字段
-- 执行时间：2025-12-10

USE family_management;

-- 添加分组字段
ALTER TABLE purchase_item 
ADD COLUMN category VARCHAR(50) COMMENT '物品分组/分类' AFTER item_name;

-- 添加分组字段的索引，方便按分组查询
ALTER TABLE purchase_item 
ADD INDEX idx_category (category);

-- 查看修改后的表结构
DESC purchase_item;

