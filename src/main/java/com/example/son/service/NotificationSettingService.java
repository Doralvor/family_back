package com.example.son.service;

import com.example.son.dto.NotificationSettingRequest;
import com.example.son.entity.NotificationSetting;
import com.example.son.mapper.NotificationSettingMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 通知设置服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationSettingService {
    
    private final NotificationSettingMapper notificationSettingMapper;
    
    /**
     * 获取用户的通知设置
     */
    public NotificationSetting getSetting(Long memberId) {
        NotificationSetting setting = notificationSettingMapper.selectByMemberId(memberId);
        
        // 如果不存在，创建默认设置
        if (setting == null) {
            setting = createDefaultSetting(memberId);
        }
        
        return setting;
    }
    
    /**
     * 更新通知设置
     */
    @Transactional
    public NotificationSetting updateSetting(NotificationSettingRequest request) {
        NotificationSetting setting = notificationSettingMapper.selectByMemberId(request.getMemberId());
        
        if (setting == null) {
            // 创建新设置
            setting = new NotificationSetting();
            setting.setMemberId(request.getMemberId());
            BeanUtils.copyProperties(request, setting);
            setting.setCreatedTime(LocalDateTime.now());
            setting.setUpdatedTime(LocalDateTime.now());
            notificationSettingMapper.insert(setting);
            log.info("创建通知设置: memberId={}", request.getMemberId());
        } else {
            // 更新现有设置
            BeanUtils.copyProperties(request, setting);
            setting.setUpdatedTime(LocalDateTime.now());
            notificationSettingMapper.updateById(setting);
            log.info("更新通知设置: memberId={}", request.getMemberId());
        }
        
        return setting;
    }
    
    /**
     * 检查是否应该发送通知
     */
    public boolean shouldSendNotification(Long memberId, String notificationType) {
        NotificationSetting setting = getSetting(memberId);
        
        // 检查推送总开关
        if (setting.getPushEnabled() == null || setting.getPushEnabled() == 0) {
            return false;
        }
        
        // 检查免打扰时间
        if (isInQuietTime(setting)) {
            return false;
        }
        
        // 检查具体通知类型开关
        return isNotificationTypeEnabled(setting, notificationType);
    }
    
    /**
     * 检查是否在免打扰时间内
     */
    private boolean isInQuietTime(NotificationSetting setting) {
        if (setting.getQuietStartTime() == null || setting.getQuietEndTime() == null) {
            return false;
        }
        
        LocalTime now = LocalTime.now();
        LocalTime start = setting.getQuietStartTime();
        LocalTime end = setting.getQuietEndTime();
        
        // 处理跨天的情况（如22:00-08:00）
        if (start.isBefore(end)) {
            return now.isAfter(start) && now.isBefore(end);
        } else {
            return now.isAfter(start) || now.isBefore(end);
        }
    }
    
    /**
     * 检查具体通知类型是否开启
     */
    private boolean isNotificationTypeEnabled(NotificationSetting setting, String type) {
        return switch (type) {
            case "TODO_CREATED" -> setting.getTodoCreatedEnabled() != null && setting.getTodoCreatedEnabled() == 1;
            case "TODO_ASSIGNED" -> setting.getTodoAssignedEnabled() != null && setting.getTodoAssignedEnabled() == 1;
            case "TODO_COMPLETED" -> setting.getTodoCompletedEnabled() != null && setting.getTodoCompletedEnabled() == 1;
            case "TODO_COMMENT" -> setting.getTodoCommentEnabled() != null && setting.getTodoCommentEnabled() == 1;
            case "TODO_DUE_SOON" -> setting.getTodoDueSoonEnabled() != null && setting.getTodoDueSoonEnabled() == 1;
            case "PURCHASE_CREATED" -> setting.getPurchaseCreatedEnabled() != null && setting.getPurchaseCreatedEnabled() == 1;
            case "PURCHASE_COMMENT" -> setting.getPurchaseCommentEnabled() != null && setting.getPurchaseCommentEnabled() == 1;
            case "PURCHASE_BOUGHT" -> setting.getPurchaseBoughtEnabled() != null && setting.getPurchaseBoughtEnabled() == 1;
            case "MENTION" -> setting.getMentionEnabled() != null && setting.getMentionEnabled() == 1;
            default -> true;
        };
    }
    
    /**
     * 创建默认设置
     */
    private NotificationSetting createDefaultSetting(Long memberId) {
        NotificationSetting setting = new NotificationSetting();
        setting.setMemberId(memberId);
        setting.setTodoCreatedEnabled(1);
        setting.setTodoAssignedEnabled(1);
        setting.setTodoCompletedEnabled(1);
        setting.setTodoCommentEnabled(1);
        setting.setTodoDueSoonEnabled(1);
        setting.setPurchaseCreatedEnabled(1);
        setting.setPurchaseCommentEnabled(1);
        setting.setPurchaseBoughtEnabled(1);
        setting.setMentionEnabled(1);
        setting.setPushEnabled(1);
        setting.setSoundEnabled(1);
        setting.setVibrateEnabled(1);
        setting.setCreatedTime(LocalDateTime.now());
        setting.setUpdatedTime(LocalDateTime.now());
        
        notificationSettingMapper.insert(setting);
        log.info("创建默认通知设置: memberId={}", memberId);
        return setting;
    }
}

