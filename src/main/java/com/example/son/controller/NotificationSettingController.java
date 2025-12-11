package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.dto.NotificationSettingRequest;
import com.example.son.entity.NotificationSetting;
import com.example.son.service.NotificationSettingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 通知设置控制器
 */
@Tag(name = "通知设置", description = "用户通知偏好设置接口")
@RestController
@RequestMapping("/notification-settings")
@RequiredArgsConstructor
public class NotificationSettingController {
    
    private final NotificationSettingService notificationSettingService;
    
    /**
     * 获取通知设置
     */
    @Operation(summary = "获取通知设置", description = "获取用户的通知偏好设置")
    @GetMapping("/{memberId}")
    public Result<NotificationSetting> getSetting(
            @Parameter(description = "成员ID") @PathVariable Long memberId) {
        
        NotificationSetting setting = notificationSettingService.getSetting(memberId);
        return Result.success(setting);
    }
    
    /**
     * 更新通知设置
     */
    @Operation(summary = "更新通知设置", description = "更新用户的通知偏好设置")
    @PutMapping
    public Result<NotificationSetting> updateSetting(
            @Validated @RequestBody NotificationSettingRequest request) {
        
        NotificationSetting setting = notificationSettingService.updateSetting(request);
        return Result.success(setting);
    }
}

