# 酷9 还原工程 (iok-restored)

由 [9602894/iok](https://github.com/9602894/iok) 解包还原而来。原解包是
jadx 反编译输出：5936 个 Java 文件、合并后的资源、assets 与 arm64-v8a
原生库，应用代码经过重度混淆（40 字符 `O0o...` 标识符、字符串 XOR
加密、控制流平坦化）。

## 已做的还原

- **标识符重命名**：369 个混淆标识符（包名、类名、成员名、文件名）
  一致性重命名为短名 `O_####`（包名 `p_####`，jadx 变量 `o_####`），
  映射表见 [DEOBFUSCATION-MAPPING.md](DEOBFUSCATION-MAPPING.md)。
  原始语义名无法仅从解包恢复，映射表可用于追溯。
- **字符串解密**：564 处 `short[]` XOR 加密字符串已静态解密为明文
  字面量（解密入口为 `C0013.m171` 等五个等价方法）。
- **工程结构修复**：原生库移至 `jniLibs/`，Java 资源移至
  `resources/`，移除原签名文件，Manifest 清理，补齐 Gradle Wrapper。
- **反编译错误修复**：`??` 未知类型、非法转义、接口静态初始化、
  bridge synthetic 重复方法、泛型类型变量缺失、包私有类跨包访问、
  `Handler.Callback` 遮蔽等系统性问题已批量修复。后续又系统性修复了
  约 3800 处控制流/异常流错误（未声明异常、不可达 catch/代码、
  变量未初始化、缺失 return、final 重复赋值等）：未受检异常多以
  `try { ... } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }`
  包裹或恢复方法 `throws` 声明。本地 `javac`（JDK 17 + android-35）
  全量编译已清零（0 errors）。
- **桌面代码排除与 compileOnly stub**：Actions 首次构建暴露了桌面
  JDK 类在 Android bootclasspath 不存在的问题（`javax.swing`、
  `java.awt.event`、`sun.misc.Unsafe`、`com.sun.net.httpserver`）。
  Cling/Seamless 的 Swing/AWT 桌面演示代码（`org/seamless/swing/**`、
  `cling/support/shared/**` 中除 `AbstractMap` 外的文件、
  `cling/support/contentdirectory/ui/**`）保留在仓库中，但通过
  `sourceSets` exclude 不参与 Android 构建（已核查 Android 代码无
  引用）。`sun.misc.Unsafe` 与 `com.sun.net.httpserver` 以
  compileOnly stub 提供（源码在 `app/stubs-src/`，编译进
  `app/libs/compile-stubs.jar`，不打包进 APK；运行时分别使用
  Android 系统类与 Android 版 UPnP 配置）。
- **控制流平坦化状态机修复（启动闪退）**：jadx 把平坦化方法的
  出口 `return` 错放在 `while(true){switch(state){...}}` 循环内，
  导致每个状态机方法只执行第一个状态就返回（如 `App.onCreate`
  只跑 `super.onCreate()`、从不设置静态实例与崩溃处理器，
  打开即闪退）。已系统性修复 6 个文件中的 379 个此类方法：
  空出口 case 与 `default` 改为 `return` 结果、删除循环内尾部
  `return`，恢复状态机循环。另在 `App.attachBaseContext` 安装
  早期崩溃日志（写外部文件目录 `crash.log` 后链式调用原处理器，
  不吞异常）；App 自带处理器恢复后会写 `errorLog.txt` 并跳
  CrashActivity。
- **构建配置**：compileSdk 35（原 Manifest 为 35），minSdk 21，
  targetSdk 29 保持不变，Java 17，JDK 脱糖。库代码全部以反编译源码
  形式包含在 `app/src/main/java`，仅注解类库与脱糖运行时为外部
  compileOnly 依赖。namespace 与 applicationId 错开以保留反编译的
  `com.player.ku9pz.R` final 资源 ID（`res/values/public.xml` 固定 ID）。

## 构建

```bash
./gradlew assembleDebug
```

需要 JDK 17 与 Android SDK（platform 35、build-tools 35.0.0）。
GitHub Actions 工作流 `.github/workflows/build.yml` 会在 push 与手动
触发时构建并上传 `ku9-debug-apk` artifact。
`.github/workflows/emulator-smoke.yml` 会在模拟器（API 33、
google_apis、x86_64，依赖 ARM 翻译层运行 arm64 原生库）中安装
APK、启动 LoginActivity 并检查进程存活与 logcat 致命异常，
日志以 `emulator-smoke-logs` artifact 上传。

## 已知限制

- 原始变量名、注释、Kotlin 源码形态不可恢复；控制流平坦化
  状态机已恢复循环语义，但未做可读性层面的去平坦化。
- 部分 jadx 空构造器只补了 `super(...)`，原构造体逻辑（字段赋值、
  `setContentView` 等）已在反编译中丢失，运行时可能出现空指针或
  功能缺失（如 tvbox 的部分 dialog）。
- 个别缺失的反编译方法以返回 `null` 的 stub 补齐（如 p_0023 中
  部分 JS 桥接方法）；部分修复为按上下文推断，未经字节码逐一确认。
- 构建状态以 Actions 最新运行为准。本地已用 android-35
  bootclasspath 模拟验证（ECJ `--release 17` + 无桌面模块的系统
  映像、javac 17、javac `-bootclasspath android.jar` 三路全量
  编译，桌面类缺失错误已清零），但 dex/desugar/打包仍以
  Actions 结果为准。
- 仅包含 arm64-v8a 原生库，与原包一致。
