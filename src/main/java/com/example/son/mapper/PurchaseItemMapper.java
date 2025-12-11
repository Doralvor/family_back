package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.PurchaseItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 购置物品Mapper接口
 */
@Mapper
public interface PurchaseItemMapper extends BaseMapper<PurchaseItem> {
}

