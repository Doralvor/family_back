package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 待办事项请求DTO
 */
@Data
public class TodoItemRequest {
    
    /**
     * 待办标题
     */
    @NotBlank(message = "待办标题不能为空")
    private String title;
    
    /**
     * 待办描述
     */
    private String description;
    
    /**
     * 优先级/权重（数字越大优先级越高）
     */
    @NotNull(message = "优先级不能为空")
    private Integer priority;
    
    /**
     * 截止日期
     */
    private LocalDateTime dueDate;
    
    /**
     * 创建人ID
     */
    @NotNull(message = "创建人ID不能为空")
    private Long creatorId;
    
    /**
     * 负责人ID
     */
    private Long assigneeId;
}

