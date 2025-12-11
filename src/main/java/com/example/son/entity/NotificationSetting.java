package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 通知设置实体类
 */
@Data
@TableName("notification_setting")
public class NotificationSetting {
    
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
     * 待办创建通知（0-关闭，1-开启）
     */
    private Integer todoCreatedEnabled;
    
    /**
     * 待办分配通知（0-关闭，1-开启）
     */
    private Integer todoAssignedEnabled;
    
    /**
     * 待办完成通知（0-关闭，1-开启）
     */
    private Integer todoCompletedEnabled;
    
    /**
     * 待办评论通知（0-关闭，1-开启）
     */
    private Integer todoCommentEnabled;
    
    /**
     * 待办即将到期通知（0-关闭，1-开启）
     */
    private Integer todoDueSoonEnabled;
    
    /**
     * 购置物品创建通知（0-关闭，1-开启）
     */
    private Integer purchaseCreatedEnabled;
    
    /**
     * 购置物品评论通知（0-关闭，1-开启）
     */
    private Integer purchaseCommentEnabled;
    
    /**
     * 购置物品购买通知（0-关闭，1-开启）
     */
    private Integer purchaseBoughtEnabled;
    
    /**
     * @提及通知（0-关闭，1-开启）
     */
    private Integer mentionEnabled;
    
    /**
     * 推送通知总开关（0-关闭，1-开启）
     */
    private Integer pushEnabled;
    
    /**
     * 声音提示（0-关闭，1-开启）
     */
    private Integer soundEnabled;
    
    /**
     * 震动提示（0-关闭，1-开启）
     */
    private Integer vibrateEnabled;
    
    /**
     * 免打扰开始时间（如22:00:00）
     */
    private LocalTime quietStartTime;
    
    /**
     * 免打扰结束时间（如08:00:00）
     */
    private LocalTime quietEndTime;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
}

