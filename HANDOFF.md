# HANDOFF：授课断点与接续状态

最近更新：2026-12-01 19:14（交接给新会话前完整对齐）。
执行计划以 `plan-to-2027-02-01.md`（含 2026-12-01「五次调整」）为最高优先级：
- **期末稳扎期（2026-12-01 ～ 2027-01-10）**：每日上限 **2.5h**（约 100h）；
- **全天候冲刺期（2027-01-11 ～ 2027-02-28）**：每日至少 **6h**（约 282–294h）；
- **完工与开投节点**：总完工顺延至 **2027-03-01 前**，赶 **2 月底～3 月初暑期实习网申窗口**；主攻 **Java 后端（含 AI 亮点）** 与 **Java+AI 应用后端**（不临时双修 Python）。
- **三条日常微调**：① 每天先做算法与八股卡再推项目；② 12 月下旬起周末加 1 题牛客 ACM `BufferedReader` 输入输出；③ 1 月加 1 次 AI Coding 长 README + 单元测试模拟。
- **协作与 Obsidian 规则**：概念讲解与日常答疑由 Hydrogen 自己换角度讲透，不外派；**每节课后由 Hydrogen 整理真实教学互动与卡点素材，统一外派 Codex Astra（固定使用 `high` 推理等级）生成图文 Obsidian 笔记**放入 `C:\Users\zanliz\Documents\Obsidian Vault\CourtHub-Java冲刺\`（Hydrogen 负责复核真实性）。

## 当前断点：D6 下半段进行中（`LC 53` 已过、`Booking.java` 已建初版待修，准备写 `BookingService.java`）

### 最近完成（2026-11-30 ～ 2026-12-01）
1. **D6 下半段开场闭卷全部过关（11-30）**：
   - `Integer` / `String` 比值用 `.equals()`、基本类型与枚举用 `==`、`BookingException` 里 `super(message)` 作用均答对。
   - **LC 121. 买卖股票的最佳时机** 闭卷重写一次性零报错通过，正式掌握。
2. **每日算法新题（11-30）**：
   - **LC 53. 最大子数组和**：学生独立写出 Kadane 单层逻辑，经提示把初值从 `0` 改为 `nums[0]`、循环从 `i = 1` 开始后 AC（210/210，`1 ms` 击败 100%），准确说出 $O(n)$ 时间 / $O(1)$ 空间。
3. **`Booking.java` 初版已建（11-30，待修 2 处）**：
   - 位置：`projects/courthub/src/com/courthub/Booking.java`（目前已暂存/修改在工作区，尚未编译通过或提交）。
   - `cancel()` 与 `toString()` 写对；**待修两处**：① 第 6–10 行 `court/user/slot/status/price` 缺 `private`；② 第 11–14 行构造器漏了 `this.court = court; this.user = user; this.slot = slot; this.price = price;`（不补会在 `toString()` 空指针）。
4. **市场调研与五次排期调整（12-01）**：
   - 通过 `agent-reach` + `search_web` 调研 2026 秋招与中大厂后端/AI 要求后，确认主航道方向合理，并将「五次调整」写入 `plan-to-2027-02-01.md` 末尾。

## 新会话接续第一步（2026-12-02，每日上限 2.5h）
1. **每日刚性开场（约 35–40 分钟）**：
   - **算法**：闭卷重写 `LC 53`（5 分钟确认全负数初值 `nums[0]` 不再忘）+ 1 道 Hot 100 新题（推荐 **LC 169. 多数元素** 或 **LC 11. 盛最多水的容器**）。
   - **八股卡**：让学生用自己的话写 1–2 张 `bagu/` 卡片（补 D4–D6 欠账，如 `Integer 127/128 与 == vs equals` 或 `抽象类 vs 接口`）。
2. **接着 D6 下半段（约 80 分钟，交付 CourtHub `v0.1`）**：
   - 先让学生回答 11-30 留的 1 句边界题：开放时间 `8 ~ 22` 点，拦截 `[7, 10)` 应该用 `start < open || end > close` 还是 `&&`？为什么？
   - 让学生修好 `Booking.java` 那 2 处，并独立新建手写 **`BookingService.java`**（3 个列表/计算器字段 + `addCourt` / `listCourts` / `findCourtById` + `createBooking` 4 道安检门 + `cancelBooking` + `listBookingsByUser`）。
   - 在 `Main.java` 跑通 **6 大验收场景**（正常预约、场地冲突、用户冲突、取消后可再约、超开放时间/非法时段被拒、查看我的预约）→ 打 `git tag v0.1`。
3. **收尾动作**：
   - 更新 `progress.md` / `HANDOFF.md` → `git commit`（经同意后 push）→ 整理真实互动与卡点外派 **Astra（`high` 推理等级）** 生成当天 Obsidian 图文笔记。
   - 下一节起紧接 **D7 收周**（`BookingServiceCheck` 8 用例、Git 分支冲突实战、Week 1 Astra 交叉复审、`feedback/week01.md`）并切入 Week 2（Maven + JUnit 5）。

## 未决事项与待复审范围
- **工作区未提交**：`projects/courthub/src/com/courthub/Booking.java` 处于 `AM` 未修完状态，待修好并配合 `BookingService.java` 一起提交；`plan-to-2027-02-01.md` 等规划文档更新待同步提交。
- **待写八股卡**：D4–D6 新卡待落盘 `bagu/`。
- **D3 推迟项**：冒泡排序「一趟没交换就提前结束」优化继续推迟。
- **Week 1 Astra 交叉复审预留范围**：完成 `v0.1` 后连同 `Booking.java`、`BookingService.java` 一并外派复审。
