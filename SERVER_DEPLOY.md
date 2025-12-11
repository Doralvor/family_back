# 服务器部署说明

## 一、配置说明

### 1. Nginx 配置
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

### 2. 应用配置
- **端口**: 8079
- **Context Path**: 无（由 Nginx 处理路径映射）
- **文件上传限制**: 300MB
- **数据库**: localhost:3306/family_management

### 3. 访问地址
- **API 基础路径**: `http://你的域名/family/`
- **Swagger 文档**: `http://你的域名/family/swagger-ui.html`
- **API 文档**: `http://你的域名/family/v3/api-docs`

## 二、本地打包

### Windows 系统
```bash
# 方式1: 使用脚本
deploy.bat

# 方式2: 手动执行
gradlew.bat clean
gradlew.bat bootJar
```

### Linux/Mac 系统
```bash
# 方式1: 使用脚本
chmod +x deploy.sh
./deploy.sh

# 方式2: 手动执行
./gradlew clean
./gradlew bootJar
```

打包后的文件位置: `build/libs/son-0.0.1-SNAPSHOT.jar`

## 三、上传到服务器

```bash
# 使用 scp 上传
scp build/libs/son-0.0.1-SNAPSHOT.jar user@your-server:/path/to/app/

# 或使用 FTP/SFTP 工具上传
```

## 四、服务器部署

### 1. 首次部署

```bash
# 进入应用目录
cd /path/to/app/

# 启动应用
nohup java -jar son-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

# 查看启动日志
tail -f app.log
```

### 2. 更新部署

```bash
# 1. 查找进程
ps -ef | grep son-0.0.1-SNAPSHOT.jar

# 2. 停止旧进程
kill -9 <PID>

# 3. 备份旧版本（可选）
mv son-0.0.1-SNAPSHOT.jar son-0.0.1-SNAPSHOT.jar.bak

# 4. 上传新版本
# (使用 scp 或 FTP 工具)

# 5. 启动新版本
nohup java -jar son-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

# 6. 查看启动日志
tail -f app.log
```

### 3. 常用命令

```bash
# 查看应用进程
ps -ef | grep son-0.0.1-SNAPSHOT.jar

# 查看实时日志
tail -f app.log

# 查看最近 100 行日志
tail -n 100 app.log

# 搜索错误日志
grep -i error app.log

# 停止应用
kill -9 <PID>

# 查看端口占用
netstat -tunlp | grep 8079
lsof -i:8079
```

## 五、数据库准备

确保服务器上的 MySQL 已经初始化：

```bash
# 登录 MySQL
mysql -u root -p

# 执行初始化脚本
source /path/to/schema.sql
source /path/to/data.sql

# 或者手动创建
CREATE DATABASE IF NOT EXISTS family_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 六、测试接口

### 1. 测试登录接口
```bash
curl -X POST http://你的域名/family/auth/login \
  -H "Content-Type: application/json" \
  -d '{"pinCode":"1234"}'
```

### 2. 访问 Swagger 文档
浏览器打开: `http://你的域名/family/swagger-ui.html`

## 七、故障排查

### 1. 应用无法启动
```bash
# 查看日志
tail -f app.log

# 检查端口是否被占用
netstat -tunlp | grep 8079

# 检查 Java 版本（需要 Java 17+）
java -version
```

### 2. 数据库连接失败
```bash
# 检查 MySQL 是否运行
systemctl status mysql

# 测试数据库连接
mysql -u root -p -h localhost -P 3306
```

### 3. Nginx 代理失败
```bash
# 检查 Nginx 配置
nginx -t

# 重启 Nginx
systemctl restart nginx

# 查看 Nginx 日志
tail -f /var/log/nginx/error.log
```

## 八、性能优化建议

### 1. JVM 参数优化
```bash
nohup java -Xms512m -Xmx1024m -XX:+UseG1GC \
  -jar son-0.0.1-SNAPSHOT.jar > app.log 2>&1 &
```

### 2. 使用 systemd 管理服务
创建 `/etc/systemd/system/family-management.service`:

```ini
[Unit]
Description=Family Management System
After=network.target

[Service]
Type=simple
User=your-user
WorkingDirectory=/path/to/app
ExecStart=/usr/bin/java -jar son-0.0.1-SNAPSHOT.jar
Restart=on-failure
RestartSec=10

[Install]
WantedBy=multi-user.target
```

启动服务:
```bash
systemctl daemon-reload
systemctl start family-management
systemctl enable family-management
systemctl status family-management
```

