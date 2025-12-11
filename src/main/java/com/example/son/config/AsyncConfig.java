package com.example.son.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 异步配置
 * 启用Spring异步支持，用于异步发送推送通知
 */
@Configuration
@EnableAsync
public class AsyncConfig {
}

