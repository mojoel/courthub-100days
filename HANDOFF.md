# HANDOFF：授课断点与接续状态

最近更新：2026-12-05 20:34（D6 收口交付 CourtHub `v0.1` 后同步对齐）。
执行计划以 `plan-to-2027-02-01.md`（含 2026-12-01「五次调整」）为最高优先级：
- **期末稳扎期（2026-12-01 ～ 2027-01-10）**：每日上限 **2.5h**（约 100h）；
- **全天候冲刺期（2027-01-11 ～ 2027-02-28）**：每日至少 **6h**（约 282–294h）；
- **完工与开投节点**：总完工顺延至 **2027-03-01 前**，赶 **2 月底～3 月初暑期实习网申窗口**；主攻 **Java 后端（含 AI 亮点）** 与 **Java+AI 应用后端**（不临时双修 Python）。
- **三条日常微调**：① 每天先做算法与八股卡再推项目；② 12 月下旬起周末加 1 题牛客 ACM `BufferedReader` 输入输出；③ 1 月加 1 次 AI Coding 长 README + 单元测试模拟。
- **协作与 Obsidian 规则（2026-12-05 更新）**：停用 Codex Astra，改用原生 `/swarm` 双外援（平时保持 `waiting` 不耗额度，不随便 `kill`）。概念讲解、换角度重讲与日常答疑由 Hydrogen（协调者）自己负责，不外派；**Neon（`gemini-4-neon-high`）** 负责所有前端页面设计生成、超长文档通读整理、练习题/测试用例/八股卡/简历初稿，以及课后根据 Hydrogen 整理的真实互动与卡点素材生成图文并茂的 Obsidian 笔记（放入 `C:\Users\zanliz\Documents\Obsidian Vault\CourtHub-Java冲刺\`，Hydrogen 负责复核真实性）；**Carbon（默认 `gemini-4-carbon-medium`）** 负责每周代码交叉复审与阶段合并前审计（Hydrogen 过滤误报后才转学生）、重模块开工前架构复核及 2 月模拟面试官，遇到**连败两次独立深度诊断**或**高风险核心链路终审**（MySQL 防超订唯一约束与并发测试、Redis 分布式锁、多 Agent 终稿审计）时临时切 `gemini-4-carbon-high`，完成后切回 `medium`。

## 当前断点：D7 收周起步（CourtHub `v0.1` 已交付并打 `git tag v0.1`）

### 最近完成（2026-12-05 D6 收口）
1. **外援架构升级与规范落盘**：
   - 停用 Codex Astra，初始化原生 `/swarm`（Neon `gemini-4-neon-high` + Carbon `gemini-4-carbon-medium`），同步更新 `HANDOFF.md`、`外援日程-模型分工提醒.md`、`转交文档-致新老师.md`。
   - Neon 完成文字社区 + 9 大设计站 20 张真实截图调研，落盘 `templates/frontend-style-guide.md` 与 Obsidian `_笔记风格规范.md`。
2. **每日算法与八股卡**：
   - **LC 53. 最大子数组和** 闭卷重写过关（现场纠偏 `cursum < nums[i]` 为 `cursum < 0`）。
   - **LC 11. 盛最多水的容器**：学生用考研零库函数风格独立调整后 AC（65/65，`2 ms` 击败 99.21%），纠偏时间复杂度 $O(\log n) \rightarrow O(n)$、空间 $O(1)$。
   - 落盘八股卡 `bagu/java基础/Integer缓存池与equals.md`。
3. **CourtHub `v0.1` 正式交付**：
   - 核验 `Booking.java` 已补全 `private` 与 4 项构造器赋值；手写完成 `BookingService.java`（3 字段 + 6 方法 + 4 道安检门）并在 `Main.java` 跑通 6 大验收场景（本机 JDK 21 编译运行退出码 `0`），完成 `git commit`、`git tag v0.1` 与 `push`。
   - 课尾自测 3 题全部过关（3/3，其中 `if (b.getStatus() != BookingStatus.BOOKED) continue;` 经场景 4 推演当场讲透并复述确认）。

## 新会话接续第一步（D7 收周，期末稳扎期每日上限 2.5h）
1. **每日刚性开场（约 35–40 分钟）**：
   - **算法**：闭卷重写 `LC 11`（确认零库函数写法与 $O(n)$/$O(1)$）+ 1 道 Hot 100 新题（推荐 **LC 169. 多数元素** 或 **LC 15. 三数之和**）。
   - **八股卡**：用自己的话写 1 张 D4/D5 欠账卡（`抽象类 vs 接口` 或 `static 变量 vs 实例变量`）。
2. **D7 收周主线（约 90 分钟）**：
   - 顺手把 `BookingService.listCourts()` 改为防御性拷贝 `new ArrayList<>(courts)`。
   - Git 进阶实战：新建 `feature/price` 分支演练并制造/解决一次合并冲突，检查 `.gitignore`。
   - 手写 `BookingServiceCheck` 8 用例（含 `[8,10)` 与 `[10,12)` 相邻不冲突边界）。
   - 派 **Carbon（`gemini-4-carbon-medium`）** 对 Week 1 CourtHub 全量代码做交叉复审（Hydrogen 过滤误报后转学生改），生成 `notes/week01-summary.md` 与 `feedback/week01.md` → 下节切入 Week 2（Maven + JUnit 5）。
3. **课尾收口**：更新 `progress.md` / `HANDOFF.md` → `git commit` → 整理素材交 **Neon（`high`）** 出 Obsidian 图文笔记。

## 未决事项与待复审范围
- **Week 1 Carbon 交叉复审范围**：`projects/courthub/src/com/courthub/` 全量类（`Court`、`User`、`Person`、`TimeSlot`、`PricingStrategy` 及 3 实现、`PriceCalculator`、`CourtType`、`BookingStatus`、`BookingException`、`Booking`、`BookingService`、`Main`）。
- **待写八股卡**：D4/D5 的 `static vs 实例变量`、`抽象类 vs 接口` 待补落盘 `bagu/`。
- **D3 推迟项**：冒泡排序「一趟没交换就提前结束」优化继续推迟。
- **工作区历史未跟踪文件**：`pelican-ride.html` 与 `*.bak-20261127/28` 保留未纳入业务提交，后续按学生意愿清理。
