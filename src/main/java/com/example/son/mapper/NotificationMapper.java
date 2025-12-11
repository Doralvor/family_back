package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 通知Mapper接口
 */
@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {
    
    /**
     * 获取用户未读通知数量
     */
    @Select("SELECT COUNT(*) FROM notification WHERE recipient_id = #{recipientId} AND is_read = 0 AND deleted = 0")
    int countUnreadByRecipientId(@Param("recipientId") Long recipientId);
    
    /**
     * 获取用户的通知列表（带发送人信息）
     */
    @Select("SELECT n.*, fm.nickname as sender_nickname, fm.avatar_url as sender_avatar " +
            "FROM notification n " +
            "LEFT JOIN family_member fm ON n.sender_id = fm.id " +
            "WHERE n.recipient_id = #{recipientId} AND n.deleted = 0 " +
            "ORDER BY n.created_time DESC " +
            "LIMIT #{limit} OFFSET #{offset}")
    List<Notification> selectWithSenderInfo(@Param("recipientId") Long recipientId, 
                                            @Param("offset") int offset, 
                                            @Param("limit") int limit);
}

