package com.example.son.enums;

import lombok.Getter;

/**
 * 购置物品图标标记枚举
 * 用于前端展示对应的SVG图标
 * 注意：这是图标标记，不是物品分类
 */
@Getter
public enum IconTag {
    
    /**
     * 衣物
     */
    CLOTHING("衣物", "clothing"),
    
    /**
     * 哺乳
     */
    FEEDING("哺乳", "feeding"),
    
    /**
     * 清洁
     */
    CLEANING("清洁", "cleaning"),
    
    /**
     * 卫生
     */
    HYGIENE("卫生", "hygiene"),
    
    /**
     * 睡眠
     */
    SLEEP("睡眠", "sleep"),
    
    /**
     * 喂养
     */
    NUTRITION("喂养", "nutrition"),
    
    /**
     * 玩具
     */
    TOYS("玩具", "toys"),
    
    /**
     * 安全
     */
    SAFETY("安全", "safety"),
    
    /**
     * 出行
     */
    TRAVEL("出行", "travel"),
    
    /**
     * 健康
     */
    HEALTH("健康", "health"),
    
    /**
     * 护肤
     */
    SKINCARE("护肤", "skincare"),
    
    /**
     * 节庆
     */
    FESTIVAL("节庆", "festival"),
    
    /**
     * 家庭
     */
    FAMILY("家庭", "family"),
    
    /**
     * 自然
     */
    NATURE("自然", "nature"),
    
    /**
     * 其他
     */
    OTHER("其他", "other");
    
    /**
     * 图标标记名称（中文）
     */
    private final String displayName;

    /**
     * 图标代码（英文，用于前端SVG图标匹配）
     */
    private final String code;

    IconTag(String displayName, String code) {
        this.displayName = displayName;
        this.code = code;
    }

    /**
     * 根据显示名称获取枚举
     */
    public static IconTag fromDisplayName(String displayName) {
        for (IconTag tag : values()) {
            if (tag.displayName.equals(displayName)) {
                return tag;
            }
        }
        return OTHER; // 默认返回"其他"
    }

    /**
     * 根据代码获取枚举
     */
    public static IconTag fromCode(String code) {
        for (IconTag tag : values()) {
            if (tag.code.equalsIgnoreCase(code)) {
                return tag;
            }
        }
        return OTHER; // 默认返回"其他"
    }
    
    /**
     * 验证图标标记名称是否有效
     */
    public static boolean isValid(String displayName) {
        if (displayName == null || displayName.trim().isEmpty()) {
            return false;
        }
        for (IconTag tag : values()) {
            if (tag.displayName.equals(displayName)) {
                return true;
            }
        }
        return false;
    }
}

