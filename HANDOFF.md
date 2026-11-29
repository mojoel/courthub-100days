# HANDOFF：授课断点与接续状态

最近更新：2026-11-29 15:22（D6 上半段课后由 Gemini 4 Hydrogen 更新）。
执行计划以 `plan-to-2027-02-01.md`（2026-11-24 修订版 + 11-27 三/四次修订）为最高优先级；当前处于**期末段（2026-11-25 ～ 12-01，每日上限 2h）**。
协作规则按 2026-11-28 修订版：概念讲解与日常答疑全部由 Hydrogen 自己换角度讲透，不外派。
课后固定动作补充（2026-11-28 学生拍板）：每节课后同步在 `C:\Users\zanliz\Documents\Obsidian Vault\CourtHub-Java冲刺\` 生成结合真实教学互动与卡点的图文 Obsidian 笔记；以后调用 Codex Astra 固定使用 `high` 推理等级。

## 当前断点：D6 上半段完成（语法坑/枚举/异常/TimeSlot 冲突判断），下节接 `Booking` 与 `BookingService`

### 今日完成（2026-11-29，D6 上半段，2h）
1. **开场闭卷巩固**：
   - D5 两问（抽象类 vs 接口、多态三条件）闭卷答对；`LC 283` 闭卷默写核心逻辑通过（仅修正 `nums.[i]` 与缺 `}` 笔误），正式记为掌握。
2. **每日算法（力扣 Hot 100）**：
   - **LC 121. 买卖股票的最佳时机**：学生独立写出最优单层循环解法 AC（213/213，1 ms 击败 100.00%）。突破重要误区：「每次变量都会变不等于空间 $O(n)$」——时间看循环步数、空间看同时占多少个内存盒子，因此是 $O(n)$ 时间 / $O(1)$ 空间。
3. **D6 语法与高频坑（`labs/week01/day06/src/Demo.java`）**：
   - 先预测（`false, false, true, false, true`）后实跑（`true, false, true, false, true`），掌握 `Integer.valueOf` 在 `[-128, 127]` 的缓存池与 `StringBuilder` 拼接原理，明确基本类型（`int`/`double`）不能点 `.equals()`、引用类型比值用 `.equals()`。
4. **CourtHub 枚举、异常与冲突检测落地（`projects/courthub/src/com/courthub/`）**：
   - 新建 `CourtType.java`（含 `BADMINTON`、`BASKETBALL`、`TABLE_TENNIS`、`FOOTBALL`、`TENNIS`）与 `BookingStatus.java`（`BOOKED`、`CANCELLED`），升级 `Court.java` 与 `Main.java` 替换 `String type`。
   - 新建 `BookingException.java`（`extends RuntimeException`，理解 `super(message)` 交给父类再用 `getMessage()` 取出）与 `try/catch/finally` 执行流。
   - 更新 `TimeSlot.java`：构造器拦截非法时段（`<0` / `>24` / `start>=end`）抛 `BookingException`；新增 `conflictsWith(TimeSlot other)`（先 `equals` 判同天，再 `start < other.end && end > other.start`）。
   - `Main.java` 引入 `ArrayList<Court>` 与增强 `for`，本机实跑输出全部通过。
5. **课尾自测 3 题（2.5/3）**：
   - 第 2 题（`finally`、`super(message)`）全对；第 3 题冲突公式全对，并用 `[10, 12)` vs `[14, 16)` 反例讲透为何必须 `&&`；第 1 题误将引用类型比值答成 `==`，已当场纠偏。

## 下节从哪接（D6 收尾 + Week 1 收周，期末段仍 2h 上限）
1. **开场 5 分钟抽查与八股补卡**：
   - 闭卷抽查 1 句：`Integer`/`String` 比值用什么？（`.equals()`，不能再用 `==`！）
   - 安排补 1–2 张 `bagu/` 卡（`Integer 127/128 与 == vs equals` 或 `抽象类 vs 接口`）。
2. **每日算法（约 25 分钟）**：
   - 闭卷重写 `LC 121`（5 分钟确认不依赖提示仍能一次过编译）+ 1 道 Hot 100 新题（推荐 **LC 53. 最大子数组和** 或 **LC 169. 多数元素**）。
3. **完成 D6 后半段：CourtHub `v0.1` 核心业务（约 70 分钟）**：
   - 新建 `Booking.java`（含 `id`、`Court`、`User`、`TimeSlot`、`BookingStatus`、`price`）。
   - 手写 `BookingService.java`（`ArrayList<Court>`、`ArrayList<Booking>`）：列场地、创建预约（检查场地存在、开放时间 `openHour <= start && end <= closeHour`、场地冲突、同一用户同时间段冲突、按角色计算价格）、取消预约（改 `BookingStatus.CANCELLED` 后释放时段）、查我的预约。
   - 写 `Main` 控制台菜单或 6 场景演示（正常预约、场地冲突、用户冲突、取消后可再约、非法时段被拒、查看我的预约），并 `git tag v0.1`。
4. **本周收尾动作（完成 v0.1 后执行）**：
   - 外派 **Astra（`high` 推理等级）** 做 Week 1 代码交叉复审（先由主讲过滤误报），并生成 `feedback/week01.md`。

## 未决事项与待复审范围
- **待写八股卡**：D4/D5/D6 新卡尚未落盘 `bagu/`。
- **D3 推迟项**：冒泡排序「一趟没交换就提前结束」优化继续推迟。
- **待验收**：D6 剩余 `Booking`、`BookingService` 与 v0.1 六场景；下节收尾后一并触发 Week 1 Astra 交叉复审（范围：`projects/courthub/src/com/courthub/*.java` + `labs/week01/day06/src/Demo.java`）。
- **Git 状态**：D6 新增与修改代码及记录尚在工作区未 commit，待学生确认提交。
