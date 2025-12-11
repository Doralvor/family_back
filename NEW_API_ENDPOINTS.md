# 新增API接口文档

本文档列出了本次更新新增的所有API接口。

## 📋 目录

1. [购置物品管理](#购置物品管理)
2. [待办事项管理](#待办事项管理)
3. [评论管理](#评论管理)
4. [购买记录管理](#购买记录管理)
5. [数据统计](#数据统计)

---

## 购置物品管理

### 1. 获取单个购置物品
- **接口**: `GET /purchase-items/{id}`
- **描述**: 根据ID获取购置物品详情
- **参数**: 
  - `id` (路径参数): 物品ID
- **返回**: PurchaseItemVO对象

### 2. 更新购置物品
- **接口**: `PUT /purchase-items/{id}`
- **描述**: 更新购置物品信息
- **参数**: 
  - `id` (路径参数): 物品ID
  - `request` (请求体): PurchaseItemRequest对象
- **返回**: 更新后的PurchaseItem对象

### 3. 删除购置物品
- **接口**: `DELETE /purchase-items/{id}`
- **描述**: 删除购置物品（逻辑删除）
- **参数**: 
  - `id` (路径参数): 物品ID
- **返回**: 成功/失败状态

### 4. 搜索购置物品
- **接口**: `GET /purchase-items/search`
- **描述**: 根据关键词、分类、优先级搜索购置物品
- **参数**: 
  - `keyword` (可选): 关键词（搜索物品名称和购买理由）
  - `category` (可选): 分类
  - `priority` (可选): 最低优先级
- **返回**: PurchaseItemVO列表

### 5. 分页获取所有购置物品
- **接口**: `GET /purchase-items/page`
- **描述**: 分页获取所有购置物品列表（包含评论）
- **参数**: 
  - `page` (默认1): 页码，从1开始
  - `size` (默认20): 每页数量
- **返回**: Page<PurchaseItemVO>分页对象

### 6. 批量删除购置物品
- **接口**: `DELETE /purchase-items/batch`
- **描述**: 批量删除多个购置物品（逻辑删除）
- **参数**: 
  - `ids` (请求体): ID列表，如 `[1, 2, 3]`
- **返回**: 成功/失败状态

---

## 待办事项管理

### 1. 获取单个待办事项
- **接口**: `GET /todo-items/{id}`
- **描述**: 根据ID获取待办事项详情
- **参数**: 
  - `id` (路径参数): 待办事项ID
- **返回**: TodoItemVO对象

### 2. 更新待办事项
- **接口**: `PUT /todo-items/{id}`
- **描述**: 更新待办事项信息
- **参数**: 
  - `id` (路径参数): 待办事项ID
  - `request` (请求体): TodoItemRequest对象
- **返回**: 更新后的TodoItem对象

### 3. 删除待办事项
- **接口**: `DELETE /todo-items/{id}`
- **描述**: 删除待办事项（逻辑删除）
- **参数**: 
  - `id` (路径参数): 待办事项ID
- **返回**: 成功/失败状态

### 4. 重新分配负责人
- **接口**: `PUT /todo-items/{id}/assignee/{assigneeId}`
- **描述**: 重新分配待办事项的负责人
- **参数**: 
  - `id` (路径参数): 待办事项ID
  - `assigneeId` (路径参数): 新负责人ID
- **返回**: 成功/失败状态

### 5. 搜索待办事项
- **接口**: `GET /todo-items/search`
- **描述**: 根据关键词、优先级搜索待办事项
- **参数**: 
  - `keyword` (可选): 关键词（搜索标题和描述）
  - `priority` (可选): 最低优先级
- **返回**: TodoItemVO列表

### 6. 获取逾期待办
- **接口**: `GET /todo-items/overdue`
- **描述**: 获取所有逾期且未完成的待办事项
- **返回**: TodoItemVO列表

### 7. 获取我的待办
- **接口**: `GET /todo-items/my-tasks/{memberId}`
- **描述**: 获取某成员负责的所有待办事项
- **参数**: 
  - `memberId` (路径参数): 成员ID
- **返回**: TodoItemVO列表

### 8. 分页获取所有待办事项
- **接口**: `GET /todo-items/page`
- **描述**: 分页获取所有待办事项列表（包含评论）
- **参数**: 
  - `page` (默认1): 页码，从1开始
  - `size` (默认20): 每页数量
- **返回**: Page<TodoItemVO>分页对象

### 9. 批量删除待办事项
- **接口**: `DELETE /todo-items/batch`
- **描述**: 批量删除多个待办事项（逻辑删除）
- **参数**: 
  - `ids` (请求体): ID列表，如 `[1, 2, 3]`
- **返回**: 成功/失败状态

### 10. 批量完成待办事项
- **接口**: `PUT /todo-items/batch-complete`
- **描述**: 批量将多个待办事项标记为已完成
- **参数**: 
  - `ids` (请求体): ID列表，如 `[1, 2, 3]`
- **返回**: 成功/失败状态

---

## 评论管理

### 1. 删除评论
- **接口**: `DELETE /comments/{id}`
- **描述**: 删除评论（逻辑删除）
- **参数**: 
  - `id` (路径参数): 评论ID
- **返回**: 成功/失败状态

---

## 购买记录管理

### 1. 获取所有购买记录
- **接口**: `GET /purchase-records`
- **描述**: 获取所有购买记录列表
- **返回**: PurchaseRecordVO列表

### 2. 根据物品ID获取购买记录
- **接口**: `GET /purchase-records/item/{itemId}`
- **描述**: 获取某个物品的所有购买记录
- **参数**:
  - `itemId` (路径参数): 物品ID
- **返回**: PurchaseRecordVO列表

### 3. 根据购买人ID获取购买记录
- **接口**: `GET /purchase-records/member/{memberId}`
- **描述**: 获取某个成员的所有购买记录
- **参数**:
  - `memberId` (路径参数): 购买人ID
- **返回**: PurchaseRecordVO列表

---

## 数据统计

### 1. 获取购置物品统计
- **接口**: `GET /statistics/purchase`
- **描述**: 获取购置物品的各项统计数据
- **返回**: PurchaseStatisticsVO对象
  - `totalItems`: 总物品数
  - `unpurchasedCount`: 未购买数量
  - `purchasedCount`: 已购买数量
  - `continuousCount`: 持续购买数量
  - `highPriorityCount`: 高优先级物品数（优先级>=8）
  - `totalPurchaseRecords`: 总购买记录数
  - `totalQuantity`: 总购买数量

### 2. 获取待办事项统计
- **接口**: `GET /statistics/todo`
- **描述**: 获取待办事项的各项统计数据
- **返回**: TodoStatisticsVO对象
  - `totalTodos`: 总待办数
  - `todoCount`: 待办状态数量
  - `inProgressCount`: 进行中状态数量
  - `completedCount`: 已完成状态数量
  - `overdueCount`: 逾期未完成数量
  - `highPriorityCount`: 高优先级待办数（优先级>=8）
  - `dueTodayCount`: 今日到期数量

### 3. 获取所有成员贡献度
- **接口**: `GET /statistics/member-contributions`
- **描述**: 获取所有成员的贡献度统计数据
- **返回**: MemberContributionVO列表

### 4. 获取单个成员贡献度
- **接口**: `GET /statistics/member-contribution/{memberId}`
- **描述**: 获取指定成员的贡献度统计数据
- **参数**:
  - `memberId` (路径参数): 成员ID
- **返回**: MemberContributionVO对象
  - `memberId`: 成员ID
  - `memberName`: 成员名称
  - `createdPurchaseItems`: 创建的购置物品数
  - `purchaseCount`: 购买次数
  - `totalPurchaseQuantity`: 购买总数量
  - `createdTodos`: 创建的待办事项数
  - `assignedTodos`: 负责的待办事项数
  - `completedTodos`: 完成的待办事项数
  - `commentCount`: 发表的评论数

---

## 📝 使用示例

### 搜索购置物品
```bash
# 搜索包含"奶粉"的物品
GET /purchase-items/search?keyword=奶粉

# 搜索"食品"分类且优先级>=8的物品
GET /purchase-items/search?category=食品&priority=8
```

### 批量操作
```bash
# 批量删除购置物品
DELETE /purchase-items/batch
Content-Type: application/json

[1, 2, 3]

# 批量完成待办事项
PUT /todo-items/batch-complete
Content-Type: application/json

[4, 5, 6]
```

### 分页查询
```bash
# 获取第2页，每页10条
GET /purchase-items/page?page=2&size=10
```

### 统计数据
```bash
# 获取购置物品统计
GET /statistics/purchase

# 获取待办事项统计
GET /statistics/todo

# 获取所有成员贡献度
GET /statistics/member-contributions

# 获取ID为1的成员贡献度
GET /statistics/member-contribution/1
```

---

## 🔄 与原有接口的关系

### 保持兼容
所有原有接口保持不变，新增接口作为补充：

- **原有**: `GET /purchase-items` - 获取所有物品（不分页）
- **新增**: `GET /purchase-items/page` - 获取所有物品（分页）

- **原有**: `GET /todo-items` - 获取所有待办（不分页）
- **新增**: `GET /todo-items/page` - 获取所有待办（分页）

### 功能增强
新增接口提供了更丰富的功能：

1. **完整CRUD**: 补全了UPDATE、DELETE、GET BY ID
2. **搜索过滤**: 支持关键词搜索和条件筛选
3. **批量操作**: 提高操作效率
4. **数据统计**: 提供数据洞察
5. **分页支持**: 适应数据增长

---

## 📊 接口统计

- **购置物品管理**: 新增6个接口
- **待办事项管理**: 新增10个接口
- **评论管理**: 新增1个接口
- **购买记录管理**: 新增3个接口
- **数据统计**: 新增4个接口

**总计**: 新增24个API接口

---

## 🎯 下一步建议

1. 访问 Swagger 文档查看完整接口定义：`http://localhost:8079/swagger-ui.html`
2. 使用 Postman 或其他工具测试新接口
3. 根据实际使用情况调整接口参数和返回值
4. 考虑添加接口访问日志和监控

