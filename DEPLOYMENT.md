# 部署说明

## 一、MySQL数据库初始化

### 1. 创建数据库和表
在MySQL命令行或客户端工具中执行以下命令：

```bash
# 登录MySQL
mysql -u root -p

# 执行初始化脚本
source D:/YAO/son/src/main/resources/db/schema.sql
source D:/YAO/son/src/main/resources/db/data.sql
```

或者直接复制SQL内容执行：
- 数据库结构脚本：`src/main/resources/db/schema.sql`
- 初始数据脚本：`src/main/resources/db/data.sql`

### 2. 修改数据库连接配置
编辑 `src/main/resources/application.properties`，修改以下配置：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/family_management?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
spring.datasource.username=你的数据库用户名
spring.datasource.password=你的数据库密码
```

## 二、启动后端服务

### 方式1：使用Gradle命令
```bash
# Windows
gradlew.bat bootRun

# Linux/Mac
./gradlew bootRun
```

### 方式2：使用IDE
直接运行 `src/main/java/com/example/son/SonApplication.java`

## 三、Nginx配置信息

### 后端服务地址
- **本地访问地址**: `http://localhost:8080/api`
- **Swagger文档地址**: `http://localhost:8080/api/swagger-ui.html`

### Nginx反向代理配置建议
```nginx
location /api/ {
    proxy_pass http://localhost:8080/api/;
    proxy_set_header Host $host;
    proxy_set_header X-Real-IP $remote_addr;
    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
}
```

## 四、API接口基础路径

所有接口的基础路径为：`http://localhost:8080/api`

如果使用Nginx代理，则为：`http://你的域名或IP/api`

## 五、测试

启动成功后访问：
- Swagger API文档：http://localhost:8080/api/swagger-ui.html
- 测试登录接口：POST http://localhost:8080/api/auth/login

