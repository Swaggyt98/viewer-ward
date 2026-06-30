# viewer-ward

`viewer-ward` 是一款面向智慧病区场景的 Android 平板端应用，也可称为
“Wireless Smart Monitor”。该应用用于连接无线监护设备，并展示或管理患者的
血氧饱和度、心率、呼吸率等生理参数及相关护理记录。

## 功能特性

- 面向 Android 平板的病区监护界面
- 支持蓝牙与 USB 串口设备通信
- 提供登录、用户信息、护理记录、设备管理等页面
- 支持生理数据展示、图表工具和记录管理
- 集成 NFC、摄像头/二维码、录音、MQTT、TensorFlow Lite、语音识别等能力
- 支持通过本地凭据接入 Qianfan 大模型与腾讯 ASR 语音识别服务

## 技术栈

- Android 应用模块：`app`
- 开发语言：Java、Kotlin
- 构建工具：Gradle / Android Gradle Plugin
- Android SDK：`compileSdk 34`、`minSdk 27`、`targetSdk 34`
- 应用 ID：`com.zosoftware.WIM`
- 主要依赖：AndroidX、Material Components、OkHttp、Gson、Fastjson、
  MPAndroidChart、TensorFlow Lite、Paho MQTT、ZXing、Qianfan SDK，以及
  `app/libs` 目录下的本地 AAR/JAR 依赖

## 项目结构

```text
.
├── app/
│   ├── build.gradle
│   ├── libs/
│   └── src/
│       ├── androidTest/
│       ├── main/
│       │   ├── java/com/zosoftware/solid/
│       │   ├── res/
│       │   └── assets/
│       └── test/
├── gradle/
├── build.gradle
├── gradle.properties
├── local.properties.example
└── settings.gradle
```

## 环境要求

- Android Studio
- JDK 17 或更高版本
- Android SDK Platform 34
- 项目已包含 Gradle Wrapper

> 注意：当前项目使用 Android Gradle Plugin 8.4.0，建议使用 JDK 17 构建。
> 如果终端仍在使用 Java 8，Gradle 配置阶段会失败。请在 Android Studio 或
> `JAVA_HOME` 中配置 JDK 17。

## 本地配置

根据示例文件创建本地配置：

```powershell
Copy-Item local.properties.example local.properties
```

然后在 `local.properties` 中填写仅本机使用的配置：

```properties
sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk

QIANFAN_ACCESS_KEY=
QIANFAN_SECRET_KEY=
TENCENT_ASR_SECRET_ID=
TENCENT_ASR_SECRET_KEY=
```

请不要提交 `local.properties`、签名证书或任何真实密钥文件。这些文件已经通过
`.gitignore` 忽略。

## 构建方式

推荐使用 Android Studio 打开项目并等待 Gradle Sync 完成，也可以在终端执行：

```powershell
.\gradlew.bat :app:assembleDebug
```

运行单元测试：

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

## 安全说明

仓库中不应包含真实 API Key、签名证书、访问令牌或本地私有配置。密钥请放在
`local.properties` 或你自己的安全环境中。如果某个密钥曾经出现在 Git 历史、
截图或聊天记录里，请及时到对应平台作废并重新生成。

已忽略的敏感或本地文件包括：

- `local.properties`
- `sign.jks`
- `*.jks`、`*.keystore`、`*.p12`、`*.pem`
- `app/src/main/assets/auth.properties`
- Android Studio 与 Gradle 构建产物

## GitHub 仓库

```text
https://github.com/Swaggyt98/viewer-ward.git
```
