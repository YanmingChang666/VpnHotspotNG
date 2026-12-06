# 合并里程碑

## M0 — 工程骨架（已完成）

- [x] `E:\Python_progects\VpnHotspotNG` 多模块工程
- [x] `:hotspot` 由 application 改为 library
- [x] `:app` `implementation(project(":hotspot"))`，`minSdk = 29`
- [x] `AngApplication : be.mygod.vpnhotspot.App`
- [x] `HotspotBridge` + `CoreVpnService` 钩子
- [x] 设置页打开热点面板

## M1 — 可编译 Debug APK（已完成）

- [x] 安装 Android SDK / NDK，写好 `local.properties`
- [x] 拉取 `libv2ray.aar` 与 HEV tun `.so` 到 `app/libs`
- [x] 使用预编译 `libvpnhotspotd.so`（`hotspot/src/main/jniLibs`；`-PforceRustDaemon=true` 可强制本地 Rust）
- [x] `external/aosp/hardware/interfaces` 可用
- [x] `gradlew :app:assemblePlaystoreDebug` 成功 → `VpnHotspotNG_2.4.5-hotspot_arm64-v8a-debug.apk`

## M2 — 功能打通

- [x] VPN 连接成功后可选自动启动 LocalOnlyHotspot（`HotspotBridge` + 偏好键）
- [x] 设置页入口打开热点面板
- [ ] 上游网卡自动选中 v2ray `tun` 接口（在热点面板中手动选择亦可）
- [ ] 与现有 `RootLanSharing` 的共存/互斥策略细化
- [ ] 资源 / 主题 / 字符串冲突清理

## M3 — 发布

- [ ] 统一签名与 `applicationId` 策略
- [ ] Firebase 重新配置（可选）或彻底移除
- [ ] GPL 源码发布与更新渠道
