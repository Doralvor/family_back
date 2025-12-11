# 家庭协作管理系统 - Android API 对接文档

## 📋 文档信息

- **版本**: v2.0
- **更新日期**: 2025-12-11
- **服务器地址**: 
  - 生产环境: `http://yaorich.xyz/family`
  - 本地开发: `http://localhost:8079`

---

## 🎯 重要更新

### v2.0 新增功能
1. **图标标记功能**: 购置物品新增 `iconTag` 字段，支持15个预定义图标
2. **完整CRUD**: 补全购置物品和待办事项的更新、删除、详情查询接口
3. **搜索过滤**: 支持关键词搜索和多条件过滤
4. **分页支持**: 大数据量时支持分页加载
5. **数据统计**: 提供购置统计、待办统计、成员贡献度统计
6. **批量操作**: 支持批量删除和批量完成

---

## 📦 图标标记系统

### 支持的图标标记（15个）

购置物品新增 `iconTag` 字段，用于前端显示对应的SVG图标：

| 图标标记 | 英文代码 | 适用场景 |
|---------|---------|---------|
| 衣物 | clothing | 宝宝衣服、鞋袜等 |
| 哺乳 | feeding | 奶瓶、吸奶器等 |
| 清洁 | cleaning | 洗衣液、消毒液等 |
| 卫生 | hygiene | 纸尿裤、湿巾等 |
| 睡眠 | sleep | 婴儿床、睡袋等 |
| 喂养 | nutrition | 奶粉、辅食等 |
| 玩具 | toys | 玩具、绘本等 |
| 安全 | safety | 防护栏、安全座椅等 |
| 出行 | travel | 婴儿车、背带等 |
| 健康 | health | 体温计、药品等 |
| 护肤 | skincare | 润肤霜、护臀膏等 |
| 节庆 | festival | 节日用品等 |
| 家庭 | family | 家庭用品等 |
| 自然 | nature | 户外用品等 |
| 其他 | other | 其他物品 |

### 使用方式

**创建物品时传递图标标记**:
```json
{
  "itemName": "婴儿奶粉",
  "category": "食品",
  "iconTag": "喂养",
  "purchaseReason": "宝宝每天需要喝奶粉",
  "isContinuous": 1,
  "priority": 10,
  "creatorId": 1
}
```

**更新物品时修改图标标记**:
```json
{
  "itemName": "婴儿奶粉",
  "iconTag": "哺乳",
  "priority": 10
}
```

**前端根据iconTag显示对应SVG**:
```kotlin
// 示例代码
fun getIconResource(iconTag: String?): Int {
    return when (iconTag) {
        "衣物" -> R.drawable.ic_clothing
        "哺乳" -> R.drawable.ic_feeding
        "清洁" -> R.drawable.ic_cleaning
        "卫生" -> R.drawable.ic_hygiene
        "睡眠" -> R.drawable.ic_sleep
        "喂养" -> R.drawable.ic_nutrition
        "玩具" -> R.drawable.ic_toys
        "安全" -> R.drawable.ic_safety
        "出行" -> R.drawable.ic_travel
        "健康" -> R.drawable.ic_health
        "护肤" -> R.drawable.ic_skincare
        "节庆" -> R.drawable.ic_festival
        "家庭" -> R.drawable.ic_family
        "自然" -> R.drawable.ic_nature
        else -> R.drawable.ic_other
    }
}
```

---

## 🔐 认证方式

系统使用 **PIN码认证**，无需Token。

### 登录接口

**POST** `/family-members/login`

**请求体**:
```json
{
  "pinCode": "1234"
}
```

**响应**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "pinCode": "1234",
    "roleName": "爸爸",
    "nickname": "张三",
    "avatarUrl": "https://example.com/avatar.jpg",
    "createdTime": "2024-01-01T00:00:00",
    "updatedTime": "2024-01-01T00:00:00"
  }
}
```

**说明**:
- 登录成功后，保存 `memberId` 用于后续接口调用
- 无需Token，直接使用memberId即可

---

## 📱 API 接口列表

### 1. 家庭成员管理

#### 1.1 PIN码登录
- **接口**: `POST /family-members/login`
- **说明**: 通过PIN码登录系统
- **详见**: [认证方式](#认证方式)

#### 1.2 获取成员信息
- **接口**: `GET /family-members/{id}`
- **说明**: 根据ID获取家庭成员详细信息

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "roleName": "爸爸",
    "nickname": "张三",
    "avatarUrl": "https://example.com/avatar.jpg"
  }
}
```

---

### 2. 购置物品管理

#### 2.1 获取所有购置物品
- **接口**: `GET /purchase-items`
- **说明**: 获取所有购置物品列表（不分页，包含评论）

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "itemName": "婴儿奶粉",
      "category": "食品",
      "iconTag": "喂养",
      "purchaseReason": "宝宝每天需要喝奶粉",
      "status": 0,
      "statusDesc": "未购买",
      "isContinuous": 1,
      "totalQuantity": 0,
      "priority": 10,
      "creatorId": 1,
      "creatorName": "爸爸",
      "createdTime": "2024-01-01T00:00:00",
      "updatedTime": "2024-01-01T00:00:00",
      "comments": []
    }
  ]
}
```

#### 2.2 分页获取购置物品
- **接口**: `GET /purchase-items/page?page=1&size=20`
- **说明**: 分页获取购置物品列表

**请求参数**:
- `page`: 页码（从1开始），默认1
- `size`: 每页数量，默认20

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "records": [...],
    "total": 100,
    "size": 20,
    "current": 1,
    "pages": 5
  }
}
```

#### 2.3 搜索购置物品
- **接口**: `GET /purchase-items/search?keyword=奶粉&category=食品&priority=5`
- **说明**: 根据关键词、分类、优先级搜索购置物品

**请求参数**:
- `keyword`: 关键词（搜索物品名称和购买理由）
- `category`: 分类
- `priority`: 最低优先级

#### 2.4 获取单个购置物品
- **接口**: `GET /purchase-items/{id}`
- **说明**: 根据ID获取购置物品详情

#### 2.5 创建购置物品
- **接口**: `POST /purchase-items`
- **说明**: 创建新的购置物品

**请求体**:
```json
{
  "itemName": "婴儿奶粉",
  "category": "食品",
  "iconTag": "喂养",
  "purchaseReason": "宝宝每天需要喝奶粉",
  "isContinuous": 1,
  "priority": 10,
  "creatorId": 1
}
```

**字段说明**:
- `itemName`: 物品名称（必填）
- `category`: 物品分类（选填）
- `iconTag`: 图标标记（选填，15个预定义值之一）
- `purchaseReason`: 购买理由（选填）
- `isContinuous`: 是否持续购买（必填，0-否，1-是）
- `priority`: 优先级（选填，数字越大优先级越高）
- `creatorId`: 创建人ID（必填）

#### 2.6 更新购置物品
- **接口**: `PUT /purchase-items/{id}`
- **说明**: 更新购置物品信息

**请求体**:
```json
{
  "itemName": "婴儿奶粉（更新）",
  "iconTag": "哺乳",
  "priority": 15
}
```

**说明**: 只需传递要更新的字段

#### 2.7 删除购置物品
- **接口**: `DELETE /purchase-items/{id}`
- **说明**: 删除购置物品（逻辑删除）

#### 2.8 批量删除购置物品
- **接口**: `DELETE /purchase-items/batch`
- **说明**: 批量删除多个购置物品

**请求体**:
```json
[1, 2, 3]
```

#### 2.9 标记购买
- **接口**: `POST /purchase-items/mark-purchase`
- **说明**: 标记物品已购买并记录购买数量

**请求体**:
```json
{
  "itemId": 1,
  "purchaserId": 1,
  "quantity": 2,
  "remark": "在超市购买"
}
```

---

### 3. 待办事项管理

#### 3.1 获取所有待办事项
- **接口**: `GET /todo-items`
- **说明**: 获取所有待办事项列表（不分页，包含评论）

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "title": "带宝宝打疫苗",
      "description": "本周五上午9点，社区医院",
      "status": 0,
      "priority": 10,
      "dueDate": "2024-12-15T09:00:00",
      "creatorId": 1,
      "creatorName": "爸爸",
      "assigneeId": 2,
      "assigneeName": "妈妈",
      "createdTime": "2024-01-01T00:00:00",
      "updatedTime": "2024-01-01T00:00:00",
      "completedTime": null,
      "comments": []
    }
  ]
}
```

#### 3.2 分页获取待办事项
- **接口**: `GET /todo-items/page?page=1&size=20`

#### 3.3 搜索待办事项
- **接口**: `GET /todo-items/search?keyword=疫苗&priority=5`

#### 3.4 获取逾期待办
- **接口**: `GET /todo-items/overdue`
- **说明**: 获取所有逾期且未完成的待办事项

#### 3.5 获取我的待办
- **接口**: `GET /todo-items/my-tasks/{memberId}`
- **说明**: 获取某成员负责的所有待办事项

#### 3.6 获取单个待办事项
- **接口**: `GET /todo-items/{id}`

#### 3.7 创建待办事项
- **接口**: `POST /todo-items`

**请求体**:
```json
{
  "title": "带宝宝打疫苗",
  "description": "本周五上午9点，社区医院",
  "status": 0,
  "priority": 10,
  "dueDate": "2024-12-15T09:00:00",
  "creatorId": 1,
  "assigneeId": 2
}
```

#### 3.8 更新待办事项
- **接口**: `PUT /todo-items/{id}`

#### 3.9 删除待办事项
- **接口**: `DELETE /todo-items/{id}`

#### 3.10 批量删除待办事项
- **接口**: `DELETE /todo-items/batch`

#### 3.11 批量完成待办事项
- **接口**: `PUT /todo-items/batch-complete`

**请求体**:
```json
[1, 2, 3]
```

#### 3.12 更新待办状态
- **接口**: `PUT /todo-items/{id}/status/{status}`
- **说明**: 更新待办事项的状态（0-待办，1-进行中，2-已完成）

#### 3.13 重新分配负责人
- **接口**: `PUT /todo-items/{id}/assignee/{assigneeId}`
- **说明**: 重新分配待办事项的负责人

---

### 4. 评论管理

#### 4.1 创建评论
- **接口**: `POST /comments`

**请求体**:
```json
{
  "targetType": 1,
  "targetId": 1,
  "content": "这个很重要，尽快购买",
  "commenterId": 1
}
```

**字段说明**:
- `targetType`: 目标类型（1-购置物品，2-待办事项）
- `targetId`: 目标ID
- `content`: 评论内容
- `commenterId`: 评论人ID

#### 4.2 删除评论
- **接口**: `DELETE /comments/{id}`

---

### 5. 购买记录管理

#### 5.1 获取所有购买记录
- **接口**: `GET /purchase-records`

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "itemId": 1,
      "itemName": "婴儿奶粉",
      "purchaserId": 1,
      "purchaserName": "爸爸",
      "quantity": 2,
      "purchaseTime": "2024-01-01T10:00:00",
      "remark": "在超市购买"
    }
  ]
}
```

#### 5.2 根据物品ID获取购买记录
- **接口**: `GET /purchase-records/item/{itemId}`

#### 5.3 根据成员ID获取购买记录
- **接口**: `GET /purchase-records/member/{memberId}`

---

### 6. 数据统计

#### 6.1 获取购置物品统计
- **接口**: `GET /statistics/purchase`

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "totalItems": 50,
    "unpurchasedCount": 20,
    "purchasedCount": 25,
    "continuousCount": 5,
    "highPriorityCount": 10,
    "totalPurchaseRecords": 100,
    "totalQuantity": 200
  }
}
```

#### 6.2 获取待办事项统计
- **接口**: `GET /statistics/todo`

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "totalTodos": 30,
    "todoCount": 10,
    "inProgressCount": 5,
    "completedCount": 15,
    "overdueCount": 3,
    "highPriorityCount": 8,
    "dueTodayCount": 2
  }
}
```

#### 6.3 获取所有成员贡献度
- **接口**: `GET /statistics/member-contributions`

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "memberId": 1,
      "memberName": "爸爸",
      "createdPurchaseItems": 20,
      "purchaseCount": 15,
      "totalPurchaseQuantity": 50,
      "createdTodos": 10,
      "assignedTodos": 8,
      "completedTodos": 6,
      "commentCount": 25
    }
  ]
}
```

#### 6.4 获取单个成员贡献度
- **接口**: `GET /statistics/member-contribution/{memberId}`

---

### 7. 通知管理

#### 7.1 获取我的通知列表
- **接口**: `GET /notifications/my/{memberId}`

#### 7.2 获取未读通知数量
- **接口**: `GET /notifications/unread-count/{memberId}`

#### 7.3 标记通知已读
- **接口**: `PUT /notifications/{id}/read`

#### 7.4 批量标记已读
- **接口**: `PUT /notifications/batch-read`

#### 7.5 删除通知
- **接口**: `DELETE /notifications/{id}`

---

### 8. 设备管理

#### 8.1 注册设备
- **接口**: `POST /devices/register`

**请求体**:
```json
{
  "memberId": 1,
  "deviceType": "ANDROID",
  "deviceBrand": "HUAWEI",
  "deviceModel": "Mate 40 Pro",
  "osVersion": "HarmonyOS 3.0",
  "appVersion": "1.0.0",
  "pushToken": "xxx",
  "pushChannel": "HMS"
}
```

**pushChannel 可选值**:
- `HMS`: 华为推送
- `MIPUSH`: 小米推送
- `OPUSH`: OPPO推送
- `VPUSH`: vivo推送
- `FLYME`: 魅族推送
- `FCM`: Google推送

#### 8.2 更新设备Token
- **接口**: `PUT /devices/{id}/token`

#### 8.3 注销设备
- **接口**: `DELETE /devices/{id}`

---

### 9. 通知设置

#### 9.1 获取通知设置
- **接口**: `GET /notification-settings/{memberId}`

#### 9.2 更新通知设置
- **接口**: `PUT /notification-settings/{memberId}`

**请求体**:
```json
{
  "todoCreatedEnabled": true,
  "todoAssignedEnabled": true,
  "todoCompletedEnabled": true,
  "todoCommentEnabled": true,
  "purchaseCreatedEnabled": true,
  "purchaseCommentEnabled": true,
  "purchaseBoughtEnabled": true,
  "todoDueSoonEnabled": true,
  "mentionEnabled": true
}
```

---

### 10. 用户偏好设置

#### 10.1 获取用户偏好
- **接口**: `GET /user-preferences/{memberId}`

#### 10.2 更新用户偏好
- **接口**: `PUT /user-preferences/{memberId}`

**请求体**:
```json
{
  "purchaseViewMode": "list",
  "todoViewMode": "card"
}
```

---

## 📊 数据模型

### PurchaseItemVO（购置物品）

```json
{
  "id": 1,
  "itemName": "婴儿奶粉",
  "category": "食品",
  "iconTag": "喂养",
  "purchaseReason": "宝宝每天需要喝奶粉",
  "status": 0,
  "statusDesc": "未购买",
  "isContinuous": 1,
  "totalQuantity": 0,
  "priority": 10,
  "creatorId": 1,
  "creatorName": "爸爸",
  "createdTime": "2024-01-01T00:00:00",
  "updatedTime": "2024-01-01T00:00:00",
  "comments": []
}
```

**字段说明**:
- `category`: 物品分类（自定义文本）
- `iconTag`: 图标标记（15个预定义值之一）
- `status`: 0-未购买，1-已购买，2-需持续购买
- `isContinuous`: 0-否，1-是

---

## 💡 开发建议

### 1. 图标标记使用建议

**在App中内置15个SVG图标**:
```
res/drawable/
  ├── ic_clothing.xml      (衣物)
  ├── ic_feeding.xml       (哺乳)
  ├── ic_cleaning.xml      (清洁)
  ├── ic_hygiene.xml       (卫生)
  ├── ic_sleep.xml         (睡眠)
  ├── ic_nutrition.xml     (喂养)
  ├── ic_toys.xml          (玩具)
  ├── ic_safety.xml        (安全)
  ├── ic_travel.xml        (出行)
  ├── ic_health.xml        (健康)
  ├── ic_skincare.xml      (护肤)
  ├── ic_festival.xml      (节庆)
  ├── ic_family.xml        (家庭)
  ├── ic_nature.xml        (自然)
  └── ic_other.xml         (其他)
```

**创建物品时提供图标选择器**:
- 显示15个图标供用户选择
- 选中后将对应的中文名称（如"喂养"）传递给后端
- 后端保存到 `iconTag` 字段

**列表展示时根据iconTag显示图标**:
- 从后端获取 `iconTag` 字段
- 根据值匹配对应的SVG资源
- 如果为空或不匹配，显示"其他"图标

### 2. 错误处理

所有接口统一返回格式：
```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

错误响应示例：
```json
{
  "code": 500,
  "message": "物品不存在",
  "data": null
}
```

### 3. 日期时间格式

所有日期时间字段使用ISO 8601格式：
```
2024-12-15T09:00:00
```

### 4. 分页参数

- `page`: 页码从1开始
- `size`: 默认20条/页
- 响应包含 `total`（总数）、`pages`（总页数）

---

## 🚀 快速开始

### 1. 登录
```kotlin
val response = api.login(LoginRequest("1234"))
val memberId = response.data.id
```

### 2. 创建购置物品（带图标标记）
```kotlin
val request = PurchaseItemRequest(
    itemName = "婴儿奶粉",
    category = "食品",
    iconTag = "喂养",  // 新增字段
    purchaseReason = "宝宝每天需要喝奶粉",
    isContinuous = 1,
    priority = 10,
    creatorId = memberId
)
api.createPurchaseItem(request)
```

### 3. 获取列表并显示图标
```kotlin
val items = api.getAllPurchaseItems().data
items.forEach { item ->
    val iconRes = getIconResource(item.iconTag)
    // 显示图标和物品信息
}
```

---

## 📞 技术支持

如有问题，请联系后端开发团队。

---

**文档版本**: v2.0
**最后更新**: 2025-12-11
```

