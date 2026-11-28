# HANDOFF：授课断点与接续状态

最近更新：2026-11-28 15:26（D5 课后加时补课通过后由 Gemini 4 Hydrogen 更新）。
执行计划以 `plan-to-2027-02-01.md`（2026-11-24 修订版 + 11-27 三/四次修订）为最高优先级；当前处于**期末段（2026-11-25 ～ 12-01，每日上限 2h）**。
协作规则按 2026-11-28 修订版：概念讲解与日常答疑全部由 Hydrogen 自己换角度讲透，不外派。
课后固定动作补充（2026-11-28 学生拍板）：每节课后同步在 `C:\Users\zanliz\Documents\Obsidian Vault\CourtHub-Java冲刺\` 生成结合真实教学互动与卡点的图文 Obsidian 笔记；以后调用 Codex Astra 固定使用 `high` 推理等级。

## 当前断点：D5 已完整过关（含补课自测 2/2），下节直接进 D6 + 闭卷重写 `LC 283`

### 今日完成（2026-11-28，D5，2.3h 含 15 分钟当场补课）
1. **开场抽查与旧卡清理**：
   - `bagu/java基础/int溢出.md` 已按学生自己的话补齐订正。
   - 学生已准确复述 `static` 变量（全类 1 份）与实例变量（每个对象 1 份）及 `new` 创建堆对象，D4 概念抽查通过。
2. **每日算法**：
   - **闭卷重写**：D3 基本版冒泡排序核心逻辑与 $O(n^2)$ / $O(1)$ 复杂度闭卷过关（仅剩 `void` 与 `return arr;` 冲突提醒修正）。
   - **新题（力扣 Hot 100）**：**LC 283. 移动零** 双指针 AC（75/75，2 ms），学生能讲清 `slow++` 放在 `if (nums[i] != 0)` 里的原因与 $O(n)$ / $O(1)$ 复杂度；因本次用了 L3 骨架示范，需下节闭卷重写巩固。
3. **CourtHub D5 全部代码完成并本机实跑通过**（`projects/courthub/src/com/courthub/`）：
   - `TimeSlot.java`：独立完成（`date`、`startHour`、`endHour`、构造器、getter、`getHours()`、`toString()`）。
   - `PricingStrategy.java` 接口 + `StudentPricing.java` + `OutsiderPricing.java` + `PeakPricing.java`（修复 `<=` 多算 1 小时和漏 `else` 的 Bug）+ `PriceCalculator.java`。
   - `Person.java` 抽象类（修复 `getRole()` 误加 `{}`）+ `User.java` 继承 `Person`（`super(name)`、`getRole()`、修复早闭合 `}`）。
   - `Main.java` 运行实测输出：`学生价：0.0`、`校外价：60.0`、`高峰价：75.0`、`u1 角色：STUDENT`。
4. **当场补课 + 课尾自测重测通过（2/2）**：
   - 学生主动要求当场补课搞懂，教师用 `Person` vs `PricingStrategy` 代码对照、`PriceCalculator` 统一折扣例子及方法传参隐式赋值（`PricingStrategy strategy = new PeakPricing()`）讲透后，学生准确答出：
     - 抽象类与接口的区别（抽象类可有普通成员变量、构造器、带方法体方法、单继承；接口定规则、可多实现；工程术语微调为「成员变量 / 普通方法 / 契约」）
     - 多态成立的三个条件（继承/实现、方法重写、父类/接口变量指向子类对象）。

## 下节从哪接（D6 + 算法 + 周末复审）
1. **开场 5–10 分钟**：
   - 闭卷重写 `LC 283. 移动零`（巩固到独立默写级）。
   - 补齐 1–2 张 D4/D5 八股卡到 `bagu/`（`接口 vs 抽象类`、`多态三条件`或 `static vs 实例变量`）。
2. **每日算法新题（约 20 分钟）**：
   - 推荐 **LC 121. 买卖股票的最佳时机** 或 **LC 53. 最大子数组和**（Hot 100 单层循环题，不提前引入尚未学的 HashMap/链表）。
3. **主线进入 D6（`weeks/week01.md` L70–80，按期末段 2h 上限拆步）**：
   - 先讲 String / `StringBuilder` / 包装类 `Integer` 127 vs 128 缓存坑 / `==` vs `equals`（先预测再运行），再进枚举 `CourtType` / `BookingStatus` 与自定义异常 `BookingException extends RuntimeException`；`BookingService` 区间冲突与控制台主循环视剩余时间稳步推进或留到下一节，不硬塞超时。
4. **周日收尾动作（若下节为 11-29 周日）**：
   - 提醒并通过 `antigravity-codex-monitor` 外派 **Astra** 复审本周代码，教师过滤误报后转学生；按模板生成 `feedback/week01.md`。

## 未决事项与待复审范围
- **待闭卷重写**：`LC 283. 移动零`（L3 示范后完成）。
- **八股卡欠账**：D4/D5 新卡待落盘（`接口 vs 抽象类`、`static` 与引用）。
- **D3 推迟项**：冒泡排序「一趟没交换就提前结束」优化继续推迟。
- **本周 Astra 交叉复审代码范围**：`projects/courthub/src/com/courthub/*.java`（`Court`、`User`、`Person`、`TimeSlot`、`PricingStrategy`、`StudentPricing`、`OutsiderPricing`、`PeakPricing`、`PriceCalculator`、`Main`）。
- **Git 状态**：D5 新增与修改代码及今日修订文档尚在工作区未 commit，待学生确认提交。
