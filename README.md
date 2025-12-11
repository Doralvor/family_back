# 家庭协作管理系统

一个基于 Spring Boot 的家庭购置物品和待办事项管理系统。

## 🚀 快速开始

### 使用 Maven 打包（推荐）

```bash
# Windows
mvn clean package -DskipTests

# Linux/Mac
mvn clean package -DskipTests
```

或使用脚本：
```bash
# Windows
deploy.bat

# Linux/Mac
./deploy.sh
```

**打包后的文件**: `target/son-0.0.1-SNAPSHOT.jar`

### 本地运行

```bash
# 方式1: 使用 Maven
mvn spring-boot:run

# 方式2: 运行 JAR
java -jar target/son-0.0.1-SNAPSHOT.jar
```

## 📋 项目配置

### 应用配置
- **端口**: 8079
- **数据库**: localhost:3306/family_management
- **文件上传限制**: 300MB

### Nginx 配置
```nginx
location ^~ /family/ {
    client_max_body_size    300m;
    proxy_pass http://127.0.0.1:8079/;
    proxy_set_header Host $host;
    proxy_set_header X-Real-IP $remote_addr;
    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    proxy_set_header X-Forwarded-Scheme  $scheme;
}
```

### 访问地址
- **API 基础路径**: `http://你的域名/family/`
- **Swagger 文档**: `http://你的域名/family/swagger-ui.html`
- **API 文档**: `http://你的域名/family/v3/api-docs`

## 📦 服务器部署

### 1. 打包
```bash
mvn clean package -DskipTests
```

### 2. 上传
```bash
scp target/son-0.0.1-SNAPSHOT.jar user@server:/path/to/app/
scp server-*.sh user@server:/path/to/app/
```

### 3. 启动
```bash
cd /path/to/app/
chmod +x server-*.sh
./server-start.sh
```

### 4. 管理
```bash
./server-start.sh      # 启动
./server-stop.sh       # 停止
./server-restart.sh    # 重启
./server-status.sh     # 查看状态
tail -f app.log        # 查看日志
```

## 📚 文档

- [快速部署指南](QUICK_START.md) - 完整的部署流程
- [服务器部署说明](SERVER_DEPLOY.md) - 详细的服务器配置
- [API 接口文档](API_ENDPOINTS.md) - 所有 API 接口说明
- [Maven 命令速查](MAVEN_COMMANDS.md) - Maven 常用命令

## 🛠️ 技术栈

- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0+
- **ORM**: MyBatis Plus 3.5.5
- **文档**: Swagger/OpenAPI 3.0
- **构建工具**: Maven / Gradle
- **Java 版本**: 17+

## 📝 主要功能

### 1. 认证管理
- PIN 码登录

### 2. 购置物品管理
- 创建购置物品
- 查看物品列表
- 标记购买
- 状态管理

### 3. 待办事项管理
- 创建待办事项
- 查看待办列表
- 状态更新
- 任务分配

### 4. 评论功能
- 为物品/待办添加评论
- 查看评论列表

### 5. 用户偏好
- 视图模式设置
- 个性化配置

## 🔧 开发环境要求

- JDK 17+
- Maven 3.6+ 或 Gradle 8.5+
- MySQL 8.0+
- IDE: IntelliJ IDEA / Eclipse / VS Code

## 📊 数据库初始化

```bash
# 登录 MySQL
mysql -u root -p

# 执行初始化脚本
source src/main/resources/db/schema.sql
source src/main/resources/db/data.sql
```

## 🧪 测试

### 运行测试
```bash
mvn test
```

### 测试接口
```bash
# 测试登录
curl -X POST http://localhost:8079/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode":"1234"}'

# 访问 Swagger
浏览器打开: http://localhost:8079/swagger-ui.html
```

## 📞 常见问题

### Maven 命令不可用？
确保已安装 Maven 并配置环境变量：
```bash
mvn -version
```

### 打包失败？
1. 检查 Java 版本：`java -version`（需要 17+）
2. 清理后重试：`mvn clean package`
3. 查看错误日志

### 数据库连接失败？
1. 检查 MySQL 是否运行
2. 确认数据库已创建：`family_management`
3. 检查用户名密码配置

## 📄 许可证

本项目仅供学习和个人使用。

## 👥 联系方式

如有问题，请查看文档或联系开发团队。

