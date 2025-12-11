package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 待办事项实体类
 */
@Data
@TableName("todo_item")
public class TodoItem {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 待办标题
     */
    private String title;
    
    /**
     * 待办描述
     */
    private String description;
    
    /**
     * 状态（0-待办，1-进行中，2-已完成）
     */
    private Integer status;
    
    /**
     * 优先级/权重（数字越大优先级越高）
     */
    private Integer priority;
    
    /**
     * 截止日期
     */
    private LocalDateTime dueDate;
    
    /**
     * 创建人ID
     */
    private Long creatorId;
    
    /**
     * 负责人ID
     */
    private Long assigneeId;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
    
    /**
     * 完成时间
     */
    private LocalDateTime completedTime;
    
    /**
     * 逻辑删除标记（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;
}

