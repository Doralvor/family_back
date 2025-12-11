package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.son.entity.FamilyMember;
import com.example.son.mapper.FamilyMemberMapper;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

/**
 * 家庭成员服务类
 */
@Service
@RequiredArgsConstructor
public class FamilyMemberService {
    
    private final FamilyMemberMapper familyMemberMapper;
    
    /**
     * 通过PIN码登录
     */
    public FamilyMember loginByPinCode(String pinCode) {
        LambdaQueryWrapper<FamilyMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FamilyMember::getPinCode, pinCode);
        return familyMemberMapper.selectOne(wrapper);
    }
    
    /**
     * 根据ID获取家庭成员
     */
    public FamilyMember getById(Long id) {
        return familyMemberMapper.selectById(id);
    }
}

