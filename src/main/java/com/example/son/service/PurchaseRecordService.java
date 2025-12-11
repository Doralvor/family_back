package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.son.entity.FamilyMember;
import com.example.son.entity.PurchaseItem;
import com.example.son.entity.PurchaseRecord;
import com.example.son.mapper.PurchaseItemMapper;
import com.example.son.mapper.PurchaseRecordMapper;
import com.example.son.vo.PurchaseRecordVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 购买记录服务类
 */
@Service
@RequiredArgsConstructor
public class PurchaseRecordService {

    private final PurchaseRecordMapper purchaseRecordMapper;
    private final PurchaseItemMapper purchaseItemMapper;
    private final FamilyMemberService familyMemberService;
    
    /**
     * 获取所有购买记录
     */
    public List<PurchaseRecordVO> getAll() {
        LambdaQueryWrapper<PurchaseRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(PurchaseRecord::getPurchaseTime);
        List<PurchaseRecord> records = purchaseRecordMapper.selectList(wrapper);
        return records.stream().map(this::convertToVO).collect(Collectors.toList());
    }
    
    /**
     * 根据物品ID获取购买记录
     */
    public List<PurchaseRecordVO> getByItemId(Long itemId) {
        LambdaQueryWrapper<PurchaseRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PurchaseRecord::getItemId, itemId)
               .orderByDesc(PurchaseRecord::getPurchaseTime);
        List<PurchaseRecord> records = purchaseRecordMapper.selectList(wrapper);
        return records.stream().map(this::convertToVO).collect(Collectors.toList());
    }
    
    /**
     * 根据购买人ID获取购买记录
     */
    public List<PurchaseRecordVO> getByPurchaserId(Long purchaserId) {
        LambdaQueryWrapper<PurchaseRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PurchaseRecord::getPurchaserId, purchaserId)
               .orderByDesc(PurchaseRecord::getPurchaseTime);
        List<PurchaseRecord> records = purchaseRecordMapper.selectList(wrapper);
        return records.stream().map(this::convertToVO).collect(Collectors.toList());
    }
    
    /**
     * 转换为VO对象
     */
    private PurchaseRecordVO convertToVO(PurchaseRecord record) {
        PurchaseRecordVO vo = new PurchaseRecordVO();
        BeanUtils.copyProperties(record, vo);
        
        // 设置物品名称
        PurchaseItem item = purchaseItemMapper.selectById(record.getItemId());
        if (item != null) {
            vo.setItemName(item.getItemName());
        }
        
        // 设置购买人名称
        FamilyMember purchaser = familyMemberService.getById(record.getPurchaserId());
        if (purchaser != null) {
            vo.setPurchaserName(purchaser.getRoleName());
        }
        
        return vo;
    }
}

