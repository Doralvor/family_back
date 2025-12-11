-- ========================================
-- 家庭协作管理系统 - 数据库更新脚本
-- 更新日期: 2025-12-11
-- 说明: 为购置物品表添加图标标记字段
-- ========================================

USE family_management;

-- ========================================
-- 1. 更新 purchase_item 表
-- ========================================

-- 添加 category 字段（物品分类）- 如果不存在
ALTER TABLE purchase_item
ADD COLUMN IF NOT EXISTS category VARCHAR(50)
COMMENT '物品分类/分组（如：食品、衣物、玩具、日用品等）'
AFTER item_name;

-- 添加 icon_tag 字段（图标标记）- 用于前端显示SVG图标
ALTER TABLE purchase_item
ADD COLUMN IF NOT EXISTS icon_tag VARCHAR(50)
COMMENT '图标标记（衣物/哺乳/清洁/卫生/睡眠/喂养/玩具/安全/出行/健康/护肤/节庆/家庭/自然/其他）'
AFTER category;

-- 为 category 字段添加索引，提升查询性能
ALTER TABLE purchase_item
ADD INDEX IF NOT EXISTS idx_category (category);

-- 为 icon_tag 字段添加索引，提升查询性能
ALTER TABLE purchase_item
ADD INDEX IF NOT EXISTS idx_icon_tag (icon_tag);

-- ========================================
-- 支持的图标标记列表（共15个）
-- ========================================
-- 1. 衣物 (clothing)   - 宝宝衣服、鞋袜等
-- 2. 哺乳 (feeding)    - 奶瓶、吸奶器等
-- 3. 清洁 (cleaning)   - 洗衣液、消毒液等
-- 4. 卫生 (hygiene)    - 纸尿裤、湿巾等
-- 5. 睡眠 (sleep)      - 婴儿床、睡袋等
-- 6. 喂养 (nutrition)  - 奶粉、辅食等
-- 7. 玩具 (toys)       - 玩具、绘本等
-- 8. 安全 (safety)     - 防护栏、安全座椅等
-- 9. 出行 (travel)     - 婴儿车、背带等
-- 10. 健康 (health)    - 体温计、药品等
-- 11. 护肤 (skincare)  - 润肤霜、护臀膏等
-- 12. 节庆 (festival)  - 节日用品等
-- 13. 家庭 (family)    - 家庭用品等
-- 14. 自然 (nature)    - 户外用品等
-- 15. 其他 (other)     - 其他物品
-- ========================================

-- ========================================
-- 说明
-- ========================================
--
-- 本次更新内容：
-- 1. purchase_item 表新增 category 字段
--    - 用于物品分类管理（如：食品、衣物、玩具、日用品等）
--    - 支持搜索接口按分类筛选
--
-- 2. purchase_item 表新增 icon_tag 字段
--    - 用于前端显示对应的SVG图标
--    - 支持15个预定义图标标记
--    - 用户可以在创建和更新时传递此字段
--
-- 执行方式：
-- 1. 备份数据库（重要！）
--    mysqldump -u root -p family_management > family_management_backup_20251211.sql
--
-- 2. 执行本脚本
--    mysql -u root -p family_management < database_update.sql
--
-- 3. 验证更新
--    DESC purchase_item;
--    SHOW INDEX FROM purchase_item;
--
-- ========================================

