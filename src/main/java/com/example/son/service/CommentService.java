package com.example.son.service;

import com.example.son.dto.CommentRequest;
import com.example.son.entity.Comment;
import com.example.son.entity.FamilyMember;
import com.example.son.entity.PurchaseItem;
import com.example.son.entity.TodoItem;
import com.example.son.mapper.CommentMapper;
import com.example.son.mapper.PurchaseItemMapper;
import com.example.son.mapper.TodoItemMapper;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 评论服务类
 */
@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentMapper commentMapper;
    private final NotificationService notificationService;
    private final FamilyMemberService familyMemberService;
    private final TodoItemMapper todoItemMapper;
    private final PurchaseItemMapper purchaseItemMapper;

    /**
     * 添加评论
     */
    public Comment addComment(CommentRequest request) {
        Comment comment = new Comment();
        comment.setTargetType(request.getTargetType());
        comment.setTargetId(request.getTargetId());
        comment.setContent(request.getContent());
        comment.setCommenterId(request.getCommenterId());
        comment.setCreatedTime(LocalDateTime.now());
        comment.setUpdatedTime(LocalDateTime.now());
        commentMapper.insert(comment);

        // 发送评论通知
        sendCommentNotification(comment);

        return comment;
    }

    /**
     * 删除评论（逻辑删除）
     */
    public void delete(Long id) {
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        commentMapper.deleteById(id);
    }

    /**
     * 发送评论通知
     */
    private void sendCommentNotification(Comment comment) {
        try {
            FamilyMember commenter = familyMemberService.getById(comment.getCommenterId());
            if (commenter == null) {
                return;
            }

            List<Long> recipientIds = new ArrayList<>();
            Map<String, Object> params = new HashMap<>();
            params.put("sender", commenter.getNickname());
            params.put("comment", comment.getContent());

            String notificationType;

            // 根据目标类型获取相关人员
            if (comment.getTargetType() == 1) {
                // 购置物品评论
                PurchaseItem item = purchaseItemMapper.selectById(comment.getTargetId());
                if (item != null) {
                    params.put("itemName", item.getItemName());
                    recipientIds.add(item.getCreatorId());
                    notificationType = "PURCHASE_COMMENT";
                } else {
                    return;
                }
            } else if (comment.getTargetType() == 2) {
                // 待办事项评论
                TodoItem item = todoItemMapper.selectById(comment.getTargetId());
                if (item != null) {
                    params.put("title", item.getTitle());
                    recipientIds.add(item.getCreatorId());
                    if (item.getAssigneeId() != null) {
                        recipientIds.add(item.getAssigneeId());
                    }
                    notificationType = "TODO_COMMENT";
                } else {
                    return;
                }
            } else {
                return;
            }

            // 发送通知（去重，不给自己发）
            notificationService.createNotifications(
                recipientIds.stream().distinct().toList(),
                comment.getCommenterId(),
                notificationType,
                comment.getTargetType(),
                comment.getTargetId(),
                params
            );

        } catch (Exception e) {
            // 通知失败不影响主流程
        }
    }
}

