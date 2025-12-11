package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.son.entity.*;
import com.example.son.mapper.*;
import com.example.son.vo.MemberContributionVO;
import com.example.son.vo.PurchaseStatisticsVO;
import com.example.son.vo.TodoStatisticsVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 统计服务类
 */
@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final PurchaseItemMapper purchaseItemMapper;
    private final PurchaseRecordMapper purchaseRecordMapper;
    private final TodoItemMapper todoItemMapper;
    private final CommentMapper commentMapper;
    private final FamilyMemberMapper familyMemberMapper;
    
    /**
     * 获取购置物品统计
     */
    public PurchaseStatisticsVO getPurchaseStatistics() {
        PurchaseStatisticsVO vo = new PurchaseStatisticsVO();
        
        // 总物品数
        vo.setTotalItems(purchaseItemMapper.selectCount(null));
        
        // 未购买数量（状态=0）
        LambdaQueryWrapper<PurchaseItem> unpurchasedWrapper = new LambdaQueryWrapper<>();
        unpurchasedWrapper.eq(PurchaseItem::getStatus, 0);
        vo.setUnpurchasedCount(purchaseItemMapper.selectCount(unpurchasedWrapper));
        
        // 已购买数量（状态=1）
        LambdaQueryWrapper<PurchaseItem> purchasedWrapper = new LambdaQueryWrapper<>();
        purchasedWrapper.eq(PurchaseItem::getStatus, 1);
        vo.setPurchasedCount(purchaseItemMapper.selectCount(purchasedWrapper));
        
        // 持续购买数量（状态=2）
        LambdaQueryWrapper<PurchaseItem> continuousWrapper = new LambdaQueryWrapper<>();
        continuousWrapper.eq(PurchaseItem::getStatus, 2);
        vo.setContinuousCount(purchaseItemMapper.selectCount(continuousWrapper));
        
        // 高优先级物品数（优先级>=8）
        LambdaQueryWrapper<PurchaseItem> highPriorityWrapper = new LambdaQueryWrapper<>();
        highPriorityWrapper.ge(PurchaseItem::getPriority, 8);
        vo.setHighPriorityCount(purchaseItemMapper.selectCount(highPriorityWrapper));
        
        // 总购买记录数
        vo.setTotalPurchaseRecords(purchaseRecordMapper.selectCount(null));
        
        // 总购买数量
        List<PurchaseRecord> records = purchaseRecordMapper.selectList(null);
        int totalQuantity = records.stream().mapToInt(PurchaseRecord::getQuantity).sum();
        vo.setTotalQuantity(totalQuantity);
        
        return vo;
    }
    
    /**
     * 获取待办事项统计
     */
    public TodoStatisticsVO getTodoStatistics() {
        TodoStatisticsVO vo = new TodoStatisticsVO();
        
        // 总待办数
        vo.setTotalTodos(todoItemMapper.selectCount(null));
        
        // 待办状态数量（状态=0）
        LambdaQueryWrapper<TodoItem> todoWrapper = new LambdaQueryWrapper<>();
        todoWrapper.eq(TodoItem::getStatus, 0);
        vo.setTodoCount(todoItemMapper.selectCount(todoWrapper));
        
        // 进行中状态数量（状态=1）
        LambdaQueryWrapper<TodoItem> inProgressWrapper = new LambdaQueryWrapper<>();
        inProgressWrapper.eq(TodoItem::getStatus, 1);
        vo.setInProgressCount(todoItemMapper.selectCount(inProgressWrapper));
        
        // 已完成状态数量（状态=2）
        LambdaQueryWrapper<TodoItem> completedWrapper = new LambdaQueryWrapper<>();
        completedWrapper.eq(TodoItem::getStatus, 2);
        vo.setCompletedCount(todoItemMapper.selectCount(completedWrapper));
        
        // 逾期未完成数量
        LambdaQueryWrapper<TodoItem> overdueWrapper = new LambdaQueryWrapper<>();
        overdueWrapper.lt(TodoItem::getDueDate, LocalDateTime.now())
                     .ne(TodoItem::getStatus, 2);
        vo.setOverdueCount(todoItemMapper.selectCount(overdueWrapper));
        
        // 高优先级待办数（优先级>=8）
        LambdaQueryWrapper<TodoItem> highPriorityWrapper = new LambdaQueryWrapper<>();
        highPriorityWrapper.ge(TodoItem::getPriority, 8);
        vo.setHighPriorityCount(todoItemMapper.selectCount(highPriorityWrapper));
        
        // 今日到期数量
        LocalDateTime startOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        LambdaQueryWrapper<TodoItem> dueTodayWrapper = new LambdaQueryWrapper<>();
        dueTodayWrapper.between(TodoItem::getDueDate, startOfDay, endOfDay)
                      .ne(TodoItem::getStatus, 2);
        vo.setDueTodayCount(todoItemMapper.selectCount(dueTodayWrapper));
        
        return vo;
    }
    
    /**
     * 获取所有成员的贡献度统计
     */
    public List<MemberContributionVO> getMemberContributions() {
        List<FamilyMember> members = familyMemberMapper.selectList(null);
        List<MemberContributionVO> contributions = new ArrayList<>();
        
        for (FamilyMember member : members) {
            MemberContributionVO vo = getMemberContribution(member.getId());
            vo.setMemberId(member.getId());
            vo.setMemberName(member.getRoleName());
            contributions.add(vo);
        }
        
        return contributions;
    }
    
    /**
     * 获取单个成员的贡献度统计
     */
    public MemberContributionVO getMemberContribution(Long memberId) {
        MemberContributionVO vo = new MemberContributionVO();
        
        // 创建的购置物品数
        LambdaQueryWrapper<PurchaseItem> createdPurchaseWrapper = new LambdaQueryWrapper<>();
        createdPurchaseWrapper.eq(PurchaseItem::getCreatorId, memberId);
        vo.setCreatedPurchaseItems(purchaseItemMapper.selectCount(createdPurchaseWrapper));
        
        // 购买次数和总数量
        LambdaQueryWrapper<PurchaseRecord> purchaseWrapper = new LambdaQueryWrapper<>();
        purchaseWrapper.eq(PurchaseRecord::getPurchaserId, memberId);
        List<PurchaseRecord> records = purchaseRecordMapper.selectList(purchaseWrapper);
        vo.setPurchaseCount((long) records.size());
        int totalQuantity = records.stream().mapToInt(PurchaseRecord::getQuantity).sum();
        vo.setTotalPurchaseQuantity(totalQuantity);
        
        // 创建的待办事项数
        LambdaQueryWrapper<TodoItem> createdTodoWrapper = new LambdaQueryWrapper<>();
        createdTodoWrapper.eq(TodoItem::getCreatorId, memberId);
        vo.setCreatedTodos(todoItemMapper.selectCount(createdTodoWrapper));
        
        // 负责的待办事项数
        LambdaQueryWrapper<TodoItem> assignedWrapper = new LambdaQueryWrapper<>();
        assignedWrapper.eq(TodoItem::getAssigneeId, memberId);
        vo.setAssignedTodos(todoItemMapper.selectCount(assignedWrapper));
        
        // 完成的待办事项数
        LambdaQueryWrapper<TodoItem> completedWrapper = new LambdaQueryWrapper<>();
        completedWrapper.eq(TodoItem::getAssigneeId, memberId)
                       .eq(TodoItem::getStatus, 2);
        vo.setCompletedTodos(todoItemMapper.selectCount(completedWrapper));
        
        // 发表的评论数
        LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
        commentWrapper.eq(Comment::getCommenterId, memberId);
        vo.setCommentCount(commentMapper.selectCount(commentWrapper));
        
        return vo;
    }
}

