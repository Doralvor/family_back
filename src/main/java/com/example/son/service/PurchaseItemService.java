package com.example.son.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.son.dto.MarkPurchaseRequest;
import com.example.son.dto.PurchaseItemRequest;
import com.example.son.entity.Comment;
import com.example.son.entity.FamilyMember;
import com.example.son.entity.PurchaseItem;
import com.example.son.entity.PurchaseRecord;
import com.example.son.mapper.CommentMapper;
import com.example.son.mapper.PurchaseItemMapper;
import com.example.son.mapper.PurchaseRecordMapper;
import com.example.son.vo.CommentVO;
import com.example.son.vo.PurchaseItemVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 购置物品服务类
 */
@Service
@RequiredArgsConstructor
public class PurchaseItemService {

    private final PurchaseItemMapper purchaseItemMapper;
    private final PurchaseRecordMapper purchaseRecordMapper;
    private final CommentMapper commentMapper;
    private final FamilyMemberService familyMemberService;
    private final NotificationService notificationService;
    
    /**
     * 创建购置物品
     */
    public PurchaseItem create(PurchaseItemRequest request) {
        PurchaseItem item = new PurchaseItem();
        BeanUtils.copyProperties(request, item);
        item.setStatus(request.getIsContinuous() == 1 ? 2 : 0); // 持续购买状态为2，否则为0
        item.setTotalQuantity(0);
        item.setCreatedTime(LocalDateTime.now());
        item.setUpdatedTime(LocalDateTime.now());
        purchaseItemMapper.insert(item);
        return item;
    }
    
    /**
     * 获取所有购置物品（带评论）
     */
    public List<PurchaseItemVO> getAllWithComments() {
        List<PurchaseItem> items = purchaseItemMapper.selectList(null);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 分页获取所有购置物品
     */
    public Page<PurchaseItemVO> getAllWithCommentsPage(Integer pageNum, Integer pageSize) {
        Page<PurchaseItem> page = new Page<>(pageNum, pageSize);
        Page<PurchaseItem> itemPage = purchaseItemMapper.selectPage(page, null);

        Page<PurchaseItemVO> voPage = new Page<>(itemPage.getCurrent(), itemPage.getSize(), itemPage.getTotal());
        List<PurchaseItemVO> voList = itemPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    /**
     * 根据状态获取购置物品
     */
    public List<PurchaseItemVO> getByStatus(Integer status) {
        LambdaQueryWrapper<PurchaseItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PurchaseItem::getStatus, status)
               .orderByDesc(PurchaseItem::getPriority)
               .orderByDesc(PurchaseItem::getCreatedTime);
        List<PurchaseItem> items = purchaseItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 搜索购置物品
     */
    public List<PurchaseItemVO> search(String keyword, String category, Integer priority) {
        LambdaQueryWrapper<PurchaseItem> wrapper = new LambdaQueryWrapper<>();

        // 关键词搜索（物品名称或购买理由）
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.and(w -> w.like(PurchaseItem::getItemName, keyword)
                             .or()
                             .like(PurchaseItem::getPurchaseReason, keyword));
        }

        // 分类筛选
        if (category != null && !category.trim().isEmpty()) {
            wrapper.eq(PurchaseItem::getCategory, category);
        }

        // 优先级筛选
        if (priority != null) {
            wrapper.ge(PurchaseItem::getPriority, priority);
        }

        wrapper.orderByDesc(PurchaseItem::getPriority)
               .orderByDesc(PurchaseItem::getCreatedTime);

        List<PurchaseItem> items = purchaseItemMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 标记购买
     */
    @Transactional
    public void markPurchase(MarkPurchaseRequest request) {
        PurchaseItem item = purchaseItemMapper.selectById(request.getItemId());
        if (item == null) {
            throw new RuntimeException("物品不存在");
        }

        // 创建购买记录
        PurchaseRecord record = new PurchaseRecord();
        record.setItemId(request.getItemId());
        record.setPurchaserId(request.getPurchaserId());
        record.setQuantity(request.getQuantity());
        record.setPurchaseTime(LocalDateTime.now());
        record.setRemark(request.getRemark());
        purchaseRecordMapper.insert(record);

        // 更新物品总数量和状态
        item.setTotalQuantity(item.getTotalQuantity() + request.getQuantity());
        if (item.getIsContinuous() == 0) {
            item.setStatus(1); // 非持续购买的物品标记为已购买
        }
        item.setUpdatedTime(LocalDateTime.now());
        purchaseItemMapper.updateById(item);

        // 发送购买通知
        sendPurchaseBoughtNotification(item, request.getPurchaserId());
    }

    /**
     * 发送购买通知
     */
    private void sendPurchaseBoughtNotification(PurchaseItem item, Long purchaserId) {
        try {
            // 如果购买人不是创建人，通知创建人
            if (!purchaserId.equals(item.getCreatorId())) {
                FamilyMember purchaser = familyMemberService.getById(purchaserId);
                if (purchaser != null) {
                    Map<String, Object> params = new HashMap<>();
                    params.put("sender", purchaser.getNickname());
                    params.put("itemName", item.getItemName());

                    notificationService.createNotification(
                        item.getCreatorId(),
                        purchaserId,
                        "PURCHASE_BOUGHT",
                        1,
                        item.getId(),
                        params
                    );
                }
            }
        } catch (Exception e) {
            // 通知失败不影响主流程
        }
    }
    
    /**
     * 关闭非持续性购买物品
     */
    public void closeItem(Long itemId) {
        PurchaseItem item = purchaseItemMapper.selectById(itemId);
        if (item == null) {
            throw new RuntimeException("物品不存在");
        }
        if (item.getIsContinuous() == 1) {
            throw new RuntimeException("持续购买的物品不能关闭");
        }
        item.setStatus(1); // 标记为已购买
        item.setUpdatedTime(LocalDateTime.now());
        purchaseItemMapper.updateById(item);
    }

    /**
     * 根据ID获取购置物品
     */
    public PurchaseItemVO getById(Long id) {
        PurchaseItem item = purchaseItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("物品不存在");
        }
        return convertToVO(item);
    }

    /**
     * 更新购置物品
     */
    public PurchaseItem update(Long id, PurchaseItemRequest request) {
        PurchaseItem item = purchaseItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("物品不存在");
        }

        // 更新字段
        item.setItemName(request.getItemName());
        item.setCategory(request.getCategory());
        item.setPurchaseReason(request.getPurchaseReason());
        item.setPriority(request.getPriority());

        // 如果持续购买属性改变，需要更新状态
        if (!item.getIsContinuous().equals(request.getIsContinuous())) {
            item.setIsContinuous(request.getIsContinuous());
            item.setStatus(request.getIsContinuous() == 1 ? 2 : item.getStatus());
        }

        item.setUpdatedTime(LocalDateTime.now());
        purchaseItemMapper.updateById(item);
        return item;
    }

    /**
     * 删除购置物品（逻辑删除）
     */
    public void delete(Long id) {
        PurchaseItem item = purchaseItemMapper.selectById(id);
        if (item == null) {
            throw new RuntimeException("物品不存在");
        }
        purchaseItemMapper.deleteById(id);
    }

    /**
     * 批量删除购置物品
     */
    public void batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("删除ID列表不能为空");
        }
        purchaseItemMapper.deleteBatchIds(ids);
    }

    /**
     * 转换为VO对象
     */
    private PurchaseItemVO convertToVO(PurchaseItem item) {
        PurchaseItemVO vo = new PurchaseItemVO();
        BeanUtils.copyProperties(item, vo);
        
        // 设置状态描述
        vo.setStatusDesc(getStatusDesc(item.getStatus()));
        
        // 设置创建人名称
        FamilyMember creator = familyMemberService.getById(item.getCreatorId());
        if (creator != null) {
            vo.setCreatorName(creator.getRoleName());
        }
        
        // 获取评论列表
        LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
        commentWrapper.eq(Comment::getTargetType, 1)
                     .eq(Comment::getTargetId, item.getId())
                     .orderByAsc(Comment::getCreatedTime);
        List<Comment> comments = commentMapper.selectList(commentWrapper);
        
        List<CommentVO> commentVOs = comments.stream().map(comment -> {
            CommentVO commentVO = new CommentVO();
            BeanUtils.copyProperties(comment, commentVO);
            FamilyMember commenter = familyMemberService.getById(comment.getCommenterId());
            if (commenter != null) {
                commentVO.setCommenterName(commenter.getRoleName());
            }
            return commentVO;
        }).collect(Collectors.toList());
        
        vo.setComments(commentVOs);
        return vo;
    }
    
    /**
     * 获取状态描述
     */
    private String getStatusDesc(Integer status) {
        switch (status) {
            case 0: return "未购买";
            case 1: return "已购买";
            case 2: return "需持续购买";
            default: return "未知";
        }
    }
}

