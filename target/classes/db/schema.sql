-- 家庭协作管理系统数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS family_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE family_management;

-- 1. 家庭成员表
CREATE TABLE IF NOT EXISTS family_member (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    pin_code VARCHAR(10) NOT NULL UNIQUE COMMENT 'PIN码（如1234）',
    role_name VARCHAR(20) NOT NULL COMMENT '角色名称（爸爸、妈妈、爷爷、奶奶、姥爷、姥姥）',
    nickname VARCHAR(50) COMMENT '昵称',
    avatar_url VARCHAR(255) COMMENT '头像URL',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_pin_code (pin_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='家庭成员表';

-- 2. 购置物品表
CREATE TABLE IF NOT EXISTS purchase_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    item_name VARCHAR(100) NOT NULL COMMENT '物品名称',
    purchase_reason TEXT COMMENT '购买理由',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '状态（0-未购买，1-已购买，2-需持续购买）',
    is_continuous TINYINT DEFAULT 0 COMMENT '是否持续购买（0-否，1-是）',
    total_quantity INT DEFAULT 0 COMMENT '已购买总数量',
    priority INT DEFAULT 0 COMMENT '优先级（数字越大优先级越高）',
    creator_id BIGINT NOT NULL COMMENT '创建人ID',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_status (status),
    INDEX idx_creator_id (creator_id),
    INDEX idx_created_time (created_time),
    FOREIGN KEY (creator_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='购置物品表';

-- 3. 购买记录表
CREATE TABLE IF NOT EXISTS purchase_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    item_id BIGINT NOT NULL COMMENT '物品ID',
    purchaser_id BIGINT NOT NULL COMMENT '购买人ID',
    quantity INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    purchase_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '购买时间',
    remark VARCHAR(255) COMMENT '备注',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_item_id (item_id),
    INDEX idx_purchaser_id (purchaser_id),
    INDEX idx_purchase_time (purchase_time),
    FOREIGN KEY (item_id) REFERENCES purchase_item(id),
    FOREIGN KEY (purchaser_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='购买记录表';

-- 4. 待办事项表
CREATE TABLE IF NOT EXISTS todo_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    title VARCHAR(200) NOT NULL COMMENT '待办标题',
    description TEXT COMMENT '待办描述',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '状态（0-待办，1-进行中，2-已完成）',
    priority INT NOT NULL DEFAULT 0 COMMENT '优先级/权重（数字越大优先级越高）',
    due_date DATETIME COMMENT '截止日期',
    creator_id BIGINT NOT NULL COMMENT '创建人ID',
    assignee_id BIGINT COMMENT '负责人ID',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    completed_time DATETIME COMMENT '完成时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_status (status),
    INDEX idx_priority (priority),
    INDEX idx_creator_id (creator_id),
    INDEX idx_assignee_id (assignee_id),
    INDEX idx_due_date (due_date),
    FOREIGN KEY (creator_id) REFERENCES family_member(id),
    FOREIGN KEY (assignee_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='待办事项表';

-- 5. 评论表（通用）
CREATE TABLE IF NOT EXISTS comment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    target_type TINYINT NOT NULL COMMENT '目标类型（1-购置物品，2-待办事项）',
    target_id BIGINT NOT NULL COMMENT '目标ID',
    content TEXT NOT NULL COMMENT '评论内容',
    commenter_id BIGINT NOT NULL COMMENT '评论人ID',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记（0-未删除，1-已删除）',
    INDEX idx_target (target_type, target_id),
    INDEX idx_commenter_id (commenter_id),
    INDEX idx_created_time (created_time),
    FOREIGN KEY (commenter_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评论表';

-- 6. 用户偏好设置表
CREATE TABLE IF NOT EXISTS user_preference (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    member_id BIGINT NOT NULL UNIQUE COMMENT '成员ID',
    purchase_view_mode VARCHAR(20) DEFAULT 'list' COMMENT '购置物品视图模式（list-列表，card-卡片）',
    todo_view_mode VARCHAR(20) DEFAULT 'list' COMMENT '待办事项视图模式（list-列表，card-卡片）',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (member_id) REFERENCES family_member(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户偏好设置表';

