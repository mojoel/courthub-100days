# HANDOFF：授课断点与接续状态

最近更新：2026-12-06 16:41（Day 7 收周主线完成，停在可提交点准备切 Week 2）。
执行计划以 `plan-to-2027-02-01.md`（含 2026-12-01「五次调整」）为最高优先级：
- **期末稳扎期（2026-12-01 ～ 2027-01-10）**：每日上限 **2.5h**（约 100h）；
- **全天候冲刺期（2027-01-11 ～ 2027-02-28）**：每日至少 **6h**（约 282–294h）；
- **完工与开投节点**：总完工顺延至 **2027-03-01 前**，赶 **2 月底～3 月初暑期实习网申窗口**；主攻 **Java 后端（含 AI 亮点）** 与 **Java+AI 应用后端**（不临时双修 Python）。
- **三条日常微调**：① 每天先做算法与八股卡再推项目；② 12 月下旬起周末加 1 题牛客 ACM `BufferedReader` 输入输出；③ 1 月加 1 次 AI Coding 长 README + 单元测试模拟。
- **协作与 Obsidian 规则（2026-12-05 更新，2026-12-06 升级全局前端技能）**：停用 Codex Astra，改用原生 `/swarm` 双外援（平时保持 `waiting` 不耗额度，不随便 `kill`）。概念讲解、换角度重讲与日常答疑由 Hydrogen（协调者）自己负责，不外派；**Neon（`gemini-4-neon-high`）** 负责所有前端页面设计生成（须先按全局规则 `C:\Users\zanliz\.gemini\config\rules\frontend-aesthetics-global.md` 读 `frontend-aesthetics` 路由风格卡）、超长文档通读整理、练习题/测试用例/八股卡/简历初稿，以及课后根据 Hydrogen 整理的真实互动与卡点素材生成图文并茂的 Obsidian 笔记（放入 `C:\Users\zanliz\Documents\Obsidian Vault\CourtHub-Java冲刺\`，Hydrogen 负责复核真实性）；**Carbon（默认 `gemini-4-carbon-medium`）** 负责每周代码交叉复审与阶段合并前审计（Hydrogen 过滤误报后才转学生）、重模块开工前架构复核及 2 月模拟面试官，遇到**连败两次独立深度诊断**或**高风险核心链路终审**（MySQL 防超订唯一约束与并发测试、Redis 分布式锁、多 Agent 终稿审计）时临时切 `gemini-4-carbon-high`，完成后切回 `medium`。

## 当前断点：D7 主线实操完成（8 用例测试 + Git 冲突实战 + Carbon Week 1 复审首轮修复），待下节快速收尾 Week 1 总结/周测并切入 Week 2

### 最近完成（2026-12-06 D7）
1. **每日算法与八股卡**：
   - **LC 11. 盛最多水的容器** 闭卷重写过关（当场纠正 `minHeight` 块级作用域与大小写，稳固 $O(n)$/$O(1)$）。
   - **LC 169. 多数元素**：摩尔投票法独立调试 AC（59/59，`1 ms` 击败 99.99%），纠正 `i < nums.length` 与 `else if`，补讲 408 不保证存在时的二次计数验证与 `HashMap` $O(n)$/$O(n)$ 思路对照。
   - 落盘八股卡 `bagu/java基础/抽象类与接口的区别.md`（彻底纠正“抽象类能 `new`”“接口只有 1 个方法”误区）。
2. **D7 工程主线**：
   - 核验 `BookingService.listCourts()` 防御性拷贝 `new ArrayList<>(courts)`。
   - 独立手写 `BookingServiceCheck.java` 8 用例（含 `[8,10)` 与 `[10,12)` 相邻不冲突与防御拷贝验证），优化后本机 JDK 21 实跑 **`8 / 8 PASS`**。
   - Git 冲突实战：新建 `feature/price` 分支在 `PeakPricing.java` 第 1 行制造冲突，亲手清理 `<<<`/`===`/`>>>` 标记完成合并提交（`ab05afc`）并删除分支。
   - **Carbon（`medium`）Week 1 交叉复审**：审计全量 16 文件并由 Hydrogen 过滤筛选后，学生当场修复 **Bug #1**（`User.studentId` 与 `TimeSlot.date` 补 `== null || isBlank()` 防空指针），重跑 `BookingServiceCheck` 保持 `8 / 8 PASS`。
   - 课尾自测 3 题全过（3/3，讲清 `isEmpty()` vs `isBlank()` 与单元测试隔离）。
3. **全局前端美学体系升级**：
   - 将 `templates/frontend-style-guide.md` 升级为三层全局技能 `C:\Users\zanliz\.gemini\config\skills\frontend-aesthetics\`（`SKILL.md` + `references/styles/*.md`）及全局规则 `C:\Users\zanliz\.gemini\config\rules\frontend-aesthetics-global.md`。

## 新会话接续第一步（D7 尾项收口 → 切入 Week 2 Day 8，期末稳扎期每日上限 2.5h）
1. **每日刚性开场（约 30–35 分钟）**：
   - **算法**：闭卷重写 `LC 169. 多数元素`（确认摩尔投票 `else if` 与 `i < nums.length` 不再错）+ 1 道 Hot 100 新题（进入 Week 2 推荐 **LC 1. 两数之和 HashMap O(n) 升级版** 或 **LC 49. 字母异位词分组**，顺势带出 `HashMap`）。
   - **八股卡**：补完 D4 欠账卡 `static 变量 vs 实例变量`。
2. **Week 1 收尾 + 切入 Week 2（约 90–100 分钟）**：
   - 快速收尾 Week 1：过一遍 Week 1 通过门槛、做一轮精简版 Week 1 验收小测（或由 Neon 生成 Week 1 20 题测试题供快速刷过）并落盘 `notes/week01-summary.md` 与 `feedback/week01.md`。
   - **正式切入 Week 2（D8）**：把 `projects/courthub/` 改造为 **Maven + JUnit 5** 标准工程，把 `BookingServiceCheck` 8 用例升级为 JUnit 5 单元测试，并顺势修复 Carbon 复审留下的 3 项重构问题（`TimeSlot` 补 `equals`/`hashCode`、`Court` 开放时间校验与不可变封装、`BookingService` 用 `HashMap`/`List` 与 `addCourt` 防重）。
3. **课尾收口**：更新 `progress.md` / `HANDOFF.md` → `git commit` → 整理素材交 **Neon（`high`）** 出 Obsidian 图文笔记。

## 未决事项与待复审范围
- **待推送远程**：D7 本地已累计提交 `4d6dab9`..`ab05afc` 及今日收口提交，待下节或学生确认后一起 `git push`。
- **Week 1 尾项**：20 题周测、`notes/week01-summary.md`、`feedback/week01.md`。
- **Carbon 复审转入 Week 2 修复清单**：`TimeSlot` 缺 `equals`/`hashCode`、`Court` 开放时间构造校验与不可变/深防御、`BookingService.addCourt` 防重与面向 `List` 接口声明、`static nextId` 在 JUnit 5 多用例下的断言方式。
- **待写八股卡**：D4 的 `static vs 实例变量` 待补落盘 `bagu/`。
- **D3 推迟项**：冒泡排序「一趟没交换就提前结束」优化继续推迟。
- **工作区历史未跟踪文件**：`pelican-ride.html` 与 `*.bak-20261127/28` 保留未纳入业务提交，后续按学生意愿清理。
