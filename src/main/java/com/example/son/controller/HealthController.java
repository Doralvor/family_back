package com.example.son.controller;

import com.example.son.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查和系统信息控制器
 */
@Tag(name = "系统管理", description = "系统健康检查和信息接口")
@RestController
public class HealthController {
    
    /**
     * 根路径欢迎页面
     */
    @Operation(summary = "欢迎页面", description = "API根路径访问")
    @GetMapping("/")
    public Result<Map<String, Object>> welcome() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "家庭协作管理系统API");
        info.put("version", "1.0.0");
        info.put("status", "running");
        info.put("timestamp", LocalDateTime.now());
        info.put("swagger", "/swagger-ui.html");
        info.put("apiDocs", "/v3/api-docs");
        return Result.success(info);
    }
    
    /**
     * 健康检查接口
     */
    @Operation(summary = "健康检查", description = "检查服务是否正常运行")
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", LocalDateTime.now());
        return Result.success(health);
    }
    
    /**
     * API信息接口
     */
    @Operation(summary = "API信息", description = "获取API基本信息")
    @GetMapping("/info")
    public Result<Map<String, Object>> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("application", "家庭协作管理系统");
        info.put("version", "1.0.0");
        info.put("description", "家庭购置物品和待办事项管理系统的后端API");
        info.put("baseUrl", "/family");
        info.put("swagger", "/swagger-ui.html");
        info.put("apiDocs", "/v3/api-docs");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("认证", "POST /auth/login");
        endpoints.put("购置物品", "GET /purchase-items");
        endpoints.put("待办事项", "GET /todo-items");
        endpoints.put("评论", "POST /comments");
        endpoints.put("用户偏好", "GET /preferences/{memberId}");
        info.put("mainEndpoints", endpoints);
        
        return Result.success(info);
    }
}

