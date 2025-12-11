# 功能缺失清单（快速查阅版）

> 📅 生成时间: 2025-12-11  
> 📊 系统完成度: **60%**  
> ⚠️ 生产就绪: **不建议**（安全性不足）

---

## 🔴 P0 - 立即处理（核心功能缺失）

### 1. 购置物品管理
- [ ] `PUT /purchase-items/{id}` - 更新物品信息
- [ ] `DELETE /purchase-items/{id}` - 删除物品
- [ ] `GET /purchase-items/{id}` - 获取单个物品详情

### 2. 待办事项管理
- [ ] `PUT /todo-items/{id}` - 更新待办信息
- [ ] `DELETE /todo-items/{id}` - 删除待办
- [ ] `GET /todo-items/{id}` - 获取单个待办详情
- [ ] `PUT /todo-items/{id}/assignee/{memberId}` - 重新分配负责人

### 3. 评论管理
- [ ] `DELETE /comments/{id}` - 删除评论
- [ ] `PUT /comments/{id}` - 编辑评论

### 4. 用户管理（严重缺失）
- [ ] `POST /members/register` - 注册新成员
- [ ] `PUT /members/{id}` - 更新成员信息
- [ ] `PUT /members/{id}/pin-code` - 修改PIN码
- [ ] `GET /members` - 获取所有成员
- [ ] `GET /members/{id}` - 获取成员详情

### 5. 安全认证（严重缺失）
- [ ] 引入JWT Token机制
- [ ] 添加Token拦截器
- [ ] 实现数据权限控制（只能操作自己的数据）
- [ ] PIN码加密存储（BCrypt）
- [ ] 添加权限注解

---

## 🟡 P1 - 尽快处理（影响用户体验）

### 6. 购买记录查询
- [ ] `GET /purchase-records` - 获取所有购买记录
- [ ] `GET /purchase-records/item/{itemId}` - 某物品的购买记录
- [ ] `GET /purchase-records/member/{memberId}` - 某成员的购买记录

### 7. 数据统计
- [ ] `GET /statistics/purchase-summary` - 购买统计
- [ ] `GET /statistics/todo-summary` - 待办统计
- [ ] `GET /statistics/member-contribution` - 成员贡献度
- [ ] `GET /statistics/category-distribution` - 分类分布

### 8. 搜索与过滤
- [ ] `GET /purchase-items/search` - 搜索购置物品（关键词、分类、优先级）
- [ ] `GET /todo-items/search` - 搜索待办事项
- [ ] `GET /todo-items/overdue` - 获取逾期待办
- [ ] `GET /todo-items/my-tasks/{memberId}` - 获取我的待办

### 9. 分页支持
- [ ] 所有列表接口添加分页参数（page, size）
- [ ] 使用MyBatis Plus分页插件

### 10. 推送服务实现
- [ ] 集成华为推送SDK
- [ ] 集成小米推送SDK
- [ ] 集成OPPO推送SDK
- [ ] 集成Vivo推送SDK
- [ ] 集成魅族推送SDK
- [ ] 推送失败重试机制
- [ ] 推送到达率统计

### 11. 定时提醒
- [ ] 每天9点提醒即将到期的待办
- [ ] 每天20点发送每日总结
- [ ] 逾期待办提醒

### 12. 通知模板管理
- [ ] `GET /notification-templates` - 获取所有模板
- [ ] `POST /notification-templates` - 创建模板
- [ ] `PUT /notification-templates/{id}` - 更新模板
- [ ] `DELETE /notification-templates/{id}` - 删除模板

---

## 🟢 P2 - 后续优化（锦上添花）

### 13. 文件管理
- [ ] `POST /upload/avatar` - 上传头像
- [ ] `DELETE /upload/avatar/{memberId}` - 删除头像
- [ ] `POST /attachments` - 上传附件
- [ ] `GET /attachments/{targetType}/{targetId}` - 获取附件列表
- [ ] `DELETE /attachments/{id}` - 删除附件

### 14. 批量操作
- [ ] `POST /purchase-items/batch-delete` - 批量删除购置物品
- [ ] `PUT /purchase-items/batch-update-status` - 批量更新状态
- [ ] `POST /todo-items/batch-delete` - 批量删除待办
- [ ] `PUT /todo-items/batch-complete` - 批量完成待办

### 15. 操作日志审计
- [ ] 创建 `operation_log` 表
- [ ] 记录所有增删改操作
- [ ] `GET /operation-logs` - 查询操作日志
- [ ] `GET /operation-logs/member/{memberId}` - 查询某成员的操作日志

### 16. 数据导出
- [ ] `GET /export/purchase-items` - 导出购置物品（Excel/CSV）
- [ ] `GET /export/todo-items` - 导出待办事项
- [ ] `GET /export/purchase-records` - 导出购买记录

### 17. 性能优化
- [ ] 添加Redis缓存（家庭成员、通知模板）
- [ ] 添加数据库复合索引
- [ ] 接口限流（防刷）
- [ ] 慢查询分析

### 18. 监控告警
- [ ] 集成Spring Boot Actuator
- [ ] 集成Prometheus
- [ ] 集成Grafana
- [ ] 异常告警机制

### 19. 输入验证增强
- [ ] 增强DTO验证规则（优先级范围、日期合法性）
- [ ] 添加XSS过滤器
- [ ] 日志脱敏

---

## 📊 统计

- **P0级别**: 5大类，约20个接口
- **P1级别**: 7大类，约30个接口
- **P2级别**: 7大类，约25个功能点

**总计**: 约75个功能点需要补充

---

## 🎯 建议优先级

### 第一周
1. 补全购置物品和待办事项的CRUD接口
2. 补全用户管理接口
3. 引入JWT Token认证

### 第二周
4. 实现数据权限控制
5. 购买记录查询接口
6. 基础数据统计接口

### 第三周
7. 搜索与分页支持
8. 推送服务实现
9. 定时提醒任务

---

**详细分析请查看**: `SYSTEM_GAP_ANALYSIS_REPORT.md`

