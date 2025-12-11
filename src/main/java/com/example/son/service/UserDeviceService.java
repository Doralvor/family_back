package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.example.son.dto.DeviceRegisterRequest;
import com.example.son.entity.UserDevice;
import com.example.son.mapper.UserDeviceMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户设备服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserDeviceService {
    
    private final UserDeviceMapper userDeviceMapper;
    
    /**
     * 注册或更新设备
     */
    @Transactional
    public UserDevice registerDevice(DeviceRegisterRequest request) {
        // 查找是否已存在该设备
        UserDevice existingDevice = userDeviceMapper.selectByPushToken(request.getPushToken());
        
        if (existingDevice != null) {
            // 更新现有设备信息
            existingDevice.setMemberId(request.getMemberId());
            existingDevice.setDeviceType(request.getDeviceType());
            existingDevice.setDeviceBrand(request.getDeviceBrand());
            existingDevice.setDeviceModel(request.getDeviceModel());
            existingDevice.setOsVersion(request.getOsVersion());
            existingDevice.setAppVersion(request.getAppVersion());
            existingDevice.setPushChannel(request.getPushChannel());
            existingDevice.setIsActive(1);
            existingDevice.setLastActiveTime(LocalDateTime.now());
            existingDevice.setUpdatedTime(LocalDateTime.now());
            
            userDeviceMapper.updateById(existingDevice);
            log.info("更新设备信息: deviceId={}, memberId={}", existingDevice.getId(), request.getMemberId());
            return existingDevice;
        } else {
            // 创建新设备
            UserDevice device = new UserDevice();
            BeanUtils.copyProperties(request, device);
            device.setIsActive(1);
            device.setLastActiveTime(LocalDateTime.now());
            device.setCreatedTime(LocalDateTime.now());
            device.setUpdatedTime(LocalDateTime.now());
            
            userDeviceMapper.insert(device);
            log.info("注册新设备: deviceId={}, memberId={}", device.getId(), request.getMemberId());
            return device;
        }
    }
    
    /**
     * 注销设备
     */
    @Transactional
    public boolean unregisterDevice(String pushToken) {
        LambdaUpdateWrapper<UserDevice> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(UserDevice::getPushToken, pushToken)
               .set(UserDevice::getIsActive, 0)
               .set(UserDevice::getUpdatedTime, LocalDateTime.now());
        
        int updated = userDeviceMapper.update(null, wrapper);
        log.info("注销设备: pushToken={}, success={}", pushToken, updated > 0);
        return updated > 0;
    }
    
    /**
     * 获取用户的所有激活设备
     */
    public List<UserDevice> getActiveDevices(Long memberId) {
        return userDeviceMapper.selectActiveDevicesByMemberId(memberId);
    }
    
    /**
     * 更新设备活跃时间
     */
    @Transactional
    public void updateActiveTime(String pushToken) {
        LambdaUpdateWrapper<UserDevice> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(UserDevice::getPushToken, pushToken)
               .set(UserDevice::getLastActiveTime, LocalDateTime.now())
               .set(UserDevice::getUpdatedTime, LocalDateTime.now());
        
        userDeviceMapper.update(null, wrapper);
    }
}

