package com.example.son.service.push;

import com.example.son.entity.UserDevice;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * vivo推送适配器
 * 
 * 集成步骤：
 * 1. 在vivo开放平台注册应用：https://dev.vivo.com.cn/
 * 2. 添加推送SDK依赖
 * 3. 配置AppId和AppKey
 * 4. 实现推送逻辑
 */
@Slf4j
@Component
public class VivoPushAdapter implements PushAdapter {
    
    @Override
    public PushResult sendPush(UserDevice device, String title, String content, String extraData) {
        try {
            log.info("发送vivo推送: token={}, title={}", device.getPushToken(), title);
            log.warn("vivo推送未实现，需要集成vivo Push SDK");
            return new PushResult(false, "vivo推送未实现");
        } catch (Exception e) {
            log.error("vivo推送失败", e);
            return new PushResult(false, e.getMessage());
        }
    }
    
    @Override
    public String getChannelName() {
        return "VPUSH";
    }
}

