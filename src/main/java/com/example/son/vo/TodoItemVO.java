package com.example.son.vo;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 待办事项视图对象
 */
@Data
public class TodoItemVO {
    
    /**
     * 主键ID
     */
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
     * 状态描述
     */
    private String statusDesc;
    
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
     * 创建人名称
     */
    private String creatorName;
    
    /**
     * 负责人ID
     */
    private Long assigneeId;
    
    /**
     * 负责人名称
     */
    private String assigneeName;
    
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
     * 评论列表
     */
    private List<CommentVO> comments;
}

