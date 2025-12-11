package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.dto.CommentRequest;
import com.example.son.entity.Comment;
import com.example.son.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 评论控制器
 */
@Tag(name = "评论管理", description = "评论相关接口")
@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {
    
    private final CommentService commentService;
    
    /**
     * 添加评论
     */
    @Operation(summary = "添加评论", description = "为购置物品或待办事项添加评论")
    @PostMapping
    public Result<Comment> addComment(@Validated @RequestBody CommentRequest request) {
        Comment comment = commentService.addComment(request);
        return Result.success(comment);
    }

    /**
     * 删除评论
     */
    @Operation(summary = "删除评论", description = "删除评论（逻辑删除）")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return Result.success();
    }
}

