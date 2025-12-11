package com.example.son.vo;

import lombok.Data;

/**
 * 待办事项统计视图对象
 */
@Data
public class TodoStatisticsVO {
    
    /**
     * 总待办数
     */
    private Long totalTodos;
    
    /**
     * 待办状态数量
     */
    private Long todoCount;
    
    /**
     * 进行中状态数量
     */
    private Long inProgressCount;
    
    /**
     * 已完成状态数量
     */
    private Long completedCount;
    
    /**
     * 逾期未完成数量
     */
    private Long overdueCount;
    
    /**
     * 高优先级待办数（优先级>=8）
     */
    private Long highPriorityCount;
    
    /**
     * 今日到期数量
     */
    private Long dueTodayCount;
}

