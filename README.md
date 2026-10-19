# Allatori 重构源码

从反编译结果整理出的 Allatori 9.9 Java 源码。入口仍为 `com.allatori.Obfuscate`，
原有 Ant、Eclipse 和 WTK 扩展点保持不变。

> 感谢：这次的反混淆全靠一个好人的中专站让我免费使用了 6 个小时的 deepseek4.1flash。

## 目录结构

| 路径 | 内容 |
| --- | --- |
| `src/main/java` | 614 个 Java 源文件，按职责分包 |
| `src/main/resources` | `plugin.xml`（Eclipse 扩展点） |
| `lib/` | 16 个第三方依赖 jar（Ant、Eclipse RCP/JDT，已内联） |
| `stubs/` | 23 个 J2ME / Eclipse 编译桩（`com.sun.kvem` 等无公开构件） |
| `demo/smoke/` | 冒烟测试固定输入（`TEST.jar` + `sd.xml`） |
| `gradle/` | Gradle wrapper（8.10.2） |
| `scripts/verify.ps1` | 验证入口，委托给 Gradle |

构建产物：`build/gradle/libs/allatori.jar`，冒烟输出：`build/smoke/`。

## 源码分包

| 包 | 职责 |
| --- | --- |
| `com.allatori` | 命令行/水印/栈追踪入口，以及少量全局入口类型 |
| `com.allatori.app` | 混淆流程编排、归档输入输出、运行上下文 |
| `com.allatori.classfile.attribute` | class 属性表、StackMap/verification 属性和通用属性模型 |
| `com.allatori.classfile.attribute.annotation` | 运行时注解、类型注解和注解元素值 |
| `com.allatori.classfile.constpool` | 常量池、常量和引用项 |
| `com.allatori.classfile.model` | 类、方法、字段和成员模型 |
| `com.allatori.classfile.parser` | class 文件读取、加载和仓库 |
| `com.allatori.classfile.type` | 类型描述符、类型签名和类型比较 |
| `com.allatori.classfile.visitor` | class/方法/字段访问器 |
| `com.allatori.classfile.writer` | class、方法、模块和常量池写出 |
| `com.allatori.classfile.html` | class 文件 HTML 反汇编输出 |
| `com.allatori.bytecode.instruction` | JVM 指令入口接口和指令基础类型 |
| `com.allatori.bytecode.instruction.*` | 按操作码语义拆分的指令族：`arithmetic`、`array`、`branch`、`compare`、`constant`、`conversion`、`field`、`invoke`、`loadstore`、`misc`、`object`、`returns`、`stack` |
| `com.allatori.bytecode.model` | 指令节点、句柄、边和标签模型 |
| `com.allatori.bytecode.analysis` | 指令匹配、JSR/RET 和异常流分析 |
| `com.allatori.bytecode.stack` | 操作数栈与模拟栈 |
| `com.allatori.bytecode.support` | 操作码常量、比较器和工厂 |
| `com.allatori.bytecode.visitor` | 指令访问协议与适配器 |
| `com.allatori.analysis.flow` | 基本块、控制流图、支配树和控制流策略 |
| `com.allatori.analysis.hierarchy` | 类层级图、层级上下文和排序比较器 |
| `com.allatori.analysis.reorder` | 类成员重排上下文 |
| `com.allatori.analysis.verifier` | 字节码校验状态、结果、错误和校验访问器 |
| `com.allatori.analysis.verifier.gui` | 校验器 Swing 界面 |
| `com.allatori.analysis.cli` | 校验器命令行入口 |
| `com.allatori.transform` | 字符串加密、成员处理和混淆变换 |
| `com.allatori.naming` | 名称生成、重命名映射和名称过滤 |
| `com.allatori.config` | XML 配置、策略和输入输出设置 |
| `com.allatori.util` | IO、日志、随机数、异常和小型公共工具 |
| `com.allatori.gui` | 通用 Swing 列表/对话框组件 |
| `com.allatori.ant` / `eclipse` / `wtk` | 外部工具集成入口 |

## 构建

**Gradle 是唯一权威构建系统。** 需要 JDK 21（编译目标为 `--release 8`），
依赖与编译桩已内联在项目内，无需任何外部目录。

在项目目录（本 README 所在目录）执行：

```powershell
.\gradlew.bat jar
```

输出：

```text
build/gradle/libs/allatori.jar
```

直接运行：

```powershell
java -jar build\gradle\libs\allatori.jar sd.xml
```

`pom.xml` 仅作为 IDE（IntelliJ / Eclipse m2e）导入时的辅助描述，不保证等价
复现 Gradle 构建（stubs 源码集、manifest、冒烟任务均只在 Gradle 中定义）。

## 验证

```powershell
.\gradlew.bat check
```

或者：

```powershell
.\scripts\verify.ps1              # 完整验证：编译 + jar + 冒烟
.\scripts\verify.ps1 -SkipBuild   # 只跑冒烟，复用已有 jar
```

验证内容：

- 614 个 Java 源文件全部编译通过；
- 生成的 JAR 包含 `com/allatori/Obfuscate.class` 与 `plugin.xml`；
- 清单中 `Main-Class` 为 `com.allatori.Obfuscate`；
- 用 `demo/smoke` 的固定输入执行一次真实混淆，确认 `build/smoke/obf.jar`
  和 `build/smoke/obfuscation-log.xml` 生成。

## 命名约定

- 类、接口和枚举使用 UpperCamelCase 名词短语；
- 方法和参数使用 lowerCamelCase 动词短语；
- 字段使用 lowerCamelCase 名词，常量使用 UPPER_SNAKE_CASE；
- 保留 `Obfuscate`、`StackTrace`、`Watermark` 等外部入口名称。

## 来源与限制

本项目是从反编译结果重建的独立工程，不是 Allatori 官方发布版本，也不代表
Smardec Inc. 的认可或授权。名称恢复、控制流修复和字节码写出经过构建及示例
冒烟测试，但不能据此保证所有输入上的行为与原始发行版完全一致。

## 法律与免责声明

**隶属关系**：本项目是一个独立的社区开发项目，并非官方 Allatori 产品。未经 Smardec Inc. 批准或关联。

**资产与代码**：该仓库中不直接分发专有资源或未混淆的原始源代码。（所有第三方资产和代码均归各自所有者所有。）
