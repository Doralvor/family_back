-- 初始化数据脚本
USE family_management;

-- 插入家庭成员初始数据
INSERT INTO family_member (pin_code, role_name, nickname) VALUES
('1234', '爸爸', '爸爸'),
('2345', '妈妈', '妈妈'),
('3456', '爷爷', '爷爷'),
('4567', '奶奶', '奶奶'),
('5678', '姥爷', '姥爷'),
('6789', '姥姥', '姥姥');

-- 插入示例购置物品
INSERT INTO purchase_item (item_name, purchase_reason, status, is_continuous, priority, creator_id) VALUES
('婴儿奶粉', '宝宝每天需要喝奶粉，营养均衡', 2, 1, 10, 1),
('纸尿裤', '宝宝日常必需品，需要持续购买', 2, 1, 9, 2),
('婴儿推车', '带宝宝外出散步使用', 0, 0, 8, 1),
('儿童安全座椅', '开车带宝宝出行必备，保证安全', 0, 0, 10, 1),
('婴儿湿巾', '清洁宝宝使用，温和不刺激', 1, 1, 7, 2),
('儿童玩具-积木', '开发宝宝智力，锻炼动手能力', 0, 0, 5, 3),
('婴儿衣服（6-12个月）', '宝宝长得快，需要准备合适尺码的衣服', 0, 0, 6, 4);

-- 插入示例待办事项
INSERT INTO todo_item (title, description, status, priority, creator_id, assignee_id) VALUES
('预约儿科体检', '宝宝满6个月需要做体检，检查生长发育情况', 0, 10, 1, 2),
('办理宝宝医保卡', '尽快办理医保卡，看病可以报销', 0, 9, 2, 1),
('购买婴儿床护栏', '防止宝宝翻身掉下床，确保安全', 1, 8, 1, 1),
('整理宝宝照片', '把这个月拍的照片整理到相册里', 0, 3, 3, 3),
('准备辅食食材', '宝宝开始添加辅食，准备米粉、蔬菜泥等', 0, 7, 2, 2),
('清洗宝宝玩具', '定期清洗消毒玩具，保持卫生', 0, 5, 4, 4);

-- 插入示例评论
INSERT INTO comment (target_type, target_id, content, commenter_id) VALUES
(1, 1, '我看超市这周奶粉有活动，可以多买几罐囤着', 2),
(1, 1, '好的，我明天去看看', 1),
(1, 3, '我觉得可以买轻便一点的，方便携带', 3),
(1, 4, '安全座椅一定要买质量好的，安全最重要', 1),
(2, 1, '我已经在社区医院预约了下周三上午', 2),
(2, 2, '需要带户口本和出生证明，我准备好了', 1),
(2, 5, '我买了有机蔬菜，可以给宝宝做蔬菜泥', 4);

-- 插入购买记录示例
INSERT INTO purchase_record (item_id, purchaser_id, quantity, remark) VALUES
(5, 2, 3, '超市促销买了3包'),
(2, 1, 2, '买了两包试试');

-- 插入用户偏好设置
INSERT INTO user_preference (member_id, purchase_view_mode, todo_view_mode) VALUES
(1, 'list', 'card'),
(2, 'card', 'list'),
(3, 'list', 'list'),
(4, 'card', 'card'),
(5, 'list', 'list'),
(6, 'list', 'list');

