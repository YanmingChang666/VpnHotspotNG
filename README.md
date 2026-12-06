# VpnHotspotNG

将 [v2rayNG](https://github.com/2dust/v2rayNG) 与 [VPNHotspot](https://github.com/Mygod/VPNHotspot) 合并为**单个 Android App** 的工程骨架。

- **壳 / VPN**：`:app`（`com.v2ray.ang`）
- **热点 / 中继**：`:hotspot`（原 `be.mygod.vpnhotspot`，已改为 Android Library）
- **minSdk**：29（对齐 VPNHotspot）
- **许可证**：整体按 **GPL-3.0**（v2rayNG）分发；VPNHotspot 部分保留 Apache-2.0 归属（见 `NOTICE`）

## 目录

```
VpnHotspotNG/
├── app/                 # v2rayNG 主应用
├── hotspot/             # VPNHotspot mobile → library
├── external/aosp/...    # AIDL 子模块（junction 到上游或自行 submodule）
├── gradle/
├── docs/MERGE.md        # 合并里程碑
└── README.md
```

## 当前进度（里程碑 0）

已完成：

1. 多模块 Gradle 工程（`:app` + `:hotspot`）
2. `AngApplication` 继承 `be.mygod.vpnhotspot.App`
3. `HotspotBridge` 对接 `CoreVpnService` 连接/断开钩子
4. 设置页入口「打开 VPN 热点面板」
5. 版本 catalog 合并、`:hotspot` library 化

尚未完成（见 `docs/MERGE.md`）：

- 自动把热点流量接到已连接的 v2ray VPN
- 完整 Rust `vpnhotspotd` / libv2ray.aar / HEV 原生依赖拉齐
- Firebase / 签名 / 正式发布渠道

## 本机构建前提

1. **JDK 17**（已可用 Temurin 17）
2. **Android Studio** 或 **Android SDK**（API 37 + NDK；本机若未装需自行安装）
3. **Rust + cargo-ndk**（编译 `vpnhotspotd`）
4. **v2rayNG 原生库**：`app/libs/libv2ray.aar` 与 HEV `.so`（参考上游 CI / `compile-hevtun.sh`）
5. Git 长路径：`git config --system core.longpaths true`（AOSP interfaces 需要）

### 建议环境变量

```bat
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot
set ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk
```

在 `local.properties` 中写入：

```
sdk.dir=C\:\\Users\\<你>\\AppData\\Local\\Android\\Sdk
```

### 构建命令（SDK 就绪后）

```bat
gradlew.bat :app:assemblePlaystoreDebug
```

产物大致在 `app/build/outputs/apk/`。

## 临时可用安装包

若暂时无法完成本地编译，官方预编译 APK 仍在：

`E:\Python_progects\downloads\apks\`

## 上游来源

| 组件 | 路径备份 | 上游 |
|------|----------|------|
| v2rayNG | `E:\Python_progects\v2rayNG` | https://github.com/2dust/v2rayNG |
| VPNHotspot | `E:\Python_progects\VPNHotspot` | https://github.com/Mygod/VPNHotspot |
