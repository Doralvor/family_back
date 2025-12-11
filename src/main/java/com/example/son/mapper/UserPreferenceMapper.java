package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.UserPreference;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户偏好设置Mapper接口
 */
@Mapper
public interface UserPreferenceMapper extends BaseMapper<UserPreference> {
}

