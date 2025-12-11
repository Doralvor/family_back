package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

/**
 * 标记购买请求DTO
 */
@Data
public class MarkPurchaseRequest {
    
    /**
     * 物品ID
     */
    @NotNull(message = "物品ID不能为空")
    private Long itemId;
    
    /**
     * 购买人ID
     */
    @NotNull(message = "购买人ID不能为空")
    private Long purchaserId;
    
    /**
     * 购买数量
     */
    @NotNull(message = "购买数量不能为空")
    @Min(value = 1, message = "购买数量至少为1")
    private Integer quantity;
    
    /**
     * 备注
     */
    private String remark;
}

