# 通知系统快速开始指南

## 🚀 5分钟快速启动

### 步骤 1: 初始化数据库

```bash
# 连接到MySQL
mysql -u root -p

# 执行初始化脚本
source notification_system_init.sql
```

### 步骤 2: 启动Spring Boot应用

```bash
# 使用Maven启动
mvn spring-boot:run

# 或者使用IDE直接运行 SonApplication.java
```

### 步骤 3: 访问Swagger文档

打开浏览器访问：
```
http://localhost:8080/swagger-ui.html
```

### 步骤 4: 测试API

#### 4.1 注册设备
```bash
curl -X POST "http://localhost:8080/devices/register" \
  -H "Content-Type: application/json" \
  -d '{
    "memberId": 1,
    "deviceType": "ANDROID",
    "deviceBrand": "HUAWEI",
    "deviceModel": "Mate 40 Pro",
    "osVersion": "12",
    "appVersion": "1.0.0",
    "pushToken": "test_token_123456",
    "pushChannel": "HMS"
  }'
```

#### 4.2 创建待办事项（自动触发通知）
```bash
curl -X POST "http://localhost:8080/todo-items" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "测试待办",
    "description": "这是一个测试待办事项",
    "creatorId": 1,
    "assigneeId": 2,
    "priority": 1,
    "dueDate": "2024-12-31T23:59:59"
  }'
```

#### 4.3 查看通知列表
```bash
curl "http://localhost:8080/notifications?recipientId=2&page=1&pageSize=20"
```

#### 4.4 获取未读通知数量
```bash
curl "http://localhost:8080/notifications/unread-count?recipientId=2"
```

#### 4.5 标记通知为已读
```bash
curl -X PUT "http://localhost:8080/notifications/1/read?recipientId=2"
```

---

## 📝 通知触发场景测试

### 场景 1: 待办分配通知
```bash
# 创建待办并分配给其他人
POST /todo-items
{
  "title": "完成项目文档",
  "creatorId": 1,
  "assigneeId": 2  # 会给用户2发送通知
}
```

### 场景 2: 待办完成通知
```bash
# 更新待办状态为已完成
PUT /todo-items/1/status?status=2
# 会给创建人发送完成通知
```

### 场景 3: 评论通知
```bash
# 添加评论
POST /comments
{
  "targetType": 2,  # 待办事项
  "targetId": 1,
  "content": "这个任务很重要",
  "commenterId": 3
}
# 会给待办的创建人和负责人发送通知
```

### 场景 4: 购买通知
```bash
# 标记购买
POST /purchase-items/mark-purchase
{
  "itemId": 1,
  "purchaserId": 2,
  "quantity": 1
}
# 会给创建人发送购买通知
```

---

## 🔧 通知设置测试

### 获取通知设置
```bash
curl "http://localhost:8080/notification-settings/1"
```

### 更新通知设置
```bash
curl -X PUT "http://localhost:8080/notification-settings" \
  -H "Content-Type: application/json" \
  -d '{
    "memberId": 1,
    "todoCreatedEnabled": 1,
    "todoAssignedEnabled": 1,
    "todoCompletedEnabled": 1,
    "todoCommentEnabled": 1,
    "todoDueSoonEnabled": 1,
    "purchaseCreatedEnabled": 1,
    "purchaseCommentEnabled": 1,
    "purchaseBoughtEnabled": 1,
    "mentionEnabled": 1,
    "pushEnabled": 1,
    "soundEnabled": 1,
    "vibrateEnabled": 1,
    "quietStartTime": "22:00:00",
    "quietEndTime": "08:00:00"
  }'
```

---

## 🎯 下一步

1. **查看完整文档**: 阅读 `NOTIFICATION_SYSTEM_GUIDE.md` 了解详细信息
2. **集成推送SDK**: 按照Phase 2指南集成各厂商推送
3. **开发Android客户端**: 按照Phase 3指南开发客户端
4. **准备上线**: 按照Phase 4指南准备应用商店上线

**祝你使用愉快！** 🎉

