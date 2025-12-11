package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 购买记录实体类
 */
@Data
@TableName("purchase_record")
public class PurchaseRecord {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 物品ID
     */
    private Long itemId;
    
    /**
     * 购买人ID
     */
    private Long purchaserId;
    
    /**
     * 购买数量
     */
    private Integer quantity;
    
    /**
     * 购买时间
     */
    private LocalDateTime purchaseTime;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 逻辑删除标记（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;
}

