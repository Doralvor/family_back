package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户偏好设置实体类
 */
@Data
@TableName("user_preference")
public class UserPreference {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 成员ID
     */
    private Long memberId;
    
    /**
     * 购置物品视图模式（list-列表，card-卡片）
     */
    private String purchaseViewMode;
    
    /**
     * 待办事项视图模式（list-列表，card-卡片）
     */
    private String todoViewMode;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
}

