package com.example.son.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

/**
 * 登录请求DTO
 */
@Data
public class LoginRequest {
    
    /**
     * PIN码
     */
    @NotBlank(message = "PIN码不能为空")
    private String pinCode;
}

