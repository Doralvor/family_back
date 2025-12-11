# API 测试指南

## 🔍 问题诊断

### 错误信息
```
org.springframework.web.HttpRequestMethodNotSupportedException: Request method 'GET' is not supported
```

### 原因分析
这个错误表示：**你使用了 GET 方法访问一个只支持 POST/PUT 的接口**。

### 解决方案
请确保使用正确的 HTTP 方法访问对应的接口。

---

## 📋 所有接口的正确请求方法

### 1. 认证管理

#### ✅ POST /auth/login - PIN码登录
```bash
# 正确 ✓
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode": "1234"}'

# 错误 ✗ (会报 405 Method Not Allowed)
curl -X GET http://yaorich.xyz/family/auth/login
```

**Apifox 配置**：
- 方法：POST
- URL：http://yaorich.xyz/family/auth/login
- Body 类型：JSON
- Body 内容：
```json
{
  "pinCode": "1234"
}
```

---

### 2. 购置物品管理

#### ✅ GET /purchase-items - 获取所有购置物品
```bash
curl -X GET http://yaorich.xyz/family/purchase-items
```

#### ✅ POST /purchase-items - 创建购置物品
```bash
curl -X POST http://yaorich.xyz/family/purchase-items \
  -H "Content-Type: application/json" \
  -d '{
    "itemName": "婴儿奶粉",
    "purchaseReason": "宝宝每天需要喝奶粉",
    "isContinuous": 1,
    "priority": 10,
    "creatorId": 1
  }'
```

#### ✅ GET /purchase-items/status/{status} - 根据状态获取
```bash
# 获取未购买的物品 (status=0)
curl -X GET http://yaorich.xyz/family/purchase-items/status/0

# 获取已购买的物品 (status=1)
curl -X GET http://yaorich.xyz/family/purchase-items/status/1

# 获取需持续购买的物品 (status=2)
curl -X GET http://yaorich.xyz/family/purchase-items/status/2
```

#### ✅ PUT /purchase-items/{id} - 更新购置物品
```bash
curl -X PUT http://yaorich.xyz/family/purchase-items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "itemName": "婴儿奶粉（更新）",
    "purchaseReason": "宝宝每天需要喝奶粉",
    "isContinuous": 1,
    "priority": 10
  }'
```

#### ✅ PUT /purchase-items/{id}/mark - 标记购买状态
```bash
curl -X PUT http://yaorich.xyz/family/purchase-items/1/mark \
  -H "Content-Type: application/json" \
  -d '{
    "status": 1,
    "purchaserId": 2
  }'
```

---

### 3. 待办事项管理

#### ✅ GET /todo-items - 获取所有待办事项
```bash
curl -X GET http://yaorich.xyz/family/todo-items
```

#### ✅ POST /todo-items - 创建待办事项
```bash
curl -X POST http://yaorich.xyz/family/todo-items \
  -H "Content-Type: application/json" \
  -d '{
    "title": "修理水龙头",
    "description": "厨房水龙头漏水需要修理",
    "priority": 8,
    "creatorId": 1
  }'
```

#### ✅ GET /todo-items/status/{status} - 根据状态获取
```bash
# 获取待办 (status=0)
curl -X GET http://yaorich.xyz/family/todo-items/status/0

# 获取进行中 (status=1)
curl -X GET http://yaorich.xyz/family/todo-items/status/1

# 获取已完成 (status=2)
curl -X GET http://yaorich.xyz/family/todo-items/status/2
```

#### ✅ PUT /todo-items/{id} - 更新待办事项
```bash
curl -X PUT http://yaorich.xyz/family/todo-items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "修理水龙头（更新）",
    "description": "厨房水龙头漏水需要修理",
    "status": 1,
    "priority": 8,
    "assigneeId": 2
  }'
```

---

### 4. 评论管理

#### ✅ POST /comments - 添加评论
```bash
# 为购置物品添加评论 (targetType=1)
curl -X POST http://yaorich.xyz/family/comments \
  -H "Content-Type: application/json" \
  -d '{
    "targetType": 1,
    "targetId": 1,
    "content": "这个奶粉品牌不错",
    "commenterId": 1
  }'

# 为待办事项添加评论 (targetType=2)
curl -X POST http://yaorich.xyz/family/comments \
  -H "Content-Type: application/json" \
  -d '{
    "targetType": 2,
    "targetId": 4,
    "content": "已经联系了维修师傅",
    "commenterId": 2
  }'
```

**⚠️ 注意**：
- 评论接口**只支持 POST 方法**
- **没有 GET /comments 接口**
- 评论数据会在获取购置物品或待办事项时一起返回

---

### 5. 用户偏好设置

#### ✅ GET /user-preferences/{userId} - 获取用户偏好
```bash
curl -X GET http://yaorich.xyz/family/user-preferences/1
```

#### ✅ PUT /user-preferences/{userId}/purchase-view - 更新购置物品视图模式
```bash
curl -X PUT "http://yaorich.xyz/family/user-preferences/1/purchase-view?viewMode=card"
```

#### ✅ PUT /user-preferences/{userId}/todo-view - 更新待办事项视图模式
```bash
curl -X PUT "http://yaorich.xyz/family/user-preferences/1/todo-view?viewMode=list"
```

---

## 🔧 Apifox 使用技巧

### 1. 导入 OpenAPI 文档
1. 打开 Apifox
2. 点击"导入" → "OpenAPI"
3. 选择 `openapi.yaml` 文件
4. 所有接口会自动导入，**方法和参数都已配置好**

### 2. 检查请求方法
在 Apifox 中，确保每个接口的方法正确：
- 登录接口：**POST**
- 创建接口：**POST**
- 查询接口：**GET**
- 更新接口：**PUT**
- 评论接口：**POST**（没有 GET）

### 3. 设置环境变量
在 Apifox 中设置环境变量：
```
baseUrl = http://yaorich.xyz/family
```

然后在请求中使用：
```
{{baseUrl}}/auth/login
```

---

## ❌ 常见错误

### 错误 1：使用 GET 访问 POST 接口
```bash
# ❌ 错误
curl -X GET http://yaorich.xyz/family/auth/login

# ✅ 正确
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode": "1234"}'
```

### 错误 2：使用 GET 访问评论接口
```bash
# ❌ 错误 - 没有这个接口！
curl -X GET http://yaorich.xyz/family/comments

# ✅ 正确 - 评论会在获取物品/待办时返回
curl -X GET http://yaorich.xyz/family/purchase-items
curl -X GET http://yaorich.xyz/family/todo-items
```

### 错误 3：忘记设置 Content-Type
```bash
# ❌ 错误
curl -X POST http://yaorich.xyz/family/auth/login \
  -d '{"pinCode": "1234"}'

# ✅ 正确
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode": "1234"}'
```

---

## 📊 接口方法速查表

| 接口路径 | 方法 | 说明 |
|---------|------|------|
| /auth/login | POST | PIN码登录 |
| /purchase-items | GET | 获取所有购置物品 |
| /purchase-items | POST | 创建购置物品 |
| /purchase-items/status/{status} | GET | 根据状态获取购置物品 |
| /purchase-items/{id} | PUT | 更新购置物品 |
| /purchase-items/{id}/mark | PUT | 标记购买状态 |
| /todo-items | GET | 获取所有待办事项 |
| /todo-items | POST | 创建待办事项 |
| /todo-items/status/{status} | GET | 根据状态获取待办事项 |
| /todo-items/{id} | PUT | 更新待办事项 |
| /comments | POST | 添加评论 |
| /user-preferences/{userId} | GET | 获取用户偏好 |
| /user-preferences/{userId}/purchase-view | PUT | 更新购置物品视图 |
| /user-preferences/{userId}/todo-view | PUT | 更新待办事项视图 |

---

## 🎯 测试建议

### 1. 按顺序测试
```
1. POST /auth/login - 先登录
2. POST /purchase-items - 创建购置物品
3. GET /purchase-items - 查看所有物品
4. POST /comments - 为物品添加评论
5. GET /purchase-items - 再次查看（会包含评论）
6. PUT /purchase-items/{id}/mark - 标记为已购买
7. GET /purchase-items/status/1 - 查看已购买的物品
```

### 2. 使用 Postman Collection
导入 `openapi.yaml` 到 Postman，会自动生成所有接口的测试用例。

### 3. 查看完整响应
所有接口都返回统一格式：
```json
{
  "code": 200,
  "message": "操作成功",
  "data": { ... }
}
```

---

## 📞 需要帮助？

如果还有问题，请提供：
1. 完整的请求 URL
2. 使用的 HTTP 方法
3. 请求 Body（如果有）
4. 完整的错误信息

这样我可以更准确地帮你解决问题！

