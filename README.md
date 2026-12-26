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
  `Handler.Callback` 遮蔽等系统性问题已批量修复（持续迭代中）。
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

## 已知限制

- 原始变量名、注释、Kotlin 源码形态不可恢复；控制流平坦化未做
  语义级还原，仅保证可读性与可编译性方向的修复。
- 部分 jadx 反编译错误（变量类型复用、异常变量作用域等）仍在
  逐批修复中，构建状态以 Actions 最新运行为准。
- 仅包含 arm64-v8a 原生库，与原包一致。
