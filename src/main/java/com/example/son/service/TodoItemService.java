package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.son.dto.TodoItemRequest;
import com.example.son.entity.Comment;
import com.example.son.entity.FamilyMember;
import com.example.son.entity.TodoItem;
import com.example.son.mapper.CommentMapper;
import com.example.son.mapper.TodoItemMapper;
import com.example.son.vo.CommentVO;
import com.example.son.vo.TodoItemVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 待办事项服务类
 */
@Service
@RequiredArgsConstructor
public class TodoItemService {

    private final TodoItemMapper todoItemMapper;
    private final CommentMapper commentMapper;
    private final FamilyMemberService familyMemberService;
    private final NotificationService notificationService;
    
    /**
     * 创建待办事项
     */
    public TodoItem create(TodoItemRequest request) {
        TodoItem item = new TodoItem();
        BeanUtils.copyProperties(request, item);
        item.setStatus(0); // 默认状态为待办
        item.setCreatedTime(LocalDateTime.now());
        item.setUpdatedTime(LocalDateTime.now());
        todoItemMapper.insert(item);

        // 发送通知
        sendTodoCreatedNotification(item);

        return item;
    }

    /**
     * 发送待办创建通知
     */
    private void sendTodoCreatedNotification(TodoItem item) {
        try {
            FamilyMember creator = familyMemberService.getById(item.getCreatorId());
            if (creator == null) {
                return;
            }

            Map<String, Object> params = new HashMap<>();
            params.put("sender", creator.getNickname());
            params.put("title", item.getTitle());

            // 如果有负责人且不是创建人，发送通知
            if (item.getAssigneeId() != null && !item.getAssigneeId().equals(item.getCreatorId())) {
                notificationService.createNotification(
                    item.getAssigneeId(),
                    item.getCreatorId(),
                    "TODO_ASSIGNED",
                    2,
                    item.getId(),
                    params
                );
            }
        } catch (Exception e) {
            // 通知失败不影响主流程
        }
    }
    
    /**
     * 获取所有待办事项（带评论）
     */
    public List<TodoItemVO> getAllWithComments() {
        LambdaQueryWrapper<TodoItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TodoItem::getPriority)
               .orderByAsc(TodoItem::getDueDate)
               .orderByDesc(TodoItem::getCreatedTime);
        List<TodoItem> items = todoItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 分页获取所有待办事项
     */
    public Page<TodoItemVO> getAllWithCommentsPage(Integer pageNum, Integer pageSize) {
        Page<TodoItem> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<TodoItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TodoItem::getPriority)
               .orderByAsc(TodoItem::getDueDate)
               .orderByDesc(TodoItem::getCreatedTime);
        Page<TodoItem> itemPage = todoItemMapper.selectPage(page, wrapper);

        Page<TodoItemVO> voPage = new Page<>(itemPage.getCurrent(), itemPage.getSize(), itemPage.getTotal());
        List<TodoItemVO> voList = itemPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    /**
     * 根据状态获取待办事项
     */
    public List<TodoItemVO> getByStatus(Integer status) {
        LambdaQueryWrapper<TodoItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TodoItem::getStatus, status)
               .orderByDesc(TodoItem::getPriority)
               .orderByAsc(TodoItem::getDueDate)
               .orderByDesc(TodoItem::getCreatedTime);
        List<TodoItem> items = todoItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 搜索待办事项
     */
    public List<TodoItemVO> search(String keyword, Integer priority) {
        LambdaQueryWrapper<TodoItem> wrapper = new LambdaQueryWrapper<>();

        // 关键词搜索（标题或描述）
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.and(w -> w.like(TodoItem::getTitle, keyword)
                             .or()
                             .like(TodoItem::getDescription, keyword));
        }

        // 优先级筛选
        if (priority != null) {
            wrapper.ge(TodoItem::getPriority, priority);
        }

        wrapper.orderByDesc(TodoItem::getPriority)
               .orderByAsc(TodoItem::getDueDate)
               .orderByDesc(TodoItem::getCreatedTime);

        List<TodoItem> items = todoItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 获取逾期的待办事项
     */
    public List<TodoItemVO> getOverdue() {
        LambdaQueryWrapper<TodoItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.lt(TodoItem::getDueDate, LocalDateTime.now())
               .ne(TodoItem::getStatus, 2) // 未完成的
               .orderByAsc(TodoItem::getDueDate);
        List<TodoItem> items = todoItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 获取某成员的待办事项
     */
    public List<TodoItemVO> getMyTasks(Long memberId) {
        LambdaQueryWrapper<TodoItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TodoItem::getAssigneeId, memberId)
               .orderByDesc(TodoItem::getPriority)
               .orderByAsc(TodoItem::getDueDate)
               .orderByDesc(TodoItem::getCreatedTime);
        List<TodoItem> items = todoItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 更新待办状态
     */
    public void updateStatus(Long id, Integer status) {
        TodoItem item = todoItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("待办事项不存在");
        }

        Integer oldStatus = item.getStatus();
        item.setStatus(status);
        item.setUpdatedTime(LocalDateTime.now());
        if (status == 2) { // 已完成
            item.setCompletedTime(LocalDateTime.now());
        }
        todoItemMapper.updateById(item);

        // 如果状态变为已完成，发送通知
        if (status == 2 && !status.equals(oldStatus)) {
            sendTodoCompletedNotification(item);
        }
    }

    /**
     * 发送待办完成通知
     */
    private void sendTodoCompletedNotification(TodoItem item) {
        try {
            // 通知创建人（如果不是自己完成的）
            if (item.getAssigneeId() != null && !item.getAssigneeId().equals(item.getCreatorId())) {
                FamilyMember assignee = familyMemberService.getById(item.getAssigneeId());
                if (assignee != null) {
                    Map<String, Object> params = new HashMap<>();
                    params.put("sender", assignee.getNickname());
                    params.put("title", item.getTitle());

                    notificationService.createNotification(
                        item.getCreatorId(),
                        item.getAssigneeId(),
                        "TODO_COMPLETED",
                        2,
                        item.getId(),
                        params
                    );
                }
            }
        } catch (Exception e) {
            // 通知失败不影响主流程
        }
    }

    /**
     * 根据ID获取待办事项
     */
    public TodoItemVO getById(Long id) {
        TodoItem item = todoItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("待办事项不存在");
        }
        return convertToVO(item);
    }

    /**
     * 更新待办事项
     */
    public TodoItem update(Long id, TodoItemRequest request) {
        TodoItem item = todoItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("待办事项不存在");
        }

        // 更新字段
        item.setTitle(request.getTitle());
        item.setDescription(request.getDescription());
        item.setPriority(request.getPriority());
        item.setDueDate(request.getDueDate());
        item.setAssigneeId(request.getAssigneeId());
        item.setUpdatedTime(LocalDateTime.now());

        todoItemMapper.updateById(item);
        return item;
    }

    /**
     * 删除待办事项（逻辑删除）
     */
    public void delete(Long id) {
        TodoItem item = todoItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("待办事项不存在");
        }
        todoItemMapper.deleteById(id);
    }

    /**
     * 批量删除待办事项
     */
    public void batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("删除ID列表不能为空");
        }
        todoItemMapper.deleteBatchIds(ids);
    }

    /**
     * 批量完成待办事项
     */
    public void batchComplete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("待办ID列表不能为空");
        }

        for (Long id : ids) {
            TodoItem item = todoItemMapper.selectById(id);
            if (item != null && item.getStatus() != 2) {
                item.setStatus(2);
                item.setCompletedTime(LocalDateTime.now());
                item.setUpdatedTime(LocalDateTime.now());
                todoItemMapper.updateById(item);
            }
        }
    }

    /**
     * 重新分配负责人
     */
    public void reassignAssignee(Long id, Long assigneeId) {
        TodoItem item = todoItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("待办事项不存在");
        }

        Long oldAssigneeId = item.getAssigneeId();
        item.setAssigneeId(assigneeId);
        item.setUpdatedTime(LocalDateTime.now());
        todoItemMapper.updateById(item);

        // 发送重新分配通知
        if (assigneeId != null && !assigneeId.equals(oldAssigneeId)) {
            sendTodoReassignedNotification(item, assigneeId);
        }
    }

    /**
     * 发送重新分配通知
     */
    private void sendTodoReassignedNotification(TodoItem item, Long newAssigneeId) {
        try {
            FamilyMember creator = familyMemberService.getById(item.getCreatorId());
            if (creator != null) {
                Map<String, Object> params = new HashMap<>();
                params.put("sender", creator.getNickname());
                params.put("title", item.getTitle());

                notificationService.createNotification(
                    newAssigneeId,
                    item.getCreatorId(),
                    "TODO_ASSIGNED",
                    2,
                    item.getId(),
                    params
                );
            }
        } catch (Exception e) {
            // 通知失败不影响主流程
        }
    }

    /**
     * 转换为VO对象
     */
    private TodoItemVO convertToVO(TodoItem item) {
        TodoItemVO vo = new TodoItemVO();
        BeanUtils.copyProperties(item, vo);
        
        // 设置状态描述
        vo.setStatusDesc(getStatusDesc(item.getStatus()));
        
        // 设置创建人名称
        FamilyMember creator = familyMemberService.getById(item.getCreatorId());
        if (creator != null) {
            vo.setCreatorName(creator.getRoleName());
        }
        
        // 设置负责人名称
        if (item.getAssigneeId() != null) {
            FamilyMember assignee = familyMemberService.getById(item.getAssigneeId());
            if (assignee != null) {
                vo.setAssigneeName(assignee.getRoleName());
            }
        }
        
        // 获取评论列表
        LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
        commentWrapper.eq(Comment::getTargetType, 2)
                     .eq(Comment::getTargetId, item.getId())
                     .orderByAsc(Comment::getCreatedTime);
        List<Comment> comments = commentMapper.selectList(commentWrapper);
        
        List<CommentVO> commentVOs = comments.stream().map(comment -> {
            CommentVO commentVO = new CommentVO();
            BeanUtils.copyProperties(comment, commentVO);
            FamilyMember commenter = familyMemberService.getById(comment.getCommenterId());
            if (commenter != null) {
                commentVO.setCommenterName(commenter.getRoleName());
            }
            return commentVO;
        }).collect(Collectors.toList());
        
        vo.setComments(commentVOs);
        return vo;
    }
    
    /**
     * 获取状态描述
     */
    private String getStatusDesc(Integer status) {
        switch (status) {
            case 0: return "待办";
            case 1: return "进行中";
            case 2: return "已完成";
            default: return "未知";
        }
    }
}

