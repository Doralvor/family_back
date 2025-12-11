# 安卓开发快速开始指南

## 一、项目概述

这是一个家庭协作管理APP，用于管理孩子的购置物品和待办事项。

**核心特点**：
- 简单的PIN码登录（无需注册）
- 购置物品管理（未购买/已购买/持续购买）
- 待办事项管理（待办/进行中/已完成）
- 家庭成员评论互动
- 列表/卡片视图切换

---

## 二、API 基础信息

### 服务器地址
```
生产环境：http://yaorich.xyz/family/
测试环境：http://localhost:8080/api/
```

### 统一响应格式
```json
{
  "code": 200,
  "message": "success",
  "data": { ... }
}
```

---

## 三、核心接口速查

### 1. 登录
```
POST /family/auth/login
Body: {"pinCode": "1234"}
```

### 2. 购置物品
```
GET  /family/purchase-items                    // 获取所有
GET  /family/purchase-items/status/{status}    // 按状态获取
POST /family/purchase-items                    // 创建
POST /family/purchase-items/mark-purchase      // 标记购买
PUT  /family/purchase-items/{id}/close         // 关闭
```

### 3. 待办事项
```
GET  /family/todo-items                        // 获取所有
GET  /family/todo-items/status/{status}        // 按状态获取
POST /family/todo-items                        // 创建
PUT  /family/todo-items/{id}/status/{status}   // 更新状态
```

### 4. 评论
```
POST /family/comments                          // 添加评论
```

### 5. 用户偏好
```
GET  /family/preferences/{memberId}                              // 获取偏好
PUT  /family/preferences/{memberId}/purchase-view-mode/{mode}    // 更新购置视图
PUT  /family/preferences/{memberId}/todo-view-mode/{mode}        // 更新待办视图
```

---

## 四、数据模型

### 家庭成员
```json
{
  "id": 1,
  "pinCode": "1234",
  "roleName": "爸爸",
  "nickname": "爸爸",
  "avatarUrl": null
}
```

### 购置物品
```json
{
  "id": 1,
  "itemName": "婴儿奶粉",
  "purchaseReason": "宝宝每天需要喝奶粉",
  "status": 2,                    // 0=未购买，1=已购买，2=持续购买
  "statusDesc": "需持续购买",
  "isContinuous": 1,              // 0=否，1=是
  "totalQuantity": 5,
  "priority": 10,                 // 1-10，数字越大优先级越高
  "creatorId": 1,
  "creatorName": "爸爸",
  "createdTime": "2025-12-10T10:30:00",
  "updatedTime": "2025-12-10T15:20:00",
  "comments": [...]
}
```

### 待办事项
```json
{
  "id": 1,
  "title": "预约儿科体检",
  "description": "宝宝满6个月需要做体检",
  "status": 0,                    // 0=待办，1=进行中，2=已完成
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
  "comments": [...]
}
```

### 评论
```json
{
  "id": 1,
  "content": "超市这周有活动",
  "commenterId": 2,
  "commenterName": "妈妈",
  "createdTime": "2025-12-10T11:00:00"
}
```

---

## 五、开发流程建议

### 第一步：搭建项目框架
1. 创建Android项目（Kotlin + MVVM）
2. 添加依赖（Retrofit、Gson、LiveData、RecyclerView）
3. 配置网络请求基础类

### 第二步：实现登录
1. 创建登录界面（PIN码输入）
2. 调用登录接口
3. 保存登录信息到SharedPreferences

### 第三步：实现购置物品列表
1. 创建列表界面（RecyclerView）
2. 调用获取接口
3. 展示数据

### 第四步：实现创建功能
1. 创建表单界面
2. 调用创建接口
3. 刷新列表

### 第五步：完善其他功能
1. 待办事项模块（类似购置物品）
2. 详情页
3. 评论功能
4. 视图切换

---

## 六、关键代码示例

### Retrofit 接口定义
```kotlin
interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Result<FamilyMember>
    
    @GET("purchase-items")
    suspend fun getPurchaseItems(): Result<List<PurchaseItem>>
    
    @POST("purchase-items")
    suspend fun createPurchaseItem(@Body request: PurchaseItemRequest): Result<PurchaseItem>
}
```

### 数据类定义
```kotlin
data class Result<T>(
    val code: Int,
    val message: String,
    val data: T?
)

data class LoginRequest(
    val pinCode: String
)

data class FamilyMember(
    val id: Long,
    val pinCode: String,
    val roleName: String,
    val nickname: String,
    val avatarUrl: String?
)
```

---

## 七、测试账号

| PIN码 | 角色 | ID |
|-------|------|-----|
| 1234  | 爸爸 | 1   |
| 2345  | 妈妈 | 2   |
| 3456  | 爷爷 | 3   |
| 4567  | 奶奶 | 4   |
| 5678  | 姥爷 | 5   |
| 6789  | 姥姥 | 6   |

---

## 八、常见问题

**Q: 如何处理时间格式？**
A: 后端返回ISO 8601格式（如"2025-12-10T10:30:00"），使用SimpleDateFormat或java.time包解析。

**Q: 如何判断是否登录？**
A: 检查SharedPreferences中是否有保存的memberId。

**Q: 列表如何排序？**
A: 按priority字段降序排序（数字越大越靠前）。

**Q: 如何区分持续购买和普通购买？**
A: 检查isContinuous字段，1=持续购买，0=普通购买。

**Q: 评论如何关联到物品或待办？**
A: 通过targetType（1=物品，2=待办）和targetId关联。

---

## 九、在线文档

**Swagger API文档**：http://yaorich.xyz/family/swagger-ui.html

可以在这里查看所有接口的详细说明和在线测试。

---

**祝开发顺利！有问题随时联系后端团队。**

