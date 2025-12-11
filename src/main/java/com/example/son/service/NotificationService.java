package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.example.son.dto.NotificationVO;
import com.example.son.entity.FamilyMember;
import com.example.son.entity.Notification;
import com.example.son.entity.NotificationTemplate;
import com.example.son.enums.NotificationType;
import com.example.son.mapper.FamilyMemberMapper;
import com.example.son.mapper.NotificationMapper;
import com.example.son.mapper.NotificationTemplateMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 通知服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {
    
    private final NotificationMapper notificationMapper;
    private final NotificationTemplateMapper notificationTemplateMapper;
    private final FamilyMemberMapper familyMemberMapper;
    private final PushService pushService;
    
    /**
     * 创建通知
     */
    @Transactional
    public Notification createNotification(Long recipientId, Long senderId, String type, 
                                          Integer targetType, Long targetId, Map<String, Object> params) {
        // 获取通知模板
        NotificationTemplate template = notificationTemplateMapper.selectByType(type);
        if (template == null) {
            log.warn("通知模板不存在: {}", type);
            return null;
        }
        
        // 渲染标题和内容
        String title = renderTemplate(template.getTitleTemplate(), params);
        String content = renderTemplate(template.getContentTemplate(), params);
        
        // 创建通知
        Notification notification = new Notification();
        notification.setRecipientId(recipientId);
        notification.setSenderId(senderId);
        notification.setType(type);
        notification.setTitle(title);
        notification.setContent(content);
        notification.setTargetType(targetType);
        notification.setTargetId(targetId);
        notification.setIsRead(0);
        notification.setCreatedTime(LocalDateTime.now());
        notification.setUpdatedTime(LocalDateTime.now());
        
        notificationMapper.insert(notification);
        
        // 异步发送推送
        pushService.sendPushAsync(notification);
        
        log.info("创建通知成功: recipientId={}, type={}, title={}", recipientId, type, title);
        return notification;
    }
    
    /**
     * 批量创建通知
     */
    @Transactional
    public List<Notification> createNotifications(List<Long> recipientIds, Long senderId, String type,
                                                  Integer targetType, Long targetId, Map<String, Object> params) {
        List<Notification> notifications = new ArrayList<>();
        for (Long recipientId : recipientIds) {
            // 不给自己发通知
            if (recipientId.equals(senderId)) {
                continue;
            }
            Notification notification = createNotification(recipientId, senderId, type, targetType, targetId, params);
            if (notification != null) {
                notifications.add(notification);
            }
        }
        return notifications;
    }
    
    /**
     * 获取用户的通知列表
     */
    public List<NotificationVO> getNotifications(Long recipientId, Integer page, Integer pageSize) {
        int offset = (page - 1) * pageSize;
        List<Notification> notifications = notificationMapper.selectWithSenderInfo(recipientId, offset, pageSize);
        
        return notifications.stream().map(this::convertToVO).collect(Collectors.toList());
    }
    
    /**
     * 获取未读通知数量
     */
    public int getUnreadCount(Long recipientId) {
        return notificationMapper.countUnreadByRecipientId(recipientId);
    }
    
    /**
     * 标记通知为已读
     */
    @Transactional
    public boolean markAsRead(Long notificationId, Long recipientId) {
        LambdaUpdateWrapper<Notification> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Notification::getId, notificationId)
               .eq(Notification::getRecipientId, recipientId)
               .set(Notification::getIsRead, 1)
               .set(Notification::getReadTime, LocalDateTime.now());
        
        int updated = notificationMapper.update(null, wrapper);
        return updated > 0;
    }
    
    /**
     * 标记所有通知为已读
     */
    @Transactional
    public boolean markAllAsRead(Long recipientId) {
        LambdaUpdateWrapper<Notification> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Notification::getRecipientId, recipientId)
               .eq(Notification::getIsRead, 0)
               .set(Notification::getIsRead, 1)
               .set(Notification::getReadTime, LocalDateTime.now());

        int updated = notificationMapper.update(null, wrapper);
        log.info("标记所有通知为已读: recipientId={}, count={}", recipientId, updated);
        return updated > 0;
    }

    /**
     * 删除通知
     */
    @Transactional
    public boolean deleteNotification(Long notificationId, Long recipientId) {
        LambdaQueryWrapper<Notification> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notification::getId, notificationId)
               .eq(Notification::getRecipientId, recipientId);

        int deleted = notificationMapper.delete(wrapper);
        return deleted > 0;
    }

    /**
     * 渲染模板（替换占位符）
     */
    private String renderTemplate(String template, Map<String, Object> params) {
        if (template == null || params == null) {
            return template;
        }

        String result = template;
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            String placeholder = "{" + entry.getKey() + "}";
            String value = entry.getValue() != null ? entry.getValue().toString() : "";
            result = result.replace(placeholder, value);
        }
        return result;
    }

    /**
     * 转换为VO对象
     */
    private NotificationVO convertToVO(Notification notification) {
        NotificationVO vo = new NotificationVO();
        vo.setId(notification.getId());
        vo.setRecipientId(notification.getRecipientId());
        vo.setSenderId(notification.getSenderId());
        vo.setType(notification.getType());
        vo.setTitle(notification.getTitle());
        vo.setContent(notification.getContent());
        vo.setTargetType(notification.getTargetType());
        vo.setTargetId(notification.getTargetId());
        vo.setIsRead(notification.getIsRead());
        vo.setReadTime(notification.getReadTime());
        vo.setExtraData(notification.getExtraData());
        vo.setCreatedTime(notification.getCreatedTime());

        // 设置类型描述
        NotificationType type = NotificationType.fromCode(notification.getType());
        if (type != null) {
            vo.setTypeDesc(type.getDescription());
        }

        // 设置目标类型描述
        if (notification.getTargetType() != null) {
            switch (notification.getTargetType()) {
                case 1 -> vo.setTargetTypeDesc("购置物品");
                case 2 -> vo.setTargetTypeDesc("待办事项");
                case 3 -> vo.setTargetTypeDesc("评论");
            }
        }

        // 设置发送人信息
        if (notification.getSenderId() != null) {
            FamilyMember sender = familyMemberMapper.selectById(notification.getSenderId());
            if (sender != null) {
                vo.setSenderNickname(sender.getNickname());
                vo.setSenderAvatar(sender.getAvatarUrl());
            }
        }

        // 设置时间描述
        vo.setTimeDesc(getTimeDesc(notification.getCreatedTime()));

        return vo;
    }

    /**
     * 获取时间描述（如：刚刚、5分钟前、1小时前）
     */
    private String getTimeDesc(LocalDateTime time) {
        if (time == null) {
            return "";
        }

        Duration duration = Duration.between(time, LocalDateTime.now());
        long seconds = duration.getSeconds();

        if (seconds < 60) {
            return "刚刚";
        } else if (seconds < 3600) {
            return (seconds / 60) + "分钟前";
        } else if (seconds < 86400) {
            return (seconds / 3600) + "小时前";
        } else if (seconds < 2592000) {
            return (seconds / 86400) + "天前";
        } else {
            return time.toLocalDate().toString();
        }
    }
}

