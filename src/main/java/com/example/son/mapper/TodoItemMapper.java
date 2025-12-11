package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.TodoItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 待办事项Mapper接口
 */
@Mapper
public interface TodoItemMapper extends BaseMapper<TodoItem> {
}

