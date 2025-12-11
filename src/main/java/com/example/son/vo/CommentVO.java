package com.example.son.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 评论视图对象
 */
@Data
public class CommentVO {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 评论内容
     */
    private String content;
    
    /**
     * 评论人ID
     */
    private Long commenterId;
    
    /**
     * 评论人名称
     */
    private String commenterName;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
}

