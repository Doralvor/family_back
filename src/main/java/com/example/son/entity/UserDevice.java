package com.example.son.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户设备实体类
 */
@Data
@TableName("user_device")
public class UserDevice {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 成员ID
     */
    private Long memberId;
    
    /**
     * 设备类型（ANDROID, IOS）
     */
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
     * 推送Token（各厂商的设备Token）
     */
    private String pushToken;
    
    /**
     * 推送通道（HMS, MIPUSH, OPUSH, VPUSH, FLYME, FCM）
     */
    private String pushChannel;
    
    /**
     * 是否激活（0-未激活，1-激活）
     */
    private Integer isActive;
    
    /**
     * 最后活跃时间
     */
    private LocalDateTime lastActiveTime;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
    
    /**
     * 逻辑删除标记（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;
}

