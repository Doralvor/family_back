package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.service.PurchaseRecordService;
import com.example.son.vo.PurchaseRecordVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 购买记录控制器
 */
@Tag(name = "购买记录管理", description = "购买记录相关接口")
@RestController
@RequestMapping("/purchase-records")
@RequiredArgsConstructor
public class PurchaseRecordController {
    
    private final PurchaseRecordService purchaseRecordService;
    
    /**
     * 获取所有购买记录
     */
    @Operation(summary = "获取所有购买记录", description = "获取所有购买记录列表")
    @GetMapping
    public Result<List<PurchaseRecordVO>> getAll() {
        List<PurchaseRecordVO> records = purchaseRecordService.getAll();
        return Result.success(records);
    }
    
    /**
     * 根据物品ID获取购买记录
     */
    @Operation(summary = "根据物品ID获取购买记录", description = "获取某个物品的所有购买记录")
    @GetMapping("/item/{itemId}")
    public Result<List<PurchaseRecordVO>> getByItemId(
            @Parameter(description = "物品ID") @PathVariable Long itemId) {
        List<PurchaseRecordVO> records = purchaseRecordService.getByItemId(itemId);
        return Result.success(records);
    }
    
    /**
     * 根据购买人ID获取购买记录
     */
    @Operation(summary = "根据购买人ID获取购买记录", description = "获取某个成员的所有购买记录")
    @GetMapping("/member/{memberId}")
    public Result<List<PurchaseRecordVO>> getByPurchaserId(
            @Parameter(description = "购买人ID") @PathVariable Long memberId) {
        List<PurchaseRecordVO> records = purchaseRecordService.getByPurchaserId(memberId);
        return Result.success(records);
    }
}

