# Maven 命令速查表

## 📦 常用打包命令

### 1. 清理并打包（推荐）
```bash
mvn clean package -DskipTests
```
- `clean`: 清理 target 目录
- `package`: 打包成 JAR 文件
- `-DskipTests`: 跳过测试（加快打包速度）

**打包后的文件位置**: `target/son-0.0.1-SNAPSHOT.jar`

### 2. 打包并运行测试
```bash
mvn clean package
```

### 3. 只清理
```bash
mvn clean
```

### 4. 只编译
```bash
mvn compile
```

### 5. 只打包（不清理）
```bash
mvn package -DskipTests
```

## 🚀 本地运行命令

### 1. 使用 Maven 直接运行
```bash
mvn spring-boot:run
```

### 2. 打包后运行
```bash
# 先打包
mvn clean package -DskipTests

# 再运行
java -jar target/son-0.0.1-SNAPSHOT.jar
```

### 3. 后台运行（Linux/Mac）
```bash
nohup java -jar target/son-0.0.1-SNAPSHOT.jar > app.log 2>&1 &
```

### 4. 指定配置文件运行
```bash
java -jar target/son-0.0.1-SNAPSHOT.jar --spring.config.location=application.properties
```

## 🧪 测试命令

### 1. 运行所有测试
```bash
mvn test
```

### 2. 运行指定测试类
```bash
mvn test -Dtest=SonApplicationTests
```

### 3. 跳过测试
```bash
mvn package -DskipTests
```

## 🔍 依赖管理命令

### 1. 查看依赖树
```bash
mvn dependency:tree
```

### 2. 下载依赖
```bash
mvn dependency:resolve
```

### 3. 查看过期的依赖
```bash
mvn versions:display-dependency-updates
```

### 4. 清理本地仓库
```bash
mvn dependency:purge-local-repository
```

## 🛠️ 其他实用命令

### 1. 查看 Maven 版本
```bash
mvn -version
# 或
mvn -v
```

### 2. 查看项目信息
```bash
mvn help:effective-pom
```

### 3. 安装到本地仓库
```bash
mvn install
```

### 4. 清理并安装
```bash
mvn clean install -DskipTests
```

## 📊 生命周期阶段

Maven 的构建生命周期（按顺序）：

1. **validate** - 验证项目是否正确
2. **compile** - 编译源代码
3. **test** - 运行测试
4. **package** - 打包成 JAR/WAR
5. **verify** - 运行检查验证
6. **install** - 安装到本地仓库
7. **deploy** - 部署到远程仓库

执行某个阶段会自动执行之前的所有阶段。

## 🎯 快速部署流程

### Windows 系统
```bash
# 方式1: 使用脚本
deploy.bat

# 方式2: 手动执行
mvn clean package -DskipTests
```

### Linux/Mac 系统
```bash
# 方式1: 使用脚本
chmod +x deploy.sh
./deploy.sh

# 方式2: 手动执行
mvn clean package -DskipTests
```

### 上传到服务器
```bash
# 使用 scp
scp target/son-0.0.1-SNAPSHOT.jar user@server:/path/to/app/

# 或使用 rsync
rsync -avz target/son-0.0.1-SNAPSHOT.jar user@server:/path/to/app/
```

## ⚙️ Maven 配置优化

### 1. 跳过测试（临时）
```bash
mvn package -DskipTests
```

### 2. 跳过测试（完全跳过，包括编译）
```bash
mvn package -Dmaven.test.skip=true
```

### 3. 多线程构建
```bash
mvn clean package -T 4
# -T 4 表示使用4个线程
```

### 4. 离线模式（使用本地仓库）
```bash
mvn clean package -o
```

### 5. 强制更新依赖
```bash
mvn clean package -U
```

## 🐛 常见问题解决

### 1. 依赖下载失败
```bash
# 清理并重新下载
mvn clean
mvn dependency:purge-local-repository
mvn package
```

### 2. 编译错误
```bash
# 检查 Java 版本（需要 Java 17）
java -version

# 清理后重新编译
mvn clean compile
```

### 3. 打包后 JAR 无法运行
```bash
# 确保使用了 spring-boot-maven-plugin
# 查看 pom.xml 中的 build 配置
```

### 4. 内存不足
```bash
# 设置 Maven 内存
export MAVEN_OPTS="-Xmx1024m -XX:MaxPermSize=256m"
mvn clean package
```

## 📝 与 Gradle 命令对比

| 功能 | Gradle | Maven |
|------|--------|-------|
| 清理 | `./gradlew clean` | `mvn clean` |
| 编译 | `./gradlew compileJava` | `mvn compile` |
| 测试 | `./gradlew test` | `mvn test` |
| 打包 | `./gradlew bootJar` | `mvn package` |
| 运行 | `./gradlew bootRun` | `mvn spring-boot:run` |
| 清理+打包 | `./gradlew clean bootJar` | `mvn clean package` |

## 🔗 相关文档

- [Maven 官方文档](https://maven.apache.org/guides/)
- [Spring Boot Maven Plugin](https://docs.spring.io/spring-boot/docs/current/maven-plugin/reference/html/)
- [Maven 生命周期](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html)

