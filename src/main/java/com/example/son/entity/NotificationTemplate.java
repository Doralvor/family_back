package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 通知模板实体类
 */
@Data
@TableName("notification_template")
public class NotificationTemplate {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 通知类型
     */
    private String type;
    
    /**
     * 标题模板（支持占位符，如：{sender}创建了新待办）
     */
    private String titleTemplate;
    
    /**
     * 内容模板（支持占位符）
     */
    private String contentTemplate;
    
    /**
     * 模板描述
     */
    private String description;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
}

