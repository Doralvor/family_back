package com.example.son.controller;

import com.example.son.common.Result;
import com.example.son.dto.LoginRequest;
import com.example.son.entity.FamilyMember;
import com.example.son.service.FamilyMemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@Tag(name = "认证管理", description = "用户登录相关接口")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final FamilyMemberService familyMemberService;
    
    /**
     * PIN码登录
     */
    @Operation(summary = "PIN码登录", description = "通过PIN码登录系统")
    @PostMapping("/login")
    public Result<FamilyMember> login(@Validated @RequestBody LoginRequest request) {
        FamilyMember member = familyMemberService.loginByPinCode(request.getPinCode());
        if (member == null) {
            return Result.error("PIN码错误");
        }
        return Result.success(member);
    }
}

