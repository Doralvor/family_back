package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 评论请求DTO
 */
@Data
public class CommentRequest {
    
    /**
     * 目标类型（1-购置物品，2-待办事项）
     */
    @NotNull(message = "目标类型不能为空")
    private Integer targetType;
    
    /**
     * 目标ID
     */
    @NotNull(message = "目标ID不能为空")
    private Long targetId;
    
    /**
     * 评论内容
     */
    @NotBlank(message = "评论内容不能为空")
    private String content;
    
    /**
     * 评论人ID
     */
    @NotNull(message = "评论人ID不能为空")
    private Long commenterId;
}

