package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.dto.NotificationVO;
import com.example.son.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 通知控制器
 */
@Tag(name = "通知管理", description = "通知相关接口")
@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    
    private final NotificationService notificationService;
    
    /**
     * 获取通知列表
     */
    @Operation(summary = "获取通知列表", description = "分页获取用户的通知列表")
    @GetMapping
    public Result<List<NotificationVO>> getNotifications(
            @Parameter(description = "接收人ID") @RequestParam Long recipientId,
            @Parameter(description = "页码，从1开始") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "20") Integer pageSize) {
        
        List<NotificationVO> notifications = notificationService.getNotifications(recipientId, page, pageSize);
        return Result.success(notifications);
    }
    
    /**
     * 获取未读通知数量
     */
    @Operation(summary = "获取未读通知数量", description = "获取用户的未读通知数量")
    @GetMapping("/unread-count")
    public Result<Map<String, Object>> getUnreadCount(
            @Parameter(description = "接收人ID") @RequestParam Long recipientId) {
        
        int count = notificationService.getUnreadCount(recipientId);
        Map<String, Object> result = new HashMap<>();
        result.put("unreadCount", count);
        return Result.success(result);
    }
    
    /**
     * 标记通知为已读
     */
    @Operation(summary = "标记通知为已读", description = "将指定通知标记为已读")
    @PutMapping("/{notificationId}/read")
    public Result<Void> markAsRead(
            @Parameter(description = "通知ID") @PathVariable Long notificationId,
            @Parameter(description = "接收人ID") @RequestParam Long recipientId) {
        
        boolean success = notificationService.markAsRead(notificationId, recipientId);
        if (success) {
            return Result.success();
        } else {
            return Result.error("标记失败");
        }
    }
    
    /**
     * 标记所有通知为已读
     */
    @Operation(summary = "标记所有通知为已读", description = "将用户的所有未读通知标记为已读")
    @PutMapping("/read-all")
    public Result<Void> markAllAsRead(
            @Parameter(description = "接收人ID") @RequestParam Long recipientId) {
        
        boolean success = notificationService.markAllAsRead(recipientId);
        if (success) {
            return Result.success();
        } else {
            return Result.error("标记失败");
        }
    }
    
    /**
     * 删除通知
     */
    @Operation(summary = "删除通知", description = "删除指定的通知")
    @DeleteMapping("/{notificationId}")
    public Result<Void> deleteNotification(
            @Parameter(description = "通知ID") @PathVariable Long notificationId,
            @Parameter(description = "接收人ID") @RequestParam Long recipientId) {
        
        boolean success = notificationService.deleteNotification(notificationId, recipientId);
        if (success) {
            return Result.success();
        } else {
            return Result.error("删除失败");
        }
    }
}

