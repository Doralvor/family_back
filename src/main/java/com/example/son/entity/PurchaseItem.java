package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 购置物品实体类
 */
@Data
@TableName("purchase_item")
public class PurchaseItem {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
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
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
    
    /**
     * 逻辑删除标记（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;
}

