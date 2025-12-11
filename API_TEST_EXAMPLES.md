# API 测试示例

本文档提供完整的API测试示例，方便安卓开发团队快速测试和理解接口。

---

## 测试环境

**服务器地址**：`http://yaorich.xyz/family/`

**工具推荐**：
- Postman
- curl 命令行
- Android Studio 的 HTTP Client

---

## 一、认证接口测试

### 1.1 PIN码登录（成功）

**请求**
```bash
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "pinCode": "1234"
  }'
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "pinCode": "1234",
    "roleName": "爸爸",
    "nickname": "爸爸",
    "avatarUrl": null
  }
}
```

### 1.2 PIN码登录（失败）

**请求**
```bash
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "pinCode": "9999"
  }'
```

**响应**
```json
{
  "code": 400,
  "message": "PIN码错误",
  "data": null
}
```

---

## 二、购置物品接口测试

### 2.1 获取所有购置物品

**请求**
```bash
curl -X GET http://yaorich.xyz/family/purchase-items
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "itemName": "婴儿奶粉",
      "purchaseReason": "宝宝每天需要喝奶粉",
      "status": 2,
      "statusDesc": "需持续购买",
      "isContinuous": 1,
      "totalQuantity": 5,
      "priority": 10,
      "creatorId": 1,
      "creatorName": "爸爸",
      "createdTime": "2025-12-10T10:30:00",
      "updatedTime": "2025-12-10T15:20:00",
      "comments": [
        {
          "id": 1,
          "content": "超市这周有活动",
          "commenterId": 2,
          "commenterName": "妈妈",
          "createdTime": "2025-12-10T11:00:00"
        }
      ]
    }
  ]
}
```

### 2.2 按状态获取购置物品（未购买）

**请求**
```bash
curl -X GET http://yaorich.xyz/family/purchase-items/status/0
```

### 2.3 创建购置物品

**请求**
```bash
curl -X POST http://yaorich.xyz/family/purchase-items \
  -H "Content-Type: application/json" \
  -d '{
    "itemName": "婴儿湿巾",
    "purchaseReason": "宝宝每天需要用湿巾",
    "isContinuous": true,
    "priority": 8,
    "creatorId": 1
  }'
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 2,
    "itemName": "婴儿湿巾",
    "purchaseReason": "宝宝每天需要用湿巾",
    "status": 0,
    "statusDesc": "未购买",
    "isContinuous": 1,
    "totalQuantity": 0,
    "priority": 8,
    "creatorId": 1,
    "creatorName": "爸爸",
    "createdTime": "2025-12-10T16:00:00",
    "updatedTime": "2025-12-10T16:00:00",
    "comments": []
  }
}
```

### 2.4 标记购买

**请求**
```bash
curl -X POST http://yaorich.xyz/family/purchase-items/mark-purchase \
  -H "Content-Type: application/json" \
  -d '{
    "itemId": 1,
    "purchaserId": 2,
    "quantity": 3
  }'
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

### 2.5 关闭物品

**请求**
```bash
curl -X PUT http://yaorich.xyz/family/purchase-items/1/close
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

---

## 三、待办事项接口测试

### 3.1 获取所有待办事项

**请求**
```bash
curl -X GET http://yaorich.xyz/family/todo-items
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "title": "预约儿科体检",
      "description": "宝宝满6个月需要做体检",
      "status": 0,
      "statusDesc": "待办",
      "priority": 10,
      "dueDate": "2025-12-15T00:00:00",
      "creatorId": 1,
      "creatorName": "爸爸",
      "assigneeId": 2,
      "assigneeName": "妈妈",
      "createdTime": "2025-12-10T10:00:00",
      "updatedTime": "2025-12-10T10:00:00",
      "completedTime": null,
      "comments": []
    }
  ]
}
```

### 3.2 创建待办事项

**请求**
```bash
curl -X POST http://yaorich.xyz/family/todo-items \
  -H "Content-Type: application/json" \
  -d '{
    "title": "购买婴儿床",
    "description": "需要给宝宝准备一个安全的婴儿床",
    "priority": 9,
    "creatorId": 1,
    "assigneeId": 2,
    "dueDate": "2025-12-20T00:00:00"
  }'
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 2,
    "title": "购买婴儿床",
    "description": "需要给宝宝准备一个安全的婴儿床",
    "status": 0,
    "statusDesc": "待办",
    "priority": 9,
    "dueDate": "2025-12-20T00:00:00",
    "creatorId": 1,
    "creatorName": "爸爸",
    "assigneeId": 2,
    "assigneeName": "妈妈",
    "createdTime": "2025-12-10T16:30:00",
    "updatedTime": "2025-12-10T16:30:00",
    "completedTime": null,
    "comments": []
  }
}
```

### 3.3 更新待办状态

**请求（更新为进行中）**
```bash
curl -X PUT http://yaorich.xyz/family/todo-items/1/status/1
```

**请求（更新为已完成）**
```bash
curl -X PUT http://yaorich.xyz/family/todo-items/1/status/2
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

---

## 四、评论接口测试

### 4.1 为购置物品添加评论

**请求**
```bash
curl -X POST http://yaorich.xyz/family/comments \
  -H "Content-Type: application/json" \
  -d '{
    "targetType": 1,
    "targetId": 1,
    "content": "我看超市这周奶粉有活动，可以多买几罐",
    "commenterId": 2
  }'
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "content": "我看超市这周奶粉有活动，可以多买几罐",
    "commenterId": 2,
    "commenterName": "妈妈",
    "createdTime": "2025-12-10T11:00:00"
  }
}
```

### 4.2 为待办事项添加评论

**请求**
```bash
curl -X POST http://yaorich.xyz/family/comments \
  -H "Content-Type: application/json" \
  -d '{
    "targetType": 2,
    "targetId": 1,
    "content": "我已经预约好了，下周三上午10点",
    "commenterId": 2
  }'
```

---

## 五、用户偏好设置接口测试

### 5.1 获取用户偏好设置

**请求**
```bash
curl -X GET http://yaorich.xyz/family/preferences/1
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "memberId": 1,
    "purchaseViewMode": "list",
    "todoViewMode": "card",
    "createdTime": "2025-12-10T10:00:00",
    "updatedTime": "2025-12-10T15:00:00"
  }
}
```

### 5.2 更新购置物品视图模式

**请求（切换为卡片视图）**
```bash
curl -X PUT http://yaorich.xyz/family/preferences/1/purchase-view-mode/card
```

**请求（切换为列表视图）**
```bash
curl -X PUT http://yaorich.xyz/family/preferences/1/purchase-view-mode/list
```

**响应**
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

### 5.3 更新待办事项视图模式

**请求**
```bash
curl -X PUT http://yaorich.xyz/family/preferences/1/todo-view-mode/card
```

---

## 六、完整测试流程示例

### 场景：爸爸创建购置物品，妈妈购买并评论

**步骤1：爸爸登录**
```bash
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode": "1234"}'
```
得到 memberId = 1

**步骤2：爸爸创建购置物品**
```bash
curl -X POST http://yaorich.xyz/family/purchase-items \
  -H "Content-Type: application/json" \
  -d '{
    "itemName": "婴儿奶粉",
    "purchaseReason": "宝宝每天需要喝奶粉",
    "isContinuous": true,
    "priority": 10,
    "creatorId": 1
  }'
```
得到 itemId = 1

**步骤3：妈妈登录**
```bash
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode": "2345"}'
```
得到 memberId = 2

**步骤4：妈妈查看购置物品列表**
```bash
curl -X GET http://yaorich.xyz/family/purchase-items
```

**步骤5：妈妈标记购买**
```bash
curl -X POST http://yaorich.xyz/family/purchase-items/mark-purchase \
  -H "Content-Type: application/json" \
  -d '{
    "itemId": 1,
    "purchaserId": 2,
    "quantity": 3
  }'
```

**步骤6：妈妈添加评论**
```bash
curl -X POST http://yaorich.xyz/family/comments \
  -H "Content-Type: application/json" \
  -d '{
    "targetType": 1,
    "targetId": 1,
    "content": "超市有活动，买了3罐",
    "commenterId": 2
  }'
```

---

## 七、Postman 导入

可以将以上curl命令导入Postman进行测试：
1. 打开Postman
2. 点击 Import → Raw text
3. 粘贴curl命令
4. 点击 Import

---

**提示**：建议先在Swagger UI中测试接口，地址：http://yaorich.xyz/family/swagger-ui.html

