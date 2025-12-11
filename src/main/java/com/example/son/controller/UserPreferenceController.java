package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.entity.UserPreference;
import com.example.son.service.UserPreferenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户偏好设置控制器
 */
@Tag(name = "用户偏好设置", description = "用户偏好设置相关接口")
@RestController
@RequestMapping("/preferences")
@RequiredArgsConstructor
public class UserPreferenceController {
    
    private final UserPreferenceService userPreferenceService;
    
    /**
     * 获取用户偏好设置
     */
    @Operation(summary = "获取用户偏好设置", description = "获取指定用户的偏好设置")
    @GetMapping("/{memberId}")
    public Result<UserPreference> getPreference(
            @Parameter(description = "成员ID") @PathVariable Long memberId) {
        UserPreference preference = userPreferenceService.getByMemberId(memberId);
        return Result.success(preference);
    }
    
    /**
     * 更新购置物品视图模式
     */
    @Operation(summary = "更新购置物品视图模式", description = "更新购置物品的视图模式（list或card）")
    @PutMapping("/{memberId}/purchase-view-mode/{viewMode}")
    public Result<Void> updatePurchaseViewMode(
            @Parameter(description = "成员ID") @PathVariable Long memberId,
            @Parameter(description = "视图模式：list或card") @PathVariable String viewMode) {
        userPreferenceService.updatePurchaseViewMode(memberId, viewMode);
        return Result.success();
    }
    
    /**
     * 更新待办事项视图模式
     */
    @Operation(summary = "更新待办事项视图模式", description = "更新待办事项的视图模式（list或card）")
    @PutMapping("/{memberId}/todo-view-mode/{viewMode}")
    public Result<Void> updateTodoViewMode(
            @Parameter(description = "成员ID") @PathVariable Long memberId,
            @Parameter(description = "视图模式：list或card") @PathVariable String viewMode) {
        userPreferenceService.updateTodoViewMode(memberId, viewMode);
        return Result.success();
    }
}

