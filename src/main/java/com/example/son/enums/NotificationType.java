package com.example.son.enums;

import lombok.Getter;

/**
 * 通知类型枚举
 */
@Getter
public enum NotificationType {
    
    TODO_CREATED("TODO_CREATED", "待办创建", 2),
    TODO_ASSIGNED("TODO_ASSIGNED", "待办分配", 2),
    TODO_COMPLETED("TODO_COMPLETED", "待办完成", 2),
    TODO_COMMENT("TODO_COMMENT", "待办评论", 2),
    TODO_DUE_SOON("TODO_DUE_SOON", "待办即将到期", 2),
    PURCHASE_CREATED("PURCHASE_CREATED", "购置物品创建", 1),
    PURCHASE_COMMENT("PURCHASE_COMMENT", "购置物品评论", 1),
    PURCHASE_BOUGHT("PURCHASE_BOUGHT", "物品已购买", 1),
    MENTION("MENTION", "@提及", 3);
    
    /**
     * 类型代码
     */
    private final String code;
    
    /**
     * 类型描述
     */
    private final String description;
    
    /**
     * 目标类型（1-购置物品，2-待办事项，3-评论）
     */
    private final Integer targetType;
    
    NotificationType(String code, String description, Integer targetType) {
        this.code = code;
        this.description = description;
        this.targetType = targetType;
    }
    
    /**
     * 根据代码获取枚举
     */
    public static NotificationType fromCode(String code) {
        for (NotificationType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

