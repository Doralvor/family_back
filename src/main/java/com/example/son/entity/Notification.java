package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 通知实体类
 */
@Data
@TableName("notification")
public class Notification {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 接收人ID
     */
    private Long recipientId;
    
    /**
     * 发送人ID（系统通知时为NULL）
     */
    private Long senderId;
    
    /**
     * 通知类型
     * TODO_CREATED - 待办创建
     * TODO_ASSIGNED - 待办分配
     * TODO_COMPLETED - 待办完成
     * TODO_COMMENT - 待办评论
     * TODO_DUE_SOON - 待办即将到期
     * PURCHASE_CREATED - 购置物品创建
     * PURCHASE_COMMENT - 购置物品评论
     * PURCHASE_BOUGHT - 购置物品购买
     * MENTION - @提及
     */
    private String type;
    
    /**
     * 通知标题
     */
    private String title;
    
    /**
     * 通知内容
     */
    private String content;
    
    /**
     * 目标类型（1-购置物品，2-待办事项，3-评论）
     */
    private Integer targetType;
    
    /**
     * 目标ID
     */
    private Long targetId;
    
    /**
     * 是否已读（0-未读，1-已读）
     */
    private Integer isRead;
    
    /**
     * 阅读时间
     */
    private LocalDateTime readTime;
    
    /**
     * 额外数据（JSON格式）
     */
    private String extraData;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
    
    /**
     * 逻辑删除标记（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;
}

