package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 推送日志实体类
 */
@Data
@TableName("push_log")
public class PushLog {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 通知ID
     */
    private Long notificationId;
    
    /**
     * 成员ID
     */
    private Long memberId;
    
    /**
     * 设备ID
     */
    private Long deviceId;
    
    /**
     * 推送通道（HMS, MIPUSH, OPUSH, VPUSH, FLYME, FCM）
     */
    private String pushChannel;
    
    /**
     * 推送标题
     */
    private String pushTitle;
    
    /**
     * 推送内容
     */
    private String pushContent;
    
    /**
     * 推送状态（0-待推送，1-推送成功，2-推送失败）
     */
    private Integer pushStatus;
    
    /**
     * 推送时间
     */
    private LocalDateTime pushTime;
    
    /**
     * 响应码
     */
    private String responseCode;
    
    /**
     * 响应消息
     */
    private String responseMessage;
    
    /**
     * 错误信息
     */
    private String errorMessage;
    
    /**
     * 重试次数
     */
    private Integer retryCount;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
}

