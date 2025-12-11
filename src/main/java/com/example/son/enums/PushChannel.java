package com.example.son.enums;

import lombok.Getter;

/**
 * 推送通道枚举
 */
@Getter
public enum PushChannel {
    
    HMS("HMS", "华为推送", "HUAWEI"),
    MIPUSH("MIPUSH", "小米推送", "XIAOMI"),
    OPUSH("OPUSH", "OPPO推送", "OPPO"),
    VPUSH("VPUSH", "vivo推送", "VIVO"),
    FLYME("FLYME", "魅族推送", "MEIZU"),
    FCM("FCM", "Google推送", "OTHER");
    
    /**
     * 通道代码
     */
    private final String code;
    
    /**
     * 通道名称
     */
    private final String name;
    
    /**
     * 对应的设备品牌
     */
    private final String brand;
    
    PushChannel(String code, String name, String brand) {
        this.code = code;
        this.name = name;
        this.brand = brand;
    }
    
    /**
     * 根据设备品牌获取推送通道
     */
    public static PushChannel fromBrand(String brand) {
        for (PushChannel channel : values()) {
            if (channel.getBrand().equalsIgnoreCase(brand)) {
                return channel;
            }
        }
        return FCM; // 默认使用FCM
    }
    
    /**
     * 根据代码获取枚举
     */
    public static PushChannel fromCode(String code) {
        for (PushChannel channel : values()) {
            if (channel.getCode().equals(code)) {
                return channel;
            }
        }
        return null;
    }
}

