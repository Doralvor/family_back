-- 通知系统数据库表结构
-- 执行时间：2025-12-10
-- 说明：为家庭协作管理系统添加完整的通知功能

USE family_management;

-- 1. 通知表
CREATE TABLE IF NOT EXISTS notification (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    recipient_id BIGINT NOT NULL COMMENT '接收人ID',
    sender_id BIGINT COMMENT '发送人ID（系统通知时为NULL）',
    type VARCHAR(50) NOT NULL COMMENT '通知类型（TODO_CREATED, TODO_ASSIGNED, TODO_COMPLETED, TODO_COMMENT, PURCHASE_CREATED, PURCHASE_COMMENT, PURCHASE_BOUGHT, TODO_DUE_SOON, MENTION）',
    title VARCHAR(200) NOT NULL COMMENT '通知标题',
    content TEXT NOT NULL COMMENT '通知内容',
    target_type TINYINT COMMENT '目标类型（1-购置物品，2-待办事项，3-评论）',
    target_id BIGINT COMMENT '目标ID',
    is_read TINYINT DEFAULT 0 COMMENT '是否已读（0-未读，1-已读）',
    read_time DATETIME COMMENT '阅读时间',
    extra_data JSON COMMENT '额外数据（JSON格式，存储通知相关的其他信息）',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_recipient_id (recipient_id),
    INDEX idx_sender_id (sender_id),
    INDEX idx_type (type),
    INDEX idx_is_read (is_read),
    INDEX idx_created_time (created_time),
    INDEX idx_target (target_type, target_id),
    FOREIGN KEY (recipient_id) REFERENCES family_member(id),
    FOREIGN KEY (sender_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知表';

-- 2. 用户设备表（用于推送）
CREATE TABLE IF NOT EXISTS user_device (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    member_id BIGINT NOT NULL COMMENT '成员ID',
    device_type VARCHAR(20) NOT NULL COMMENT '设备类型（ANDROID, IOS）',
    device_brand VARCHAR(50) COMMENT '设备品牌（HUAWEI, XIAOMI, OPPO, VIVO, MEIZU, OTHER）',
    device_model VARCHAR(100) COMMENT '设备型号',
    os_version VARCHAR(50) COMMENT '操作系统版本',
    app_version VARCHAR(50) COMMENT '应用版本',
    push_token VARCHAR(500) NOT NULL COMMENT '推送Token（各厂商的设备Token）',
    push_channel VARCHAR(50) NOT NULL COMMENT '推送通道（HMS, MIPUSH, OPUSH, VPUSH, FLYME, FCM）',
    is_active TINYINT DEFAULT 1 COMMENT '是否激活（0-未激活，1-激活）',
    last_active_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '最后活跃时间',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_member_id (member_id),
    INDEX idx_push_token (push_token(255)),
    INDEX idx_push_channel (push_channel),
    INDEX idx_is_active (is_active),
    UNIQUE KEY uk_member_device (member_id, device_type, push_token(255)),
    FOREIGN KEY (member_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户设备表';

-- 3. 推送日志表
CREATE TABLE IF NOT EXISTS push_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    notification_id BIGINT COMMENT '通知ID',
    member_id BIGINT NOT NULL COMMENT '成员ID',
    device_id BIGINT COMMENT '设备ID',
    push_channel VARCHAR(50) NOT NULL COMMENT '推送通道（HMS, MIPUSH, OPUSH, VPUSH, FLYME, FCM）',
    push_title VARCHAR(200) COMMENT '推送标题',
    push_content TEXT COMMENT '推送内容',
    push_status TINYINT NOT NULL COMMENT '推送状态（0-待推送，1-推送成功，2-推送失败）',
    push_time DATETIME COMMENT '推送时间',
    response_code VARCHAR(50) COMMENT '响应码',
    response_message TEXT COMMENT '响应消息',
    error_message TEXT COMMENT '错误信息',
    retry_count INT DEFAULT 0 COMMENT '重试次数',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_notification_id (notification_id),
    INDEX idx_member_id (member_id),
    INDEX idx_device_id (device_id),
    INDEX idx_push_status (push_status),
    INDEX idx_push_time (push_time),
    INDEX idx_created_time (created_time),
    FOREIGN KEY (notification_id) REFERENCES notification(id),
    FOREIGN KEY (member_id) REFERENCES family_member(id),
    FOREIGN KEY (device_id) REFERENCES user_device(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='推送日志表';

-- 4. 通知设置表
CREATE TABLE IF NOT EXISTS notification_setting (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    member_id BIGINT NOT NULL UNIQUE COMMENT '成员ID',
    todo_created_enabled TINYINT DEFAULT 1 COMMENT '待办创建通知（0-关闭，1-开启）',
    todo_assigned_enabled TINYINT DEFAULT 1 COMMENT '待办分配通知（0-关闭，1-开启）',
    todo_completed_enabled TINYINT DEFAULT 1 COMMENT '待办完成通知（0-关闭，1-开启）',
    todo_comment_enabled TINYINT DEFAULT 1 COMMENT '待办评论通知（0-关闭，1-开启）',
    todo_due_soon_enabled TINYINT DEFAULT 1 COMMENT '待办即将到期通知（0-关闭，1-开启）',
    purchase_created_enabled TINYINT DEFAULT 1 COMMENT '购置物品创建通知（0-关闭，1-开启）',
    purchase_comment_enabled TINYINT DEFAULT 1 COMMENT '购置物品评论通知（0-关闭，1-开启）',
    purchase_bought_enabled TINYINT DEFAULT 1 COMMENT '购置物品购买通知（0-关闭，1-开启）',
    mention_enabled TINYINT DEFAULT 1 COMMENT '@提及通知（0-关闭，1-开启）',
    push_enabled TINYINT DEFAULT 1 COMMENT '推送通知总开关（0-关闭，1-开启）',
    sound_enabled TINYINT DEFAULT 1 COMMENT '声音提示（0-关闭，1-开启）',
    vibrate_enabled TINYINT DEFAULT 1 COMMENT '震动提示（0-关闭，1-开启）',
    quiet_start_time TIME COMMENT '免打扰开始时间（如22:00:00）',
    quiet_end_time TIME COMMENT '免打扰结束时间（如08:00:00）',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (member_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知设置表';

-- 5. 通知模板表（可选，用于统一管理通知文案）
CREATE TABLE IF NOT EXISTS notification_template (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    type VARCHAR(50) NOT NULL UNIQUE COMMENT '通知类型',
    title_template VARCHAR(200) NOT NULL COMMENT '标题模板（支持占位符，如：{sender}创建了新待办）',
    content_template TEXT NOT NULL COMMENT '内容模板（支持占位符）',
    description VARCHAR(500) COMMENT '模板描述',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知模板表';

-- 插入默认通知模板
INSERT INTO notification_template (type, title_template, content_template, description) VALUES
('TODO_CREATED', '新待办事项', '{sender}创建了待办：{title}', '待办事项创建通知'),
('TODO_ASSIGNED', '待办分配给你', '{sender}将待办"{title}"分配给了你', '待办事项分配通知'),
('TODO_COMPLETED', '待办已完成', '{sender}完成了待办：{title}', '待办事项完成通知'),
('TODO_COMMENT', '待办新评论', '{sender}评论了待办"{title}"：{comment}', '待办事项评论通知'),
('TODO_DUE_SOON', '待办即将到期', '待办"{title}"将在{hours}小时后到期', '待办事项到期提醒'),
('PURCHASE_CREATED', '新购置物品', '{sender}添加了购置物品：{itemName}', '购置物品创建通知'),
('PURCHASE_COMMENT', '购置物品新评论', '{sender}评论了"{itemName}"：{comment}', '购置物品评论通知'),
('PURCHASE_BOUGHT', '物品已购买', '{sender}购买了：{itemName}', '购置物品购买通知'),
('MENTION', '有人@了你', '{sender}在{targetType}中@了你', '@提及通知');

-- 为所有现有用户创建默认通知设置
INSERT INTO notification_setting (member_id)
SELECT id FROM family_member WHERE id NOT IN (SELECT member_id FROM notification_setting);

