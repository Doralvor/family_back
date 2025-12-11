package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.dto.DeviceRegisterRequest;
import com.example.son.entity.UserDevice;
import com.example.son.service.UserDeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 设备管理控制器
 */
@Tag(name = "设备管理", description = "用户设备和推送Token管理接口")
@RestController
@RequestMapping("/devices")
@RequiredArgsConstructor
public class DeviceController {
    
    private final UserDeviceService userDeviceService;
    
    /**
     * 注册设备
     */
    @Operation(summary = "注册设备", description = "注册或更新用户设备信息和推送Token")
    @PostMapping("/register")
    public Result<UserDevice> registerDevice(@Validated @RequestBody DeviceRegisterRequest request) {
        UserDevice device = userDeviceService.registerDevice(request);
        return Result.success(device);
    }
    
    /**
     * 注销设备
     */
    @Operation(summary = "注销设备", description = "注销设备，停止接收推送")
    @PostMapping("/unregister")
    public Result<Void> unregisterDevice(
            @Parameter(description = "推送Token") @RequestParam String pushToken) {
        
        boolean success = userDeviceService.unregisterDevice(pushToken);
        if (success) {
            return Result.success();
        } else {
            return Result.error("注销失败");
        }
    }
    
    /**
     * 获取用户的设备列表
     */
    @Operation(summary = "获取设备列表", description = "获取用户的所有激活设备")
    @GetMapping
    public Result<List<UserDevice>> getDevices(
            @Parameter(description = "成员ID") @RequestParam Long memberId) {
        
        List<UserDevice> devices = userDeviceService.getActiveDevices(memberId);
        return Result.success(devices);
    }
}

