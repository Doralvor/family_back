package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.service.StatisticsService;
import com.example.son.vo.MemberContributionVO;
import com.example.son.vo.PurchaseStatisticsVO;
import com.example.son.vo.TodoStatisticsVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 统计控制器
 */
@Tag(name = "数据统计", description = "数据统计相关接口")
@RestController
@RequestMapping("/statistics")
@RequiredArgsConstructor
public class StatisticsController {
    
    private final StatisticsService statisticsService;
    
    /**
     * 获取购置物品统计
     */
    @Operation(summary = "获取购置物品统计", description = "获取购置物品的各项统计数据")
    @GetMapping("/purchase")
    public Result<PurchaseStatisticsVO> getPurchaseStatistics() {
        PurchaseStatisticsVO statistics = statisticsService.getPurchaseStatistics();
        return Result.success(statistics);
    }
    
    /**
     * 获取待办事项统计
     */
    @Operation(summary = "获取待办事项统计", description = "获取待办事项的各项统计数据")
    @GetMapping("/todo")
    public Result<TodoStatisticsVO> getTodoStatistics() {
        TodoStatisticsVO statistics = statisticsService.getTodoStatistics();
        return Result.success(statistics);
    }
    
    /**
     * 获取所有成员的贡献度统计
     */
    @Operation(summary = "获取所有成员贡献度", description = "获取所有成员的贡献度统计数据")
    @GetMapping("/member-contributions")
    public Result<List<MemberContributionVO>> getMemberContributions() {
        List<MemberContributionVO> contributions = statisticsService.getMemberContributions();
        return Result.success(contributions);
    }
    
    /**
     * 获取单个成员的贡献度统计
     */
    @Operation(summary = "获取单个成员贡献度", description = "获取指定成员的贡献度统计数据")
    @GetMapping("/member-contribution/{memberId}")
    public Result<MemberContributionVO> getMemberContribution(
            @Parameter(description = "成员ID") @PathVariable Long memberId) {
        MemberContributionVO contribution = statisticsService.getMemberContribution(memberId);
        return Result.success(contribution);
    }
}

