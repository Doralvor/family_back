package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.PushLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 推送日志Mapper接口
 */
@Mapper
public interface PushLogMapper extends BaseMapper<PushLog> {
}

