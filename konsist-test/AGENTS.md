# konsist-test/
> L2 | Parent: ../AGENTS.md

## 成员
`build.gradle.kts`：JVM 测试模块；konsist 与 kotlin test 依赖。
`ProjectLayout.kt`：作用域与层判定；appProduction 切片；expectedPackagePrefix。
`LayerRulesTest.kt`：分层规则；domain 无框架导入；包名随层。
`PresentationRulesTest.kt`：表现层规则；ViewModel 命名与位置；动作密封。
`FileSizeTest.kt`：文件行数规则；上限 800 行；超限白名单。
`DocsRulesTest.kt`：文档规则；路由名与屏幕名在代码中存在。
`DesignTokenRulesTest.kt`：设计 token 规则；正则扫描与计数白名单。
`font-weight.txt`：字体粗细匹配计数白名单。
`color-literal.txt`：颜色字面量匹配计数白名单。
`alpha.txt`：alpha 字面量匹配计数白名单。

## 边界
konsist-test 依赖 Konsist 与 kotlin test；不参与应用编译。
测试扫描 core、feature 与应用模块的生产源码。
ProjectLayout 提供层判定与全局作用域。
规则检查分层、命名、文件大小、文档与设计 token。
白名单只准缩减；新增违规使 CI 失败。

[PROTOCOL]: Update this header on change, then check AGENTS.md
