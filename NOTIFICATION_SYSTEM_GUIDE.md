# 通知系统集成指南

## 📋 目录
1. [系统概述](#系统概述)
2. [Phase 1: 后端通知系统（已完成✅）](#phase-1-后端通知系统已完成)
3. [Phase 2: 厂商推送SDK集成（待完成）](#phase-2-厂商推送sdk集成待完成)
4. [Phase 3: Android客户端开发（待完成）](#phase-3-android客户端开发待完成)
5. [Phase 4: 应用商店上线（待完成）](#phase-4-应用商店上线待完成)

---

## 系统概述

### 架构设计
```
┌─────────────┐      ┌──────────────┐      ┌─────────────┐
│  业务层     │ ───> │  通知服务层  │ ───> │  推送服务层 │
│ (Service)   │      │ Notification │      │    Push     │
└─────────────┘      └──────────────┘      └─────────────┘
                            │                      │
                            ▼                      ▼
                     ┌──────────────┐      ┌─────────────┐
                     │  数据库存储  │      │ 厂商推送SDK │
                     │  (MySQL)     │      │ (HMS/Mi...) │
                     └──────────────┘      └─────────────┘
```

### 通知类型
| 类型 | 说明 | 触发场景 |
|------|------|----------|
| TODO_CREATED | 待办创建 | 创建待办事项时 |
| TODO_ASSIGNED | 待办分配 | 分配待办给他人时 |
| TODO_COMPLETED | 待办完成 | 完成待办事项时 |
| TODO_COMMENT | 待办评论 | 评论待办事项时 |
| TODO_DUE_SOON | 待办即将到期 | 定时检查到期时间 |
| PURCHASE_CREATED | 购置物品创建 | 创建购置物品时 |
| PURCHASE_COMMENT | 购置物品评论 | 评论购置物品时 |
| PURCHASE_BOUGHT | 购置物品购买 | 标记购买时 |
| MENTION | @提及 | 评论中@某人时 |

### 推送通道
| 厂商 | 推送通道 | SDK名称 |
|------|----------|---------|
| 华为 | HMS | HMS Push Kit |
| 小米 | MIPUSH | MiPush SDK |
| OPPO | OPUSH | OPPO Push SDK |
| vivo | VPUSH | vivo Push SDK |
| 魅族 | FLYME | Flyme Push SDK |
| Google | FCM | Firebase Cloud Messaging |

---

## Phase 1: 后端通知系统（已完成✅）

### 1.1 数据库初始化

**执行SQL脚本：**
```bash
mysql -u root -p < notification_system_init.sql
```

**创建的表：**
- `notification` - 通知记录表
- `user_device` - 用户设备表
- `push_log` - 推送日志表
- `notification_setting` - 通知设置表
- `notification_template` - 通知模板表

### 1.2 已创建的文件

**实体类 (Entity):**
- `Notification.java` - 通知实体
- `UserDevice.java` - 设备实体
- `PushLog.java` - 推送日志实体
- `NotificationSetting.java` - 通知设置实体
- `NotificationTemplate.java` - 通知模板实体

**DTO:**
- `NotificationVO.java` - 通知视图对象
- `DeviceRegisterRequest.java` - 设备注册请求
- `NotificationSettingRequest.java` - 通知设置请求

**枚举:**
- `NotificationType.java` - 通知类型枚举
- `PushChannel.java` - 推送通道枚举

**Mapper:**
- `NotificationMapper.java`
- `UserDeviceMapper.java`
- `PushLogMapper.java`
- `NotificationSettingMapper.java`
- `NotificationTemplateMapper.java`

**Service:**
- `NotificationService.java` - 通知核心服务
- `UserDeviceService.java` - 设备管理服务
- `PushService.java` - 推送服务
- `NotificationSettingService.java` - 通知设置服务
- `NotificationTemplateService.java` - 模板服务

**Push Adapters:**
- `PushAdapter.java` - 推送适配器接口
- `HuaweiPushAdapter.java` - 华为推送适配器
- `XiaomiPushAdapter.java` - 小米推送适配器
- `OppoPushAdapter.java` - OPPO推送适配器
- `VivoPushAdapter.java` - vivo推送适配器
- `MeizuPushAdapter.java` - 魅族推送适配器

**Controller:**
- `NotificationController.java` - 通知API
- `DeviceController.java` - 设备管理API
- `NotificationSettingController.java` - 通知设置API

**Config:**
- `AsyncConfig.java` - 异步配置（启用@Async）

### 1.3 业务集成

已在以下服务中集成通知触发：
- ✅ `TodoItemService.create()` - 待办创建/分配通知
- ✅ `TodoItemService.updateStatus()` - 待办完成通知
- ✅ `CommentService.addComment()` - 评论通知
- ✅ `PurchaseItemService.markPurchase()` - 购买通知

### 1.4 API接口

**通知管理：**
- `GET /notifications` - 获取通知列表
- `GET /notifications/unread-count` - 获取未读数量
- `PUT /notifications/{id}/read` - 标记已读
- `PUT /notifications/read-all` - 全部标记已读
- `DELETE /notifications/{id}` - 删除通知

**设备管理：**
- `POST /devices/register` - 注册设备
- `POST /devices/unregister` - 注销设备
- `GET /devices` - 获取设备列表

**通知设置：**
- `GET /notification-settings/{memberId}` - 获取设置
- `PUT /notification-settings` - 更新设置

---

## Phase 2: 厂商推送SDK集成（待完成）

### 2.1 前置准备

#### 注册开发者账号
1. **华为开发者联盟**: https://developer.huawei.com/
2. **小米开放平台**: https://dev.mi.com/
3. **OPPO开放平台**: https://open.oppomobile.com/
4. **vivo开放平台**: https://dev.vivo.com.cn/
5. **魅族开放平台**: https://open.flyme.cn/

#### 创建应用并获取凭证
每个平台都需要：
- 创建应用
- 获取 App ID / App Key / App Secret
- 配置应用包名
- 申请推送权限

### 2.2 Maven依赖配置

在 `pom.xml` 中添加：

```xml
<dependencies>
    <!-- 华为 HMS Push -->
    <dependency>
        <groupId>com.huawei.hms</groupId>
        <artifactId>push</artifactId>
        <version>6.11.0.300</version>
    </dependency>

    <!-- 小米 MiPush -->
    <dependency>
        <groupId>com.xiaomi</groupId>
        <artifactId>mipush-sdk</artifactId>
        <version>5.0.8</version>
    </dependency>

    <!-- OPPO Push -->
    <dependency>
        <groupId>com.heytap.msp</groupId>
        <artifactId>push</artifactId>
        <version>3.1.0</version>
    </dependency>

    <!-- vivo Push (需要从官网下载jar包手动安装) -->
    <!-- 魅族 Flyme Push -->
    <dependency>
        <groupId>com.meizu.flyme.internet</groupId>
        <artifactId>push-internal</artifactId>
        <version>4.1.4</version>
    </dependency>
</dependencies>
```

### 2.3 配置文件

在 `application.yml` 中添加推送配置：

```yaml
push:
  huawei:
    app-id: "your_huawei_app_id"
    app-secret: "your_huawei_app_secret"
    api-url: "https://push-api.cloud.huawei.com"

  xiaomi:
    app-secret: "your_xiaomi_app_secret"
    package-name: "com.example.son"

  oppo:
    app-key: "your_oppo_app_key"
    master-secret: "your_oppo_master_secret"

  vivo:
    app-id: "your_vivo_app_id"
    app-key: "your_vivo_app_key"
    app-secret: "your_vivo_app_secret"

  meizu:
    app-id: "your_meizu_app_id"
    app-secret: "your_meizu_app_secret"
```

### 2.4 实现推送适配器

每个 `*PushAdapter.java` 文件中都有详细的TODO注释，按照注释实现即可。

**示例 - 华为推送实现：**

```java
@Service
@RequiredArgsConstructor
public class HuaweiPushAdapter implements PushAdapter {

    @Value("${push.huawei.app-id}")
    private String appId;

    @Value("${push.huawei.app-secret}")
    private String appSecret;

    @Override
    public PushResult sendPush(String pushToken, String title, String content, Map<String, String> extraData) {
        try {
            // 1. 获取访问令牌
            String accessToken = getAccessToken();

            // 2. 构建推送消息
            JSONObject message = new JSONObject();
            message.put("validate_only", false);

            JSONObject notification = new JSONObject();
            notification.put("title", title);
            notification.put("body", content);

            JSONObject androidConfig = new JSONObject();
            androidConfig.put("notification", notification);

            message.put("android", androidConfig);
            message.put("token", Arrays.asList(pushToken));

            // 3. 发送HTTP请求
            String url = "https://push-api.cloud.huawei.com/v1/" + appId + "/messages:send";
            // ... HTTP请求实现

            return new PushResult(true, "200", "推送成功");
        } catch (Exception e) {
            return new PushResult(false, "500", e.getMessage());
        }
    }

    private String getAccessToken() {
        // 实现OAuth2认证获取token
        // ...
    }
}
```

### 2.5 测试推送

创建测试接口验证推送功能：

```java
@RestController
@RequestMapping("/test")
public class PushTestController {

    @Autowired
    private PushService pushService;

    @PostMapping("/push")
    public Result<String> testPush(@RequestParam Long memberId) {
        pushService.sendPushAsync(memberId, "测试通知", "这是一条测试推送消息", null);
        return Result.success("推送已发送");
    }
}
```

---

## Phase 3: Android客户端开发（待完成）

### 3.1 项目结构

```
app/
├── src/main/java/com/example/son/
│   ├── push/
│   │   ├── PushManager.kt              # 推送管理器
│   │   ├── HuaweiPushService.kt        # 华为推送服务
│   │   ├── XiaomiPushReceiver.kt       # 小米推送接收器
│   │   ├── OppoPushService.kt          # OPPO推送服务
│   │   ├── VivoPushReceiver.kt         # vivo推送接收器
│   │   └── MeizuPushReceiver.kt        # 魅族推送接收器
│   ├── notification/
│   │   ├── NotificationHelper.kt       # 通知辅助类
│   │   └── NotificationActivity.kt     # 通知详情页
│   └── api/
│       └── NotificationApi.kt          # 通知API接口
└── build.gradle
```

### 3.2 Gradle依赖

```gradle
dependencies {
    // 华为 HMS Push
    implementation 'com.huawei.hms:push:6.11.0.300'

    // 小米 MiPush
    implementation 'com.xiaomi.mipush:mipush-sdk:5.0.8'

    // OPPO Push
    implementation 'com.heytap.msp:push:3.1.0'

    // vivo Push
    implementation 'com.vivo.push:pushsdk:3.0.0.4'

    // 魅族 Flyme Push
    implementation 'com.meizu.flyme.internet:push-internal:4.1.4'

    // Retrofit for API calls
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
}
```

### 3.3 推送管理器实现

**PushManager.kt:**

```kotlin
object PushManager {

    fun init(context: Context) {
        val brand = Build.MANUFACTURER.uppercase()

        when {
            brand.contains("HUAWEI") || brand.contains("HONOR") -> {
                initHuaweiPush(context)
            }
            brand.contains("XIAOMI") || brand.contains("REDMI") -> {
                initXiaomiPush(context)
            }
            brand.contains("OPPO") -> {
                initOppoPush(context)
            }
            brand.contains("VIVO") -> {
                initVivoPush(context)
            }
            brand.contains("MEIZU") -> {
                initMeizuPush(context)
            }
            else -> {
                // 使用FCM或其他通用方案
            }
        }
    }

    private fun initHuaweiPush(context: Context) {
        HmsMessaging.getInstance(context).turnOnPush().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                // 获取Token
                HmsMessaging.getInstance(context).token
            }
        }
    }

    // ... 其他厂商初始化

    fun registerDevice(token: String, channel: String) {
        // 调用后端API注册设备
        val request = DeviceRegisterRequest(
            memberId = getCurrentMemberId(),
            deviceType = "ANDROID",
            deviceBrand = Build.MANUFACTURER,
            deviceModel = Build.MODEL,
            osVersion = Build.VERSION.RELEASE,
            appVersion = getAppVersion(),
            pushToken = token,
            pushChannel = channel
        )

        // Retrofit API call
        apiService.registerDevice(request).enqueue(...)
    }
}
```

### 3.4 AndroidManifest.xml配置

```xml
<manifest>
    <!-- 权限 -->
    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />

    <application>
        <!-- 华为 HMS Push -->
        <service
            android:name=".push.HuaweiPushService"
            android:exported="false">
            <intent-filter>
                <action android:name="com.huawei.push.action.MESSAGING_EVENT" />
            </intent-filter>
        </service>

        <!-- 小米 MiPush -->
        <service
            android:name="com.xiaomi.push.service.XMPushService"
            android:enabled="true"
            android:process=":pushservice" />

        <receiver
            android:name=".push.XiaomiPushReceiver"
            android:exported="true">
            <intent-filter>
                <action android:name="com.xiaomi.mipush.RECEIVE_MESSAGE" />
            </intent-filter>
        </receiver>

        <!-- OPPO Push -->
        <service
            android:name=".push.OppoPushService"
            android:permission="com.coloros.mcs.permission.SEND_MCS_MESSAGE">
            <intent-filter>
                <action android:name="com.coloros.mcs.action.RECEIVE_MCS_MESSAGE" />
            </intent-filter>
        </service>

        <!-- vivo Push -->
        <receiver android:name=".push.VivoPushReceiver">
            <intent-filter>
                <action android:name="com.vivo.pushclient.action.RECEIVE" />
            </intent-filter>
        </receiver>

        <!-- 魅族 Flyme Push -->
        <receiver android:name=".push.MeizuPushReceiver">
            <intent-filter>
                <action android:name="com.meizu.flyme.push.intent.MESSAGE" />
                <action android:name="com.meizu.flyme.push.intent.REGISTER.FEEDBACK" />
            </intent-filter>
        </receiver>
    </application>
</manifest>
```

---

## Phase 4: 应用商店上线（待完成）

### 4.1 应用资质准备清单

#### 必备材料
- [ ] **应用APK包**（已签名）
- [ ] **应用图标**（各尺寸：512x512, 192x192, 144x144, 96x96, 72x72, 48x48）
- [ ] **应用截图**（至少3张，建议5张）
- [ ] **应用描述**（简短描述 + 详细描述）
- [ ] **隐私政策URL**（必须）
- [ ] **用户协议URL**（必须）
- [ ] **应用分类**（工具类/生活类）
- [ ] **版本更新说明**

#### 可选但建议准备
- [ ] **软件著作权证书**（提高审核通过率）
- [ ] **ICP备案号**（如果有服务器）
- [ ] **宣传视频**（提高下载转化率）
- [ ] **开发者资质**（企业营业执照或个人身份证）

### 4.2 各应用商店提交指南

#### 华为应用市场 (AppGallery)
1. 注册开发者账号：https://developer.huawei.com/consumer/cn/
2. 实名认证（个人或企业）
3. 创建应用 → 上传APK → 填写应用信息
4. 提交审核（通常1-3个工作日）
5. **特殊要求**：
   - 必须集成HMS Core
   - 隐私政策必须包含华为相关条款
   - 需要通过安全检测

#### 小米应用商店
1. 注册账号：https://dev.mi.com/distribute
2. 开发者认证（￥300认证费）
3. 创建应用 → 上传APK
4. 填写应用信息（包括MiPush配置）
5. 提交审核（通常1-2个工作日）

#### OPPO软件商店
1. 注册账号：https://open.oppomobile.com/
2. 开发者认证
3. 创建应用 → 上传APK
4. 填写应用信息
5. 提交审核（通常2-3个工作日）

#### vivo应用商店
1. 注册账号：https://dev.vivo.com.cn/
2. 开发者认证
3. 创建应用 → 上传APK
4. 填写应用信息
5. 提交审核（通常2-3个工作日）

#### 魅族应用商店
1. 注册账号：https://open.flyme.cn/
2. 开发者认证
3. 创建应用 → 上传APK
4. 填写应用信息
5. 提交审核（通常1-2个工作日）

#### 腾讯应用宝
1. 注册账号：https://open.tencent.com/
2. 开发者认证
3. 创建应用 → 上传APK
4. 填写应用信息
5. 提交审核（通常2-5个工作日）

### 4.3 应用签名

**生成签名密钥：**
```bash
keytool -genkey -v -keystore family-management.keystore \
  -alias family-management \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000
```

**在 build.gradle 中配置签名：**
```gradle
android {
    signingConfigs {
        release {
            storeFile file("family-management.keystore")
            storePassword "your_store_password"
            keyAlias "family-management"
            keyPassword "your_key_password"
        }
    }

    buildTypes {
        release {
            signingConfig signingConfigs.release
            minifyEnabled true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
    }
}
```

### 4.4 隐私政策和用户协议模板

**隐私政策要点：**
- 收集的信息类型（设备信息、推送Token）
- 信息使用目的（推送通知）
- 第三方SDK列表（华为HMS、小米MiPush等）
- 用户权利（查看、删除、撤回授权）
- 联系方式

**用户协议要点：**
- 服务内容说明
- 用户行为规范
- 免责声明
- 服务变更和终止
- 争议解决

### 4.5 审核常见问题

#### 被拒原因及解决方案
1. **缺少隐私政策**
   - 解决：在应用内和商店页面都提供隐私政策链接

2. **权限申请不合理**
   - 解决：只申请必要权限，并在申请时说明用途

3. **应用崩溃或功能异常**
   - 解决：充分测试，使用Bugly等崩溃收集工具

4. **应用描述与实际功能不符**
   - 解决：如实描述应用功能

5. **包含违规内容**
   - 解决：检查应用内容，确保符合法律法规

---

## 📊 进度总结

### 已完成 ✅
- [x] Phase 1: 后端通知系统开发
  - [x] 数据库设计和创建
  - [x] 实体类和DTO
  - [x] Mapper接口
  - [x] Service服务层
  - [x] Controller API层
  - [x] 业务集成（待办、评论、购买）
  - [x] 异步配置

### 进行中 🔄
- [ ] Phase 2: 厂商推送SDK集成
  - [ ] 注册各厂商开发者账号
  - [ ] 获取推送凭证
  - [ ] 添加Maven依赖
  - [ ] 实现推送适配器
  - [ ] 测试推送功能

### 待开始 ⏳
- [ ] Phase 3: Android客户端开发
- [ ] Phase 4: 应用商店上线

---

## 🔗 相关链接

### 官方文档
- [华为HMS Push文档](https://developer.huawei.com/consumer/cn/doc/development/HMSCore-Guides/service-introduction-0000001050040060)
- [小米MiPush文档](https://dev.mi.com/console/doc/detail?pId=230)
- [OPPO Push文档](https://open.oppomobile.com/wiki/doc#id=10196)
- [vivo Push文档](https://dev.vivo.com.cn/documentCenter/doc/365)
- [魅族Flyme Push文档](https://open.flyme.cn/open-web/views/push.html)

### 应用商店
- [华为应用市场](https://appgallery.huawei.com/)
- [小米应用商店](https://app.mi.com/)
- [OPPO软件商店](https://www.heytap.com/cn/app)
- [vivo应用商店](https://www.vivo.com.cn/app-store)
- [魅族应用商店](https://app.meizu.com/)
- [腾讯应用宝](https://sj.qq.com/)

---

## 💡 下一步行动

### 立即可做
1. **执行数据库初始化脚本**
   ```bash
   mysql -u root -p < notification_system_init.sql
   ```

2. **启动Spring Boot应用测试API**
   ```bash
   mvn spring-boot:run
   ```

3. **访问Swagger文档测试接口**
   ```
   http://localhost:8080/swagger-ui.html
   ```

### 需要你完成
1. **注册各厂商开发者账号**（需要1-2周时间）
2. **准备应用资质材料**（软著、ICP备案等）
3. **开发Android客户端**（或提供现有代码让我帮你集成）

### 我可以继续帮你
1. **实现具体的推送适配器**（提供凭证后）
2. **生成Android推送模块代码**
3. **编写测试用例**
4. **优化通知系统性能**

---

**有任何问题随时问我！** 🚀

#### 创建应用并获取凭证
每个平台都需要：
- 创建应用
- 获取 App ID / App Key / App Secret
- 配置应用包名
- 申请推送权限

### 2.2 Maven依赖配置

在 `pom.xml` 中添加：

```xml
<dependencies>
    <!-- 华为 HMS Push -->
    <dependency>
        <groupId>com.huawei.hms</groupId>
        <artifactId>push</artifactId>
        <version>6.11.0.300</version>
    </dependency>

    <!-- 小米 MiPush -->
    <dependency>
        <groupId>com.xiaomi</groupId>
        <artifactId>mipush-sdk</artifactId>
        <version>5.0.8</version>
    </dependency>

    <!-- OPPO Push -->
    <dependency>
        <groupId>com.heytap.msp</groupId>
        <artifactId>push</artifactId>
        <version>3.1.0</version>
    </dependency>

    <!-- vivo Push -->
</dependencies>
```


