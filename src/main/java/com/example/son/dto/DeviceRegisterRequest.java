package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 设备注册请求DTO
 */
@Data
public class DeviceRegisterRequest {
    
    /**
     * 成员ID
     */
    @NotNull(message = "成员ID不能为空")
    private Long memberId;
    
    /**
     * 设备类型（ANDROID, IOS）
     */
    @NotBlank(message = "设备类型不能为空")
    private String deviceType;
    
    /**
     * 设备品牌（HUAWEI, XIAOMI, OPPO, VIVO, MEIZU, OTHER）
     */
    private String deviceBrand;
    
    /**
     * 设备型号
     */
    private String deviceModel;
    
    /**
     * 操作系统版本
     */
    private String osVersion;
    
    /**
     * 应用版本
     */
    private String appVersion;
    
    /**
     * 推送Token
     */
    @NotBlank(message = "推送Token不能为空")
    private String pushToken;
    
    /**
     * 推送通道（HMS, MIPUSH, OPUSH, VPUSH, FLYME, FCM）
     */
    @NotBlank(message = "推送通道不能为空")
    private String pushChannel;
}

