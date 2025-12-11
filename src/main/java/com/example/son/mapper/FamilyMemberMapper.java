package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.FamilyMember;
import org.apache.ibatis.annotations.Mapper;

/**
 * 家庭成员Mapper接口
 */
@Mapper
public interface FamilyMemberMapper extends BaseMapper<FamilyMember> {
}

