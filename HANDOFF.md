# HANDOFF：授课断点与接续状态

最近更新：2026-11-26 20:36（D4 课后由 Gemini 4 Hydrogen 更新）。
执行计划以 `plan-to-2027-02-01.md`（2026-11-24 修订版及二次补遗）为最高优先级；当前处于**期末段（2026-11-25 ～ 12-01，每日上限 2h）**。

## 当前断点：D4 已完成核心代码与 Lab0-2，准备进入 D5

### 今日完成（2026-11-26，D4，2h）
1. **D3 二分查找闭卷收口**：
   - `labs/week01/day03/src/BinarySearch.java` 已改为 `int mid = left + (right - left) / 2;`，并修正 `if (arr == null)` 放到 `arr.length - 1` 之前；本机 JDK 21 编译运行输出 `3, -1, 0, 4, 0, -1` 通过。
   - 学生已掌握时间复杂度 $O(\log n)$ 与辅助空间复杂度 $O(1)$ 的区分。
2. **每日算法（力扣中国站 Hot 100）**：
   - **LC 1. 两数之和** 暴力双层循环版 AC（学生上传截图：66/66 用例通过，55 ms，46.22 MB），能讲清 `j = i + 1` 防同下标复用的原因与 $O(n^2)$ / $O(1)$ 复杂度。下周学 `HashMap` 后需回来升级 $O(n)$。
3. **CourtHub 控制台项目开工（`projects/courthub/`）**：
   - 已创建 IDEA 普通 Java 项目（JDK 21 Temurin，未引 Maven，包 `com.courthub`）。
   - `src/com/courthub/Court.java`：封装 `id`、`name`、`type`、`openHour`、`closeHour`，`static int nextId = 1` 自动分配 `id`，4 参/2 参构造器重载（`this(name, type, 8, 22)`），`id` 只留 `getId()`，`toString()` 含 `id`。
   - `src/com/courthub/User.java`：独立变式（`studentId`、`name`、全参构造器、`getStudentId()`、`name` 读写、`toString()`）；初版漏写构造器体已自查补全。
   - `src/com/courthub/Main.java`：创建 5 个 `Court` 与 3 个 `User` 并打印，本机 JDK 21 编译运行验证通过。
4. **`Lab0-2` 栈与堆内存实验**：
   - 已落盘 `labs/evidence/lab00-memory.md`。学生初测误以为 `Court d = c1;` 会在堆中建第二个对象，实测 `"新羽毛球馆"` 与 `true` 后已纠偏，并在新变式 `d = new Court(...)` 上答对。
5. **课尾自测 3 题（2.5/3）**：
   - 构造器不能被子类继承（对）、`new` 后引用分离变式（对）、`static` vs 实例变量概念对，但口头措辞把「每个对象各有一份」说成「各个类/方法」，已当场纠偏。

## 下节从哪接（D5 + 遗留清理）
1. **开场 5 分钟闭卷抽查**：
   - 让学生再复述一遍「`static` 变量 vs 实例变量（每个**对象**一份，不是每个类/方法）」。
   - 让其用自己的话补全 `bagu/java基础/int溢出.md` 旧题订正（具体数字 `2_147_483_647 + 1 = -2_147_483_648` 与二分 `(left+right)/2` 例子）并新增 1 张 D4 八股卡（`static` 与栈堆引用），别攒成大债。
2. **每日算法**：
   - 闭卷重写 1 道旧题（优先检查 D3 基本冒泡或 LC 1 暴力）+ 1 道 Hot 100 新题（推荐 **LC 283. 移动零** 或 **LC 217/数组双指针基础题**，避开尚未学的 HashMap/链表重依赖题，或先用数组双指针巩固）。
3. **主线进入 D5（`weeks/week01.md`）**：
   - `TimeSlot`（`date` String、`startHour`、`endHour`）
   - 接口 `PricingStrategy` 与 3 个实现（`StudentPricing`、`OutsiderPricing`、`PeakPricing`）+ `PriceCalculator`（体会多态）
   - 抽象类 `Person`（让 `User` 继承），对比接口与抽象类用途。

## 未决事项与待复审范围
- **D3 遗留未动项**：冒泡排序「一趟没交换就提前结束」优化继续推迟；基本版冒泡仍属「提示下完成」，待闭卷重写验收。
- **八股卡欠账**：`bagu/java基础/int溢出.md` 旧题订正未完成；D4 八股卡尚未落盘。
- **Git 状态**：仓库目前有较多历史未提交修改及今日新建文件（`projects/courthub/`、`labs/evidence/lab00-memory.md`、`labs/week01/day03/src/BinarySearch.java`、`progress.md`、`HANDOFF.md`），需与学生确认后整理 commit。
- **本周 Astra 交叉复审预留范围**：本学习周最后一天提醒学生提交 `labs/week01/day03/src/BinarySearch.java` 及 `projects/courthub/src/com/courthub/*.java` 给 Astra 复审，报告先回传教师过滤误报。
