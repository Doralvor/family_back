package com.example.son.vo;

import lombok.Data;

/**
 * 购置物品统计视图对象
 */
@Data
public class PurchaseStatisticsVO {
    
    /**
     * 总物品数
     */
    private Long totalItems;
    
    /**
     * 未购买数量
     */
    private Long unpurchasedCount;
    
    /**
     * 已购买数量
     */
    private Long purchasedCount;
    
    /**
     * 持续购买数量
     */
    private Long continuousCount;
    
    /**
     * 高优先级物品数（优先级>=8）
     */
    private Long highPriorityCount;
    
    /**
     * 总购买记录数
     */
    private Long totalPurchaseRecords;
    
    /**
     * 总购买数量
     */
    private Integer totalQuantity;
}

