package com.example.son.service.push;

import com.example.son.entity.UserDevice;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * OPPO推送适配器
 * 
 * 集成步骤：
 * 1. 在OPPO开放平台注册应用：https://open.oppomobile.com/
 * 2. 添加推送SDK依赖
 * 3. 配置AppKey和AppSecret
 * 4. 实现推送逻辑
 */
@Slf4j
@Component
public class OppoPushAdapter implements PushAdapter {
    
    @Override
    public PushResult sendPush(UserDevice device, String title, String content, String extraData) {
        try {
            log.info("发送OPPO推送: token={}, title={}", device.getPushToken(), title);
            log.warn("OPPO推送未实现，需要集成OPPO Push SDK");
            return new PushResult(false, "OPPO推送未实现");
        } catch (Exception e) {
            log.error("OPPO推送失败", e);
            return new PushResult(false, e.getMessage());
        }
    }
    
    @Override
    public String getChannelName() {
        return "OPUSH";
    }
}

