# 无线智能监护仪 Android 客户端

本项目是面向智慧病区场景的 Android 平板端应用，应用名称为“无线智能监护仪”（Wireless Smart Monitor）。客户端用于连接病区监护设备，展示和管理患者的心率、血氧饱和度、呼吸频率、体温及血压等生命体征数据，并提供患者信息、护理评估、麻醉记录和设备管理等功能。

应用以横屏模式运行，通过 BLE 与监护设备通信，并结合 NFC、MQTT、语音识别、语音播报和本地模型等能力，为病区监护与护理工作提供统一的移动端入口。

> 本项目涉及医疗业务和患者个人信息。部署、测试和二次开发时，请遵守所在地区的隐私保护、数据安全和医疗软件相关要求，禁止将真实患者数据、签名证书、API 密钥、访问令牌或生产环境配置提交到代码仓库。

## 项目背景

病区监护数据通常来源于床旁设备、护理人员录入和业务服务，分散的设备操作与记录方式不利于实时观察、风险预警和护理过程追溯。

本项目用于在 Android 平板上统一承载病区监护业务，主要目标包括：

- 连接无线监护设备并展示患者实时生命体征。
- 管理患者基本信息、住院信息、护理记录和设备绑定关系。
- 支持血压测量、MEWS 与 GCS 等护理评估流程。
- 通过图表、告警和语音播报辅助医护人员观察患者状态。
- 为麻醉记录、语音输入及智能辅助能力提供客户端入口。

## 技术栈

| 分类 | 技术 |
| --- | --- |
| 开发语言 | Java、Kotlin |
| 应用平台 | Android，`minSdk 27`、`targetSdk 34`、`compileSdk 34` |
| 构建工具 | Gradle 8.6、Android Gradle Plugin 8.4.0 |
| 界面 | AndroidX、Material Components、View Binding、ConstraintLayout |
| 网络访问 | OkHttp、Volley、Gson、Fastjson |
| 设备通信 | Android BLE、NFC、USB Serial 依赖、Paho MQTT |
| 数据展示 | MPAndroidChart、Waveform |
| 图像与扫码 | Glide、PictureSelector、ZXing |
| 智能能力 | Qianfan SDK、腾讯实时语音识别、本地 TensorFlow Lite 模型、Android TTS |
| 数值计算 | IIRJ、Apache Commons Math |
| 测试 | JUnit 4、AndroidX Test、Espresso |

## 功能特性

### 患者与病区监护

- 展示患者身份、床位、科室、住院信息和过敏信息等资料。
- 实时展示心率、血氧饱和度、呼吸频率、体温、收缩压、舒张压和平均动脉压。
- 使用折线图展示监护数据，并支持图表冻结与恢复。
- 支持按需调整各项生命体征的告警阈值。
- 通过界面提示和 TTS 语音播报告警信息。

### 护理与记录

- 提供护理记录查看与管理入口。
- 支持无创血压测量及血压信号分析。
- 支持改良早期预警评分（MEWS）计算与风险分级。
- 支持格拉斯哥昏迷评分（GCS）录入。
- 提供麻醉计时和麻醉记录相关界面。
- 支持患者转移及设备关联状态提示。

### 设备与扩展能力

- 扫描、连接和断开 BLE 监护设备。
- 通过 NFC 标签读取设备名称和 MAC 地址，辅助完成设备绑定。
- 通过 MQTT 接收或传递设备消息。
- 集成二维码扫描、录音、语音识别和语音播报能力。
- 通过本地 TensorFlow Lite 模型提供端侧推理基础能力。
- 通过本地凭据接入 Qianfan 大模型和腾讯 ASR 服务。

## 项目结构

```text
.
├── app
│   ├── libs                         # 本地 AAR、JAR 和原生依赖
│   ├── src
│   │   ├── main
│   │   │   ├── java/com/zosoftware/solid
│   │   │   │   ├── api             # 网络接口与智能服务调用
│   │   │   │   ├── bean            # 患者、用户及记录数据模型
│   │   │   │   ├── ui              # 登录、首页、监护、记录和设备界面
│   │   │   │   └── utils           # BLE、MQTT、图表、评估和语音工具
│   │   │   ├── res                  # 布局、图片、字符串和主题资源
│   │   │   └── assets               # TensorFlow Lite 模型等应用资源
│   │   ├── test                     # 本地单元测试
│   │   └── androidTest              # Android 仪器化测试
│   ├── build.gradle
│   └── proguard-rules.pro
├── gradle
│   ├── wrapper                      # Gradle Wrapper 配置
│   └── libs.versions.toml           # 插件与 AndroidX 版本目录
├── build.gradle
├── gradle.properties
├── local.properties.example
├── settings.gradle
├── gradlew
└── gradlew.bat
```

## 环境要求

- Android Studio，建议使用与 Android Gradle Plugin 8.4.0 兼容的较新版本
- JDK 17
- Android SDK Platform 34
- Android 8.1（API 27）或更高版本的设备或模拟器
- 真机功能需要支持 BLE 和 NFC；摄像头为可选硬件
- 构建机需要能够访问 Google Maven、Maven Central 和 JitPack

项目已包含 Gradle Wrapper，无需单独安装 Gradle。

## 使用说明

### 1. 获取代码

```bash
git clone git@github.com:Swaggyt98/viewer-ward.git
cd viewer-ward
```

也可以使用 HTTPS 地址：

```bash
git clone https://github.com/Swaggyt98/viewer-ward.git
```

### 2. 配置本地环境

根据示例文件创建仅供本机使用的配置：

```powershell
Copy-Item local.properties.example local.properties
```

Linux 或 macOS：

```bash
cp local.properties.example local.properties
```

在 `local.properties` 中配置 Android SDK 路径，并按需填写第三方服务凭据：

```properties
sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk

QIANFAN_ACCESS_KEY=
QIANFAN_SECRET_KEY=
TENCENT_ASR_SECRET_ID=
TENCENT_ASR_SECRET_KEY=
```

| 配置项 | 说明 | 是否必需 |
| --- | --- | --- |
| `sdk.dir` | 本机 Android SDK 路径 | 是 |
| `QIANFAN_ACCESS_KEY` | Qianfan 服务访问密钥 | 仅使用大模型功能时需要 |
| `QIANFAN_SECRET_KEY` | Qianfan 服务签名密钥 | 仅使用大模型功能时需要 |
| `TENCENT_ASR_SECRET_ID` | 腾讯 ASR 凭据标识 | 仅使用语音识别时需要 |
| `TENCENT_ASR_SECRET_KEY` | 腾讯 ASR 凭据密钥 | 仅使用语音识别时需要 |

不要将包含真实密钥或个人路径的 `local.properties` 提交到 Git。通过 `buildConfigField` 写入的密钥会进入 APK，不适合直接用于不受信任的生产客户端；正式部署时应改为由受控后端代理第三方服务，并使用短期授权凭据。

### 3. 同步项目

使用 Android Studio 打开项目并等待 Gradle Sync 完成。首次同步会下载 Android Gradle Plugin、AndroidX 及其他第三方依赖。

也可以在终端验证 Gradle 环境：

```powershell
.\gradlew.bat tasks
```

Linux 或 macOS：

```bash
./gradlew tasks
```

### 4. 构建调试版本

Windows：

```powershell
.\gradlew.bat :app:assembleDebug
```

Linux 或 macOS：

```bash
./gradlew :app:assembleDebug
```

构建完成后，调试 APK 位于：

```text
app/build/outputs/apk/debug/app-debug.apk
```

### 5. 运行测试

运行本地单元测试：

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

在已连接设备或模拟器上运行仪器化测试：

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest
```

Linux 或 macOS 可将 `.\gradlew.bat` 替换为 `./gradlew`。

### 6. 安装与运行

连接已启用 USB 调试的 Android 设备后，可以通过 Android Studio 运行 `app` 配置，或执行：

```powershell
.\gradlew.bat :app:installDebug
```

应用默认以横屏模式启动。首次使用 BLE、NFC、相机或语音能力时，请根据系统提示授予相应权限；监护设备的服务 UUID、网络地址和端口可在应用的网络设置界面中配置。

### 7. 构建发布版本

```powershell
.\gradlew.bat :app:assembleRelease
```

仓库未提供可公开使用的发布签名配置。正式发布前，请在本地或 CI/CD 环境中配置独立的签名密钥，启用必要的代码压缩与混淆，并完成真机兼容性、安全性和医疗业务验证。

## 主要模块

| 模块 | 位置 | 说明 |
| --- | --- | --- |
| 应用初始化 | `MyApplication.java` | 初始化 MQTT 与 TTS 等全局能力 |
| 登录 | `ui/LoginActivity.java` | 用户登录及 NFC 入口 |
| 首页 | `ui/home/HomeActivity.java` | 横屏主界面与业务模块导航 |
| 患者信息 | `ui/home/user` | 患者资料、住院信息和设备状态 |
| 病区监护 | `ui/home/care` | 生命体征、图表、告警阈值与护理评估 |
| 麻醉记录 | `ui/home/record` | 麻醉计时与记录操作 |
| 设备管理 | `ui/home/device` | BLE 扫描连接与 NFC 设备识别 |
| 网络与智能服务 | `api`、`utils/asr` | 业务请求、Qianfan 与腾讯 ASR 调用 |
| 通用能力 | `utils` | MQTT、BLE、图表、血压分析、TTS 和本地推理 |

具体交互流程、数据字段和设备协议以对应源码及实际联调约定为准。

## 权限与安全建议

- 应用会申请网络、蓝牙、NFC、定位、相机、录音、电话状态、唤醒锁和精确闹钟等权限；发布前应逐项确认必要性并按最小权限原则调整。
- 当前清单允许明文网络流量（`usesCleartextTraffic="true"`）；生产环境应优先使用 HTTPS/MQTTS，并配置 Android Network Security Config。
- 不要提交 `local.properties`、`auth.properties`、`*.jks`、`*.keystore`、患者数据、日志或抓包文件。
- 不要在客户端长期保存可直接访问第三方平台的高权限密钥；生产环境应通过服务端代理、短期令牌和密钥轮换降低泄露风险。
- 对本地保存的患者信息、设备标识和护理记录实施访问控制、加密、脱敏及生命周期管理。
- 正式部署前应完成权限审查、依赖漏洞检查、设备协议校验、离线与弱网测试，以及覆盖关键监护流程的真机测试。
- 本应用不能替代经过批准的医疗设备或临床判断；用于临床场景前应完成适用的法规、质量体系和风险管理流程。

## 相关文件

- `app/build.gradle`：Android 应用、SDK、构建类型和依赖配置。
- `app/src/main/AndroidManifest.xml`：应用组件、硬件特性和权限声明。
- `gradle/libs.versions.toml`：Gradle 插件与 AndroidX 依赖版本。
- `local.properties.example`：本地 SDK 路径和第三方服务凭据模板。
- `app/src/main/assets/model.tflite`：端侧 TensorFlow Lite 模型。

## 许可证

本项目暂未声明开源许可证。在添加许可证之前，默认保留所有权利。如果计划公开开源，请根据项目归属、第三方依赖及医疗业务使用要求选择合适的许可证。
