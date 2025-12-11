package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.UserDevice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 用户设备Mapper接口
 */
@Mapper
public interface UserDeviceMapper extends BaseMapper<UserDevice> {
    
    /**
     * 获取用户的所有激活设备
     */
    @Select("SELECT * FROM user_device WHERE member_id = #{memberId} AND is_active = 1 AND deleted = 0")
    List<UserDevice> selectActiveDevicesByMemberId(@Param("memberId") Long memberId);
    
    /**
     * 根据推送Token查找设备
     */
    @Select("SELECT * FROM user_device WHERE push_token = #{pushToken} AND deleted = 0 LIMIT 1")
    UserDevice selectByPushToken(@Param("pushToken") String pushToken);
}

