# 邦点数（已改造完成，可直接编译）

这是基于 EiSiMo/howmany（MIT）改造好的完整安卓项目，**启动页 + 桌面图标 + 应用名已改为「邦点数」**，AI 计数功能与原版完全一致。

## 已做的改造

| 项目 | 改动 |
|---|---|
| 应用名 | how many? → **邦点数**（含中文） |
| 桌面图标 | 深绿底 + 「邦」字 + 金色「点数」，全密度 PNG |
| 启动页 | 新增 SplashActivity，显示 1.2 秒「邦/点数」启动图 |
| 主题 | 新增 Theme.Splash，全屏深绿 |
| AI 逻辑 | **未改动** |

## 方式一：云编译（推荐，本机零安装）

1. 在 GitHub 新建一个空仓库（比如 `bang-dianshu`）
2. 把本目录所有文件上传上去（用网页上传即可，不用装 git）：
   - 进入仓库 → Add file → Upload files → 全选拖入
3. 上传后，点顶部 **Actions** 标签 → 左侧选「构建邦点数 APK」→ 点 **Run workflow** → 绿色按钮确认
4. 等 5–10 分钟，跑完后点进这次构建，页面底部 **Artifacts** 里下载 `bang-dianshu-apk`
5. 解压得到 APK，传到手机安装（首次需允许「安装未知来源应用」）

> 每次改了代码重新上传，再跑一次 workflow 就会产出新 APK。

## 方式二：本地编译

需要 JDK 21 + Android SDK Platform 37 + Build Tools 37，且**装到空间充足的盘**（本机 C 盘仅剩 10GB，建议 D 盘）：

```bash
cd android
./gradlew assembleFossRelease
```

签名需要 `.env`（仓库根目录），格式见 `.env.example`。没有签名也能编出未签名 APK，但需再手动签名才能安装。

## 目录里的关键改造文件

```
android/app/src/main/
├── AndroidManifest.xml                  SplashActivity 为启动入口
├── java/run/moritz/howmany/SplashActivity.kt   启动页逻辑
└── res/
    ├── layout/activity_splash.xml      启动页布局
    ├── drawable/ic_launcher_foreground.xml  → 引用 PNG 图标
    ├── drawable/ic_launcher_background.xml  → 深绿纯色
    ├── drawable-{xhdpi,xxhdpi,xxxhdpi}/bang_splash.png  启动图
    ├── drawable-{mdpi..xxxhdpi}/bang_launcher_foreground.png  图标
    ├── values/themes.xml                Theme.Splash
    └── values/strings.xml               app_name = 邦点数
.github/workflows/build-bang.yml         云编译配置
```

## 想改样式

运行 `D:\workbuddy\2026-12-06-01-43-13\make_icons.py`，改里面的 `GREEN` / `CREAM` / `GOLD` 配色或字体路径，重新生成图标和启动页，覆盖到项目里即可。

## 已知限制

- 需要安卓 12（API 31）以上，仅支持 arm64-v8a（现代 64 位安卓机）。
- APK 约 140MB（内含 AI 模型）。
- 官方精度：约 2/3 图片误差 ≤10%；密集小物体建议裁剪后数、并手动修正误点。
