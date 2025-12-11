package com.example.son.service;

import com.example.son.entity.Notification;
import com.example.son.entity.PushLog;
import com.example.son.entity.UserDevice;
import com.example.son.mapper.PushLogMapper;
import com.example.son.service.push.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 推送服务类
 */
@Slf4j
@Service
public class PushService {
    
    private final UserDeviceService userDeviceService;
    private final NotificationSettingService notificationSettingService;
    private final PushLogMapper pushLogMapper;
    
    // 各厂商推送适配器
    private final HuaweiPushAdapter huaweiPushAdapter;
    private final XiaomiPushAdapter xiaomiPushAdapter;
    private final OppoPushAdapter oppoPushAdapter;
    private final VivoPushAdapter vivoPushAdapter;
    private final MeizuPushAdapter meizuPushAdapter;
    
    private final Map<String, PushAdapter> adapterMap = new HashMap<>();

    /**
     * 构造器
     */
    public PushService(UserDeviceService userDeviceService,
                      NotificationSettingService notificationSettingService,
                      PushLogMapper pushLogMapper,
                      HuaweiPushAdapter huaweiPushAdapter,
                      XiaomiPushAdapter xiaomiPushAdapter,
                      OppoPushAdapter oppoPushAdapter,
                      VivoPushAdapter vivoPushAdapter,
                      MeizuPushAdapter meizuPushAdapter) {
        this.userDeviceService = userDeviceService;
        this.notificationSettingService = notificationSettingService;
        this.pushLogMapper = pushLogMapper;
        this.huaweiPushAdapter = huaweiPushAdapter;
        this.xiaomiPushAdapter = xiaomiPushAdapter;
        this.oppoPushAdapter = oppoPushAdapter;
        this.vivoPushAdapter = vivoPushAdapter;
        this.meizuPushAdapter = meizuPushAdapter;
    }

    /**
     * 初始化推送适配器映射
     */
    @PostConstruct
    public void init() {
        adapterMap.put("HMS", huaweiPushAdapter);
        adapterMap.put("MIPUSH", xiaomiPushAdapter);
        adapterMap.put("OPUSH", oppoPushAdapter);
        adapterMap.put("VPUSH", vivoPushAdapter);
        adapterMap.put("FLYME", meizuPushAdapter);
    }
    
    /**
     * 异步发送推送
     */
    @Async
    public void sendPushAsync(Notification notification) {
        try {
            // 检查是否应该发送推送
            if (!notificationSettingService.shouldSendNotification(
                    notification.getRecipientId(), notification.getType())) {
                log.info("用户关闭了该类型通知: recipientId={}, type={}", 
                        notification.getRecipientId(), notification.getType());
                return;
            }
            
            // 获取用户的所有激活设备
            List<UserDevice> devices = userDeviceService.getActiveDevices(notification.getRecipientId());
            
            if (devices.isEmpty()) {
                log.warn("用户没有激活的设备: recipientId={}", notification.getRecipientId());
                return;
            }
            
            // 向每个设备发送推送
            for (UserDevice device : devices) {
                sendPushToDevice(notification, device);
            }
            
        } catch (Exception e) {
            log.error("发送推送失败: notificationId={}", notification.getId(), e);
        }
    }
    
    /**
     * 向单个设备发送推送
     */
    private void sendPushToDevice(Notification notification, UserDevice device) {
        PushLog pushLog = new PushLog();
        pushLog.setNotificationId(notification.getId());
        pushLog.setMemberId(device.getMemberId());
        pushLog.setDeviceId(device.getId());
        pushLog.setPushChannel(device.getPushChannel());
        pushLog.setPushTitle(notification.getTitle());
        pushLog.setPushContent(notification.getContent());
        pushLog.setCreatedTime(LocalDateTime.now());
        
        try {
            // 获取对应的推送适配器
            PushAdapter adapter = adapterMap.get(device.getPushChannel());
            
            if (adapter == null) {
                log.warn("不支持的推送通道: {}", device.getPushChannel());
                pushLog.setPushStatus(2); // 失败
                pushLog.setErrorMessage("不支持的推送通道");
                pushLogMapper.insert(pushLog);
                return;
            }
            
            // 发送推送
            PushAdapter.PushResult result = adapter.sendPush(
                    device, 
                    notification.getTitle(), 
                    notification.getContent(), 
                    notification.getExtraData()
            );
            
            // 记录推送结果
            pushLog.setPushTime(LocalDateTime.now());
            if (result.isSuccess()) {
                pushLog.setPushStatus(1); // 成功
                pushLog.setResponseCode(result.getResponseCode());
                pushLog.setResponseMessage(result.getResponseMessage());
                log.info("推送成功: deviceId={}, channel={}", device.getId(), device.getPushChannel());
            } else {
                pushLog.setPushStatus(2); // 失败
                pushLog.setErrorMessage(result.getErrorMessage());
                log.warn("推送失败: deviceId={}, error={}", device.getId(), result.getErrorMessage());
            }
            
        } catch (Exception e) {
            log.error("推送异常: deviceId={}", device.getId(), e);
            pushLog.setPushStatus(2); // 失败
            pushLog.setErrorMessage(e.getMessage());
        } finally {
            pushLog.setUpdatedTime(LocalDateTime.now());
            pushLogMapper.insert(pushLog);
        }
    }
}

