package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;

/**
 * 通知设置请求DTO
 */
@Data
public class NotificationSettingRequest {
    
    /**
     * 成员ID
     */
    @NotNull(message = "成员ID不能为空")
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
}

