package com.example.son.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 通知视图对象VO
 */
@Data
public class NotificationVO {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 接收人ID
     */
    private Long recipientId;
    
    /**
     * 接收人昵称
     */
    private String recipientNickname;
    
    /**
     * 发送人ID
     */
    private Long senderId;
    
    /**
     * 发送人昵称
     */
    private String senderNickname;
    
    /**
     * 发送人头像
     */
    private String senderAvatar;
    
    /**
     * 通知类型
     */
    private String type;
    
    /**
     * 通知类型描述
     */
    private String typeDesc;
    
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
     * 目标类型描述
     */
    private String targetTypeDesc;
    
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
     * 额外数据
     */
    private String extraData;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 时间描述（如：刚刚、5分钟前、1小时前）
     */
    private String timeDesc;
}

