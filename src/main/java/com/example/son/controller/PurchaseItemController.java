package com.example.son.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.son.common.Result;
import com.example.son.dto.MarkPurchaseRequest;
import com.example.son.dto.PurchaseItemRequest;
import com.example.son.entity.PurchaseItem;
import com.example.son.service.PurchaseItemService;
import com.example.son.vo.PurchaseItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 购置物品控制器
 */
@Tag(name = "购置物品管理", description = "购置物品相关接口")
@RestController
@RequestMapping("/purchase-items")
@RequiredArgsConstructor
public class PurchaseItemController {
    
    private final PurchaseItemService purchaseItemService;
    
    /**
     * 创建购置物品
     */
    @Operation(summary = "创建购置物品", description = "添加新的购置物品")
    @PostMapping
    public Result<PurchaseItem> create(@Validated @RequestBody PurchaseItemRequest request) {
        PurchaseItem item = purchaseItemService.create(request);
        return Result.success(item);
    }
    
    /**
     * 获取所有购置物品
     */
    @Operation(summary = "获取所有购置物品", description = "获取所有购置物品列表（包含评论）")
    @GetMapping
    public Result<List<PurchaseItemVO>> getAll() {
        List<PurchaseItemVO> items = purchaseItemService.getAllWithComments();
        return Result.success(items);
    }

    /**
     * 分页获取所有购置物品
     */
    @Operation(summary = "分页获取所有购置物品", description = "分页获取所有购置物品列表（包含评论）")
    @GetMapping("/page")
    public Result<Page<PurchaseItemVO>> getAllPage(
            @Parameter(description = "页码，从1开始") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "20") Integer size) {
        Page<PurchaseItemVO> itemPage = purchaseItemService.getAllWithCommentsPage(page, size);
        return Result.success(itemPage);
    }

    /**
     * 根据状态获取购置物品
     */
    @Operation(summary = "根据状态获取购置物品", description = "根据状态筛选购置物品（0-未购买，1-已购买，2-需持续购买）")
    @GetMapping("/status/{status}")
    public Result<List<PurchaseItemVO>> getByStatus(
            @Parameter(description = "状态：0-未购买，1-已购买，2-需持续购买") 
            @PathVariable Integer status) {
        List<PurchaseItemVO> items = purchaseItemService.getByStatus(status);
        return Result.success(items);
    }

    /**
     * 搜索购置物品
     */
    @Operation(summary = "搜索购置物品", description = "根据关键词、分类、优先级搜索购置物品")
    @GetMapping("/search")
    public Result<List<PurchaseItemVO>> search(
            @Parameter(description = "关键词（搜索物品名称和购买理由）") @RequestParam(required = false) String keyword,
            @Parameter(description = "分类") @RequestParam(required = false) String category,
            @Parameter(description = "最低优先级") @RequestParam(required = false) Integer priority) {
        List<PurchaseItemVO> items = purchaseItemService.search(keyword, category, priority);
        return Result.success(items);
    }

    /**
     * 根据ID获取购置物品
     */
    @Operation(summary = "获取单个购置物品", description = "根据ID获取购置物品详情")
    @GetMapping("/{id}")
    public Result<PurchaseItemVO> getById(@PathVariable Long id) {
        PurchaseItemVO item = purchaseItemService.getById(id);
        return Result.success(item);
    }

    /**
     * 更新购置物品
     */
    @Operation(summary = "更新购置物品", description = "更新购置物品信息")
    @PutMapping("/{id}")
    public Result<PurchaseItem> update(
            @PathVariable Long id,
            @Validated @RequestBody PurchaseItemRequest request) {
        PurchaseItem item = purchaseItemService.update(id, request);
        return Result.success(item);
    }

    /**
     * 删除购置物品
     */
    @Operation(summary = "删除购置物品", description = "删除购置物品（逻辑删除）")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        purchaseItemService.delete(id);
        return Result.success();
    }

    /**
     * 批量删除购置物品
     */
    @Operation(summary = "批量删除购置物品", description = "批量删除多个购置物品（逻辑删除）")
    @DeleteMapping("/batch")
    public Result<Void> batchDelete(@RequestBody List<Long> ids) {
        purchaseItemService.batchDelete(ids);
        return Result.success();
    }

    /**
     * 标记购买
     */
    @Operation(summary = "标记购买", description = "标记物品已购买并记录购买数量")
    @PostMapping("/mark-purchase")
    public Result<Void> markPurchase(@Validated @RequestBody MarkPurchaseRequest request) {
        purchaseItemService.markPurchase(request);
        return Result.success();
    }

    /**
     * 关闭非持续性购买物品
     */
    @Operation(summary = "关闭物品", description = "关闭非持续性购买的物品（改为已购买状态）")
    @PutMapping("/{id}/close")
    public Result<Void> closeItem(@Parameter(description = "物品ID") @PathVariable Long id) {
        purchaseItemService.closeItem(id);
        return Result.success();
    }
}

