package com.example.son.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.son.common.Result;
import com.example.son.dto.TodoItemRequest;
import com.example.son.entity.TodoItem;
import com.example.son.service.TodoItemService;
import com.example.son.vo.TodoItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 待办事项控制器
 */
@Tag(name = "待办事项管理", description = "待办事项相关接口")
@RestController
@RequestMapping("/todo-items")
@RequiredArgsConstructor
public class TodoItemController {
    
    private final TodoItemService todoItemService;
    
    /**
     * 创建待办事项
     */
    @Operation(summary = "创建待办事项", description = "添加新的待办事项")
    @PostMapping
    public Result<TodoItem> create(@Validated @RequestBody TodoItemRequest request) {
        TodoItem item = todoItemService.create(request);
        return Result.success(item);
    }
    
    /**
     * 获取所有待办事项
     */
    @Operation(summary = "获取所有待办事项", description = "获取所有待办事项列表（包含评论）")
    @GetMapping
    public Result<List<TodoItemVO>> getAll() {
        List<TodoItemVO> items = todoItemService.getAllWithComments();
        return Result.success(items);
    }

    /**
     * 分页获取所有待办事项
     */
    @Operation(summary = "分页获取所有待办事项", description = "分页获取所有待办事项列表（包含评论）")
    @GetMapping("/page")
    public Result<Page<TodoItemVO>> getAllPage(
            @Parameter(description = "页码，从1开始") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "20") Integer size) {
        Page<TodoItemVO> itemPage = todoItemService.getAllWithCommentsPage(page, size);
        return Result.success(itemPage);
    }

    /**
     * 根据状态获取待办事项
     */
    @Operation(summary = "根据状态获取待办事项", description = "根据状态筛选待办事项（0-待办，1-进行中，2-已完成）")
    @GetMapping("/status/{status}")
    public Result<List<TodoItemVO>> getByStatus(
            @Parameter(description = "状态：0-待办，1-进行中，2-已完成") 
            @PathVariable Integer status) {
        List<TodoItemVO> items = todoItemService.getByStatus(status);
        return Result.success(items);
    }

    /**
     * 搜索待办事项
     */
    @Operation(summary = "搜索待办事项", description = "根据关键词、优先级搜索待办事项")
    @GetMapping("/search")
    public Result<List<TodoItemVO>> search(
            @Parameter(description = "关键词（搜索标题和描述）") @RequestParam(required = false) String keyword,
            @Parameter(description = "最低优先级") @RequestParam(required = false) Integer priority) {
        List<TodoItemVO> items = todoItemService.search(keyword, priority);
        return Result.success(items);
    }

    /**
     * 获取逾期的待办事项
     */
    @Operation(summary = "获取逾期待办", description = "获取所有逾期且未完成的待办事项")
    @GetMapping("/overdue")
    public Result<List<TodoItemVO>> getOverdue() {
        List<TodoItemVO> items = todoItemService.getOverdue();
        return Result.success(items);
    }

    /**
     * 获取某成员的待办事项
     */
    @Operation(summary = "获取我的待办", description = "获取某成员负责的所有待办事项")
    @GetMapping("/my-tasks/{memberId}")
    public Result<List<TodoItemVO>> getMyTasks(
            @Parameter(description = "成员ID") @PathVariable Long memberId) {
        List<TodoItemVO> items = todoItemService.getMyTasks(memberId);
        return Result.success(items);
    }

    /**
     * 根据ID获取待办事项
     */
    @Operation(summary = "获取单个待办事项", description = "根据ID获取待办事项详情")
    @GetMapping("/{id}")
    public Result<TodoItemVO> getById(@PathVariable Long id) {
        TodoItemVO item = todoItemService.getById(id);
        return Result.success(item);
    }

    /**
     * 更新待办事项
     */
    @Operation(summary = "更新待办事项", description = "更新待办事项信息")
    @PutMapping("/{id}")
    public Result<TodoItem> update(
            @PathVariable Long id,
            @Validated @RequestBody TodoItemRequest request) {
        TodoItem item = todoItemService.update(id, request);
        return Result.success(item);
    }

    /**
     * 删除待办事项
     */
    @Operation(summary = "删除待办事项", description = "删除待办事项（逻辑删除）")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        todoItemService.delete(id);
        return Result.success();
    }

    /**
     * 批量删除待办事项
     */
    @Operation(summary = "批量删除待办事项", description = "批量删除多个待办事项（逻辑删除）")
    @DeleteMapping("/batch")
    public Result<Void> batchDelete(@RequestBody List<Long> ids) {
        todoItemService.batchDelete(ids);
        return Result.success();
    }

    /**
     * 批量完成待办事项
     */
    @Operation(summary = "批量完成待办事项", description = "批量将多个待办事项标记为已完成")
    @PutMapping("/batch-complete")
    public Result<Void> batchComplete(@RequestBody List<Long> ids) {
        todoItemService.batchComplete(ids);
        return Result.success();
    }

    /**
     * 重新分配负责人
     */
    @Operation(summary = "重新分配负责人", description = "重新分配待办事项的负责人")
    @PutMapping("/{id}/assignee/{assigneeId}")
    public Result<Void> reassignAssignee(
            @Parameter(description = "待办事项ID") @PathVariable Long id,
            @Parameter(description = "新负责人ID") @PathVariable Long assigneeId) {
        todoItemService.reassignAssignee(id, assigneeId);
        return Result.success();
    }

    /**
     * 更新待办状态
     */
    @Operation(summary = "更新待办状态", description = "更新待办事项的状态")
    @PutMapping("/{id}/status/{status}")
    public Result<Void> updateStatus(
            @Parameter(description = "待办事项ID") @PathVariable Long id,
            @Parameter(description = "状态：0-待办，1-进行中，2-已完成") @PathVariable Integer status) {
        todoItemService.updateStatus(id, status);
        return Result.success();
    }
}

