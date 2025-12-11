package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 购置物品请求DTO
 */
@Data
public class PurchaseItemRequest {
    
    /**
     * 物品名称
     */
    @NotBlank(message = "物品名称不能为空")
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
     * 是否持续购买（0-否，1-是）
     */
    @NotNull(message = "是否持续购买不能为空")
    private Integer isContinuous;
    
    /**
     * 优先级（数字越大优先级越高）
     */
    private Integer priority;
    
    /**
     * 创建人ID
     */
    @NotNull(message = "创建人ID不能为空")
    private Long creatorId;
}

