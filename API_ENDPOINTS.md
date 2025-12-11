# API 接口文档

## 基础信息

### 访问地址
- **生产环境**: `http://yaorich.xyz/family/`
- **Swagger 文档**: `http://yaorich.xyz/family/swagger-ui.html`
- **API 文档**: `http://yaorich.xyz/family/v3/api-docs`

### 请求说明
- 所有接口都基于 `/family/` 路径
- 请求和响应格式均为 JSON
- 响应统一使用 Result 包装类

## API 接口列表

### 1. 认证管理 (/auth)

#### 1.1 PIN码登录
- **接口**: `POST /family/auth/login`
- **描述**: 通过PIN码登录系统
- **请求体**:
```json
{
  "pinCode": "1234"
}
```
- **响应**:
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

### 2. 购置物品管理 (/purchase-items)

#### 2.1 创建购置物品
- **接口**: `POST /family/purchase-items`
- **请求体**:
```json
{
  "itemName": "婴儿奶粉",
  "purchaseReason": "宝宝每天需要喝奶粉",
  "isContinuous": true,
  "priority": 10,
  "creatorId": 1
}
```

#### 2.2 获取所有购置物品
- **接口**: `GET /family/purchase-items`

#### 2.3 根据状态获取购置物品
- **接口**: `GET /family/purchase-items/status/{status}`
- **参数**: status (0-未购买，1-已购买，2-需持续购买)

#### 2.4 标记购买
- **接口**: `POST /family/purchase-items/mark-purchase`
- **请求体**:
```json
{
  "itemId": 1,
  "purchaserId": 2,
  "quantity": 3
}
```

#### 2.5 关闭物品
- **接口**: `PUT /family/purchase-items/{id}/close`

### 3. 待办事项管理 (/todo-items)

#### 3.1 创建待办事项
- **接口**: `POST /family/todo-items`
- **请求体**:
```json
{
  "title": "预约儿科体检",
  "description": "宝宝满6个月需要做体检",
  "priority": 10,
  "creatorId": 1,
  "assigneeId": 2
}
```

#### 3.2 获取所有待办事项
- **接口**: `GET /family/todo-items`

#### 3.3 根据状态获取待办事项
- **接口**: `GET /family/todo-items/status/{status}`
- **参数**: status (0-待办，1-进行中，2-已完成)

#### 3.4 更新待办状态
- **接口**: `PUT /family/todo-items/{id}/status/{status}`

### 4. 评论管理 (/comments)

#### 4.1 添加评论
- **接口**: `POST /family/comments`
- **请求体**:
```json
{
  "targetType": 1,
  "targetId": 1,
  "content": "我看超市这周奶粉有活动",
  "commenterId": 2
}
```
- **说明**: targetType (1-购置物品，2-待办事项)

### 5. 用户偏好设置 (/preferences)

#### 5.1 获取用户偏好设置
- **接口**: `GET /family/preferences/{memberId}`

#### 5.2 更新购置物品视图模式
- **接口**: `PUT /family/preferences/{memberId}/purchase-view-mode/{viewMode}`
- **参数**: viewMode (list 或 card)

#### 5.3 更新待办事项视图模式
- **接口**: `PUT /family/preferences/{memberId}/todo-view-mode/{viewMode}`
- **参数**: viewMode (list 或 card)

## 测试示例

### 使用 curl 测试

```bash
# 1. 测试登录
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode":"1234"}'

# 2. 获取所有购置物品
curl http://yaorich.xyz/family/purchase-items

# 3. 获取所有待办事项
curl http://yaorich.xyz/family/todo-items

# 4. 创建购置物品
curl -X POST http://yaorich.xyz/family/purchase-items \
  -H "Content-Type: application/json" \
  -d '{
    "itemName": "测试物品",
    "purchaseReason": "测试原因",
    "isContinuous": false,
    "priority": 5,
    "creatorId": 1
  }'
```

## 响应格式

### 成功响应
```json
{
  "code": 200,
  "message": "success",
  "data": { ... }
}
```

### 错误响应
```json
{
  "code": 500,
  "message": "错误信息",
  "data": null
}
```

