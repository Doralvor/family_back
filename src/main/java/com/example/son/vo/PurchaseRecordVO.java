package com.example.son.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 购买记录视图对象
 */
@Data
public class PurchaseRecordVO {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 物品ID
     */
    private Long itemId;
    
    /**
     * 物品名称
     */
    private String itemName;
    
    /**
     * 购买人ID
     */
    private Long purchaserId;
    
    /**
     * 购买人名称
     */
    private String purchaserName;
    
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
}

