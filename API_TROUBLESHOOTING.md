# API 故障排查指南

## 常见错误及解决方案

### 1. ❌ Request method 'GET' is not supported

**错误信息**:
```
org.springframework.web.HttpRequestMethodNotSupportedException: Request method 'GET' is not supported
```

**原因**:
- 使用了错误的HTTP方法访问接口
- 例如：用 GET 访问了只支持 POST 的接口

**解决方案**:

#### 检查接口的正确方法

| 接口 | 正确方法 | 错误示例 |
|------|---------|---------|
| `/auth/login` | **POST** | ❌ GET /auth/login |
| `/purchase-items` (创建) | **POST** | ❌ GET /purchase-items (这是查询) |
| `/purchase-items` (查询) | **GET** | ✅ 正确 |
| `/purchase-items/mark-purchase` | **POST** | ❌ GET /purchase-items/mark-purchase |
| `/purchase-items/{id}/close` | **PUT** | ❌ POST /purchase-items/{id}/close |
| `/todo-items/{id}/status/{status}` | **PUT** | ❌ POST /todo-items/{id}/status/{status} |
| `/comments` | **POST** | ❌ GET /comments |

#### 正确的调用方式

**✅ 正确 - 登录接口**
```bash
curl -X POST http://yaorich.xyz/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode":"1234"}'
```

**❌ 错误 - 使用GET方法**
```bash
curl -X GET http://yaorich.xyz/family/auth/login  # 错误！
```

**✅ 正确 - 获取购置物品**
```bash
curl -X GET http://yaorich.xyz/family/purchase-items
```

**✅ 正确 - 创建购置物品**
```bash
curl -X POST http://yaorich.xyz/family/purchase-items \
  -H "Content-Type: application/json" \
  -d '{...}'
```

---

### 2. ❌ 系统异常: ...

**错误信息**:
```json
{
  "code": 500,
  "message": "系统异常: ...",
  "data": null
}
```

**可能原因**:
1. 数据库连接失败
2. 数据不存在
3. 参数类型错误
4. 业务逻辑异常

**排查步骤**:

#### Step 1: 检查数据库连接
```bash
# 检查MySQL是否运行
systemctl status mysql

# 测试数据库连接
mysql -u root -p -e "SELECT 1"
```

#### Step 2: 检查应用日志
```bash
# 查看最新日志
tail -f nohup.out

# 搜索错误信息
grep -i "error\|exception" nohup.out | tail -20
```

#### Step 3: 检查数据是否存在
```sql
-- 检查家庭成员数据
SELECT * FROM family_member;

-- 检查购置物品数据
SELECT * FROM purchase_item;

-- 检查待办事项数据
SELECT * FROM todo_item;
```

---

### 3. ❌ PIN码错误

**错误信息**:
```json
{
  "code": 400,
  "message": "PIN码错误",
  "data": null
}
```

**原因**: 输入的PIN码在数据库中不存在

**解决方案**:

#### 检查可用的PIN码
```sql
SELECT id, pin_code, role_name FROM family_member WHERE deleted = 0;
```

#### 默认PIN码
| PIN码 | 角色 | ID |
|-------|------|-----|
| 1234 | 爸爸 | 1 |
| 2345 | 妈妈 | 2 |
| 3456 | 爷爷 | 3 |
| 4567 | 奶奶 | 4 |
| 5678 | 姥爷 | 5 |
| 6789 | 姥姥 | 6 |

#### 如果数据不存在，执行初始化脚本
```bash
mysql -u root -p family_management < init.sql
```

---

### 4. ❌ 404 Not Found

**错误信息**: 接口路径不存在

**可能原因**:
1. URL路径错误
2. 缺少 `/family` 前缀（生产环境）
3. 端口号错误

**正确的URL格式**:

| 环境 | 基础URL | 示例 |
|------|---------|------|
| 生产环境 | `http://yaorich.xyz/family` | `http://yaorich.xyz/family/auth/login` |
| 本地开发 | `http://localhost:8079` | `http://localhost:8079/auth/login` |

**注意**: 生产环境需要 `/family` 前缀，本地开发不需要！

---

### 5. ❌ 参数校验失败

**错误信息**:
```json
{
  "code": 400,
  "message": "物品名称不能为空, 创建人ID不能为空",
  "data": null
}
```

**原因**: 必填参数缺失或格式错误

**解决方案**: 检查请求参数

#### 创建购置物品 - 必填参数
```json
{
  "itemName": "婴儿奶粉",        // ✅ 必填
  "purchaseReason": "...",       // 可选
  "isContinuous": 1,             // ✅ 必填 (0或1)
  "priority": 10,                // 可选 (1-10)
  "creatorId": 1                 // ✅ 必填
}
```

#### 创建待办事项 - 必填参数
```json
{
  "title": "预约儿科体检",       // ✅ 必填
  "description": "...",          // 可选
  "priority": 10,                // ✅ 必填 (1-10)
  "creatorId": 1,                // ✅ 必填
  "assigneeId": 2,               // 可选
  "dueDate": "2025-12-15T00:00:00"  // 可选
}
```

---

### 6. ❌ CORS 跨域错误

**错误信息**: 浏览器控制台显示 CORS 错误

**原因**: 跨域请求被阻止

**解决方案**: 
- 后端已配置 CORS，允许所有域名访问
- 如果仍有问题，检查 Nginx 配置

---

## 🔧 调试技巧

### 1. 使用 Postman 测试

1. 导入 `openapi.yaml` 文件
2. 设置正确的环境变量
3. 逐个测试接口

### 2. 查看 Swagger 文档

访问: http://yaorich.xyz/family/swagger-ui.html

可以直接在线测试所有接口

### 3. 检查服务状态

```bash
# 检查服务是否运行
./check-status.sh

# 或手动检查
curl http://localhost:8079/health
curl http://yaorich.xyz/family/health
```

### 4. 查看实时日志

```bash
# 实时查看日志
tail -f nohup.out

# 只看错误
tail -f nohup.out | grep -i error

# 只看异常
tail -f nohup.out | grep -i exception
```

---

## 📋 完整的接口方法对照表

| 接口路径 | HTTP方法 | 说明 |
|---------|---------|------|
| `/auth/login` | POST | 登录 |
| `/purchase-items` | GET | 获取所有购置物品 |
| `/purchase-items` | POST | 创建购置物品 |
| `/purchase-items/status/{status}` | GET | 根据状态获取 |
| `/purchase-items/mark-purchase` | POST | 标记购买 |
| `/purchase-items/{id}/close` | PUT | 关闭物品 |
| `/todo-items` | GET | 获取所有待办 |
| `/todo-items` | POST | 创建待办 |
| `/todo-items/status/{status}` | GET | 根据状态获取 |
| `/todo-items/{id}/status/{status}` | PUT | 更新状态 |
| `/comments` | POST | 添加评论 |
| `/preferences/{memberId}` | GET | 获取偏好 |
| `/preferences/{memberId}/purchase-view-mode/{viewMode}` | PUT | 更新购置物品视图 |
| `/preferences/{memberId}/todo-view-mode/{viewMode}` | PUT | 更新待办视图 |

---

## 🆘 仍然无法解决？

1. 查看完整的错误堆栈信息
2. 检查数据库数据是否完整
3. 重启服务试试
4. 查看 `openapi.yaml` 确认接口定义
5. 联系开发团队

---

**最后更新**: 2025-12-10

