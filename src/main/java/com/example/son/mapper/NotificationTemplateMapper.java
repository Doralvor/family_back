package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.NotificationTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 通知模板Mapper接口
 */
@Mapper
public interface NotificationTemplateMapper extends BaseMapper<NotificationTemplate> {
    
    /**
     * 根据类型获取通知模板
     */
    @Select("SELECT * FROM notification_template WHERE type = #{type} LIMIT 1")
    NotificationTemplate selectByType(@Param("type") String type);
}

