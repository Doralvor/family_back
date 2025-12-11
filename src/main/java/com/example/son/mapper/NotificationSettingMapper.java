package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.NotificationSetting;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 通知设置Mapper接口
 */
@Mapper
public interface NotificationSettingMapper extends BaseMapper<NotificationSetting> {
    
    /**
     * 根据成员ID获取通知设置
     */
    @Select("SELECT * FROM notification_setting WHERE member_id = #{memberId} LIMIT 1")
    NotificationSetting selectByMemberId(@Param("memberId") Long memberId);
}

