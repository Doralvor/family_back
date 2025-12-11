package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.son.entity.UserPreference;
import com.example.son.mapper.UserPreferenceMapper;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户偏好设置服务类
 */
@Service
@RequiredArgsConstructor
public class UserPreferenceService {
    
    private final UserPreferenceMapper userPreferenceMapper;
    
    /**
     * 获取用户偏好设置
     */
    public UserPreference getByMemberId(Long memberId) {
        LambdaQueryWrapper<UserPreference> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserPreference::getMemberId, memberId);
        UserPreference preference = userPreferenceMapper.selectOne(wrapper);
        
        // 如果不存在，创建默认设置
        if (preference == null) {
            preference = new UserPreference();
            preference.setMemberId(memberId);
            preference.setPurchaseViewMode("list");
            preference.setTodoViewMode("list");
            preference.setCreatedTime(LocalDateTime.now());
            preference.setUpdatedTime(LocalDateTime.now());
            userPreferenceMapper.insert(preference);
        }
        
        return preference;
    }
    
    /**
     * 更新购置物品视图模式
     */
    public void updatePurchaseViewMode(Long memberId, String viewMode) {
        UserPreference preference = getByMemberId(memberId);
        preference.setPurchaseViewMode(viewMode);
        preference.setUpdatedTime(LocalDateTime.now());
        userPreferenceMapper.updateById(preference);
    }
    
    /**
     * 更新待办事项视图模式
     */
    public void updateTodoViewMode(Long memberId, String viewMode) {
        UserPreference preference = getByMemberId(memberId);
        preference.setTodoViewMode(viewMode);
        preference.setUpdatedTime(LocalDateTime.now());
        userPreferenceMapper.updateById(preference);
    }
}

