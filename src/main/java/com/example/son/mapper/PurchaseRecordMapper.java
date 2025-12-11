package com.example.son.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.son.entity.PurchaseRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 购买记录Mapper接口
 */
@Mapper
public interface PurchaseRecordMapper extends BaseMapper<PurchaseRecord> {
}

