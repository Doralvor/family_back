package com.example.son.vo;

import lombok.Data;

/**
 * 成员贡献度统计视图对象
 */
@Data
public class MemberContributionVO {
    
    /**
     * 成员ID
     */
    private Long memberId;
    
    /**
     * 成员名称
     */
    private String memberName;
    
    /**
     * 创建的购置物品数
     */
    private Long createdPurchaseItems;
    
    /**
     * 购买次数
     */
    private Long purchaseCount;
    
    /**
     * 购买总数量
     */
    private Integer totalPurchaseQuantity;
    
    /**
     * 创建的待办事项数
     */
    private Long createdTodos;
    
    /**
     * 负责的待办事项数
     */
    private Long assignedTodos;
    
    /**
     * 完成的待办事项数
     */
    private Long completedTodos;
    
    /**
     * 发表的评论数
     */
    private Long commentCount;
}

