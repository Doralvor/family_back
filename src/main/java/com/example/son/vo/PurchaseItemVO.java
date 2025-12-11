package com.example.son.vo;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 购置物品视图对象
 */
@Data
public class PurchaseItemVO {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 物品名称
     */
    private String itemName;

    /**
     * 物品分组/分类
     */
    private String category;

    /**
     * 图标标记（用于前端显示SVG图标）
     * 可选值：衣物/哺乳/清洁/卫生/睡眠/喂养/玩具/安全/出行/健康/护肤/节庆/家庭/自然/其他
     */
    private String iconTag;

    /**
     * 购买理由
     */
    private String purchaseReason;
    
    /**
     * 状态（0-未购买，1-已购买，2-需持续购买）
     */
    private Integer status;
    
    /**
     * 状态描述
     */
    private String statusDesc;
    
    /**
     * 是否持续购买（0-否，1-是）
     */
    private Integer isContinuous;
    
    /**
     * 已购买总数量
     */
    private Integer totalQuantity;
    
    /**
     * 优先级（数字越大优先级越高）
     */
    private Integer priority;
    
    /**
     * 创建人ID
     */
    private Long creatorId;
    
    /**
     * 创建人名称
     */
    private String creatorName;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
    
    /**
     * 评论列表
     */
    private List<CommentVO> comments;
}

