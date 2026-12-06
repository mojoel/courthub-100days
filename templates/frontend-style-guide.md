# 通用前端美学与多风格设计规范（Frontend Style Guide）

> **升级同步说明（2026-12-06）**：本规范已升级为本机全局可用、多风格隔离且可持续增量迭代的技能体系 **`frontend-aesthetics`**，后续所有前端/UI 任务**以全局版为准**：
> - 全局总入口：`C:\Users\zanliz\.gemini\config\skills\frontend-aesthetics\SKILL.md`
> - 分风格档案：`C:\Users\zanliz\.gemini\config\skills\frontend-aesthetics\references\styles\`（`saas-minimal.md` / `editorial-landing.md` / `bento-gallery.md`）
> - 全局规则：`C:\Users\zanliz\.gemini\config\rules\frontend-aesthetics-global.md`
>
> **定位与用途**：本规范沉淀自社区前端工程实践（Reddit `r/web_design` & `r/UI_Design` & `r/frontend`、V2EX、GitHub `shadcn/ui` & `Aceternity UI`、Codrops / CodePen）、经典设计理论（*Refactoring UI*、*Laws of UX*）与 `diagram-design` 编辑风体系，作为本团队所有 Web 前端页面、管理后台、展示官网与交互原型的**长期强制基准**。每次编写前端代码前必须先选定「主风格档案」并严格引用本规范的 CSS Token 与红线。

---

## 一、核心设计哲学：4 条底层原则

1. **减法优先（Hick's Law + 编辑风克制）**：决策选项越少、干扰越少，界面越高级。一个视图里只允许 **1~2 个视觉主焦点（Focal Accent）**；想让主按钮更突出，先调弱周围竞争元素（降饱和度、降字重），而不是把主元素做得更刺眼。
2. **三杠杆控层级（Refactoring UI）**：建立信息层级不要只靠堆大字号，应联合使用 **字号（Size）+ 字重（Weight）+ 色彩对比（Color）** 三个杠杆；次要说明宁可用更柔的着色中性色，也不要用 `< 400` 的细字重。
3. **着色中性色与微层级（Tinted Neutrals & Hairlines）**：告别死板的纯黑 `#000000` 与纯灰 `#808080`。中性色带入微弱冷/暖色相（Slate / Stone / Zinc），容器分离优先使用 **1px 细线边框（Hairline）+ 背景微色差 + 留白**，少用笨重的 `box-shadow`。
4. **物理感微交互与零偏移（Zero Layout Shift）**：动效只服务于空间关系和状态确认（150ms~250ms 利落缓动），禁止装饰性弹跳和引发页面重排的动画，且必须支持 `prefers-reduced-motion: reduce`。

---

## 二、防「AI 模板味（AI Slop）」十大红线

以下模式是 LLM 无约束生成网页时的典型「统计平均值」，**一律明令禁止**：

| # | AI 模板味反模式 | 为什么显得廉价 | 正确替代方案 |
|---|---|---|---|
| 1 | **默认蓝紫/霓虹渐变 Hero**（`indigo → purple`） | 撞脸 90% AI 生成站，失去品牌辨识度 | 改用暖纸底+墨色、深松绿、陶土橙、石墨黑单主色体系 |
| 2 | **全篇无脑默认 `Inter` 字体** | 缺乏性格与中文混排节奏 | 按风格搭配 `Instrument Serif` / `Geist` / `Plus Jakarta Sans` + 中文字体栈 + `Geist Mono` |
| 3 | **万能 3 等宽图标卡片网格** | 信息权重扁平，凑数感极强 | 改用不对称 Bento 跨格（如 `1.2fr 1fr 0.8fr` 或 `2×2 + 1×1`）或列表/表格 |
| 4 | **所有盒子套 `rounded-2xl + shadow-lg`** | 卡片套卡片产生视觉泥泞和「塑料感」 | 后台用 `6~8px` 圆角 + `1px` 细线；大卡片 `12~16px` 嵌套元素逐级递减 |
| 5 | **魔法数字间距**（`13px` / `p-7` / `gap-5` 混用） | 破坏垂直韵律，页面显得杂乱无章 | 严格锁定 4px/8px 间距 Token，相邻阶梯差值 ≥ 25% |
| 6 | **灰字压在彩色底上**（如 `#6b7280` 在蓝色按钮/标签上） | 饱和度冲突导致文字发脏发灰 | 彩底文字用同色系极深/极浅色，或纯白带透明度（`rgba(255,255,255,0.78)`） |
| 7 | **Emoji 混搭多套风格图标** | 视觉语言割裂 | 统一使用单一线性图标库（如 `Lucide` 统一 `1.5px~1.75px` 描边） |
| 8 | **标题强塞荧光渐变文字 + 满屏悬浮小胶囊** | 喧宾夺主，干扰扫读 | 标题用高对比纯墨色/纯白，眉标（Eyebrow）保持 12px 克制单色 |
| 9 | **空白态/错误态缺失** | 只有理想数据，真实业务一跑就穿帮 | 强制补齐 Empty / Loading Skeleton / Error Retry / Disabled 状态 |
| 10 | **纯文本墙与拥挤行高** | 阅读压迫感强 | 正文单行宽度控制在 `55~72ch`（中文 32~42 字），区块间 `48~96px` 呼吸留白 |

---

## 三、通用可读性硬指标（WCAG & 排版 & 栅格）

### 1. 对比度硬指标（WCAG 2.1 AA 底线）
- **常规正文 / 次要说明 / 链接 / 按钮文字**：相对其**实际承载背景**对比度 **≥ 4.5:1**（长阅读建议 ≥ 7:1）。
- **大号标题**（≥ `24px`，或 `≥ 18.7px` 且 `font-weight >= 600`）：对比度 **≥ 3:1**。
- **关键非文本元素**（输入框边框、焦点环 `focus-visible`、状态图标、图表连线）：相对相邻背景 **≥ 3:1**。
- **半透明色陷阱**：任何 `rgba()` / `oklch(... / alpha)` 必须按与底层背景**混合后的实色**核算对比度，禁止在浅灰卡片里再套极淡文字。

### 2. 字号与排版阶梯（兼容中英文混排）

```css
:root {
  /* 字体栈：拉丁主字 + 中文清晰无衬线回退 */
  --font-display: 'Instrument Serif', 'Noto Serif SC', Georgia, serif;
  --font-sans: 'Geist', 'Plus Jakarta Sans', 'PingFang SC', 'Microsoft YaHei', system-ui, -apple-system, sans-serif;
  --font-mono: 'Geist Mono', ui-monospace, 'Cascadia Code', Consolas, monospace;

  /* 字号阶梯（中文正文绝不低于 14px，辅助标签绝不低于 12px） */
  --text-xs:   0.75rem;   /* 12px：徽章、表头、时间戳（汉字下限） */
  --text-sm:   0.875rem;  /* 14px：后台正文、表单项、表格单元格 */
  --text-base: 1rem;      /* 16px：官网正文、说明段落 */
  --text-lg:   1.125rem;  /* 18px：卡片标题、小节引导 */
  --text-xl:   1.25rem;   /* 20px：区块标题 H3 */
  --text-2xl:  1.5rem;    /* 24px：页面标题 H2 */
  --text-3xl:  2.25rem;   /* 36px：中型展示标题 */
  --text-hero: clamp(2.5rem, 5vw, 4rem); /* 40~64px：官网 Hero 展示标题 */

  /* 行高与字距 */
  --leading-tight:  1.1;  /* Display / Hero 大标题 */
  --leading-snug:   1.3;  /* H2 / H3 标题 */
  --leading-normal: 1.55; /* 中文 UI 正文推荐 1.5~1.65 */
  --tracking-tight: -0.025em; /* 英文大标题紧凑字距 */
  --tracking-wide:  0.08em;   /* 大写英文 Eyebrow / 状态标签 */
}
```

- **数字对齐铁律**：表格金额、统计 KPI、时段（如 `18:00 - 20:00`）、倒计时必须加 `font-variant-numeric: tabular-nums;`，避免数字变化时列宽左右抖动。
- **Mono 专款专用**：等宽字体只用于代码、API 路径、端口、状态码、快捷键 `<kbd>`、精确数据编号，**严禁把整页中文正文做成等宽极客风**。

### 3. 间距、圆角与层级 Token（4px/8px 栅格）

```css
:root {
  /* 间距非线性阶梯 */
  --space-1:  4px;
  --space-2:  8px;
  --space-3:  12px;
  --space-4:  16px;
  --space-6:  24px;
  --space-8:  32px;
  --space-12: 48px;
  --space-16: 64px;
  --space-24: 96px;

  /* 圆角：内外嵌套遵循 R_outer = R_inner + padding_gap 近似递减 */
  --radius-sm: 6px;   /* 按钮、输入框、标签 */
  --radius-md: 10px;  /* 后台卡片、弹窗 */
  --radius-lg: 16px;  /* Bento 主卡片、大容器 */
  --radius-pill: 9999px;

  /* 阴影：柔和双层（环境光 + 方向光），宁浅勿重 */
  --shadow-xs: 0 1px 2px rgba(15, 23, 42, 0.04);
  --shadow-sm: 0 1px 3px rgba(15, 23, 42, 0.06), 0 1px 2px rgba(15, 23, 42, 0.04);
  --shadow-md: 0 8px 24px -4px rgba(15, 23, 42, 0.08), 0 2px 6px -2px rgba(15, 23, 42, 0.04);
}
```

---

## 四、多风格设计档案库（附真实页面看图实测拆解）

> 以下三套风格档案已结合 **9 大标杆站（20 张 1440×900 实景截图）** 校准：`linear.app`、`stripe.com/jp`、`recent.design/?ref=godly`、`awwwards.com/websites/`、`land-book.com`、`siteinspire.com`、`mobbin.com`、`dribbble.com/shots/popular/web-design`，以及 **Pinterest**（已在用户完成登录后实景采集 Minimalist SaaS Dashboard 与 Bento Grid UI 样本，至此 9 大标杆站全部覆盖）。

### 风格 A：现代极简工具 / SaaS 后台（实测标杆：`linear.app` / `pinterest` SaaS Dashboard / `awwwards` / `dribbble`）

- **真实看图关键发现（破除刻板印象）**：
  - **零紫蓝霓虹（Linear）**：实测首屏与中段几乎是**纯单色深炭黑基底（`#08090A`）+ 纯白胶囊主按钮 + `1px` 半透明发丝线**，彩色**仅出现在产品界面内的语义状态图标**（如黄色 `In Progress` 徽标），严格证明「颜色=状态信号，而非装饰」。
  - **左对齐非对称首屏 + 实景产品紧贴首屏下方（Linear）**：H1 左对齐紧凑负字距，副标题与右侧轻量更新入口（`New Documents →`）同行对齐；紧接着直接露出真实三栏工作台界面（左侧 `~210px` 导航 + 中间内容流 + 右侧属性检查器）。
  - **开放式线框分栏取代圆角盒子套娃（Linear）**：中段 3 列卖点**没有画 3 个带阴影的圆角卡片**，而是只用顶部与列间的 `1px` 极细发丝线切分区域，左上角放极小等宽索引号（`FIG 0.1 / 0.2 / 0.3`）配单色线框图，呼吸感极强。
  - **经典 3–4 格 KPI 顶栏与单峰高亮图表（Pinterest SaaS 实测）**：浅灰画布（`#F5F6F8`）+ 白卡 `1px` 细边（`10~12px` 圆角）+ 可折叠窄侧栏；顶部 **3~4 格 KPI 指标条只给第 1 张核心卡铺实心主强调色**（如森林绿或炭黑），其余同级卡保持纯白底配大号等宽数字与小趋势胶囊（`+12% ↑`）；柱状图/环图 80% 保持中性灰，**仅对当前选中/峰值柱体施加单一品牌强调色**，杜绝花哨彩虹图表。
  - **高频工具筛选栏双模式（Awwwards & Dribbble & Land-book）**：
    - **多维线框筛选栏（Awwwards）**：浅灰 `#F4F4F4` 浅槽承载多组白底细边下拉框（`Category` / `Tag` / `Color` 等）+ 右侧激活计数徽章（`0`）与 `Reset filters`，适合后台多条件组合检索。
    - **已选标签芯片行（Dribbble）**：筛选栏下方紧跟一行可删除已选芯片（`Web Design ×`）+ 下划线 `Clear Filters`，让用户一眼看清当前过滤态且一键撤销。
    - **键盘优先搜索框（Land-book）**：居中胶囊搜索框右侧内嵌 `<kbd>/</kbd>` 快捷键提示，兼顾高效率与极简外观。
- **适用场景**：CRUD 管理后台、预约调度台、数据报表、开发工具、学习进度系统（如 CourtHub 后台）。
- **布局要点**：
  - 固定左侧栏 `210~248px` + 顶部上下文面包屑 `52~56px` + 主内容区最大宽度 `1280px`（内边距 `24~32px`）；复杂详情页可采用「左导航 + 中主区 + 右属性栏」三栏布局。
  - 表格行高 `44~48px`，表头用 `12px` 次级灰 + 轻微底部 `1px` 分隔线，**不画竖向网格线**；操作列右对齐，状态用「浅底色 + 深文字 + 6px 小圆点」语义徽章。
  - 页面内每屏仅 1 个实心 Primary 按钮，其余操作降级为 Ghost 或 Subtle Outline 按钮。

```css
/* 风格 A：极简工具亮色（默认推荐，耐看且与 CourtHub 视觉同源） */
[data-theme="saas-light"] {
  --bg-canvas:     #F6F8FA;  /* 微冷灰纸底，不刺眼 */
  --bg-surface:    #FFFFFF;  /* 卡片 / 表格表面 */
  --bg-subtle:     #EEF2F6;  /* 悬停行、次级按钮、表头 */
  --text-primary:  #142130;  /* 深石墨墨色（对比度 > 13:1） */
  --text-secondary:#4A5B6D;  /* 次级说明（对比度 > 6.5:1） */
  --text-muted:    #64748B;  /* 辅助时间戳（仅用于大字或非关键装饰，常规文字用 secondary） */
  --border-subtle: rgba(20, 33, 48, 0.09);
  --border-strong: rgba(20, 33, 48, 0.18);
  --accent:        #00685F;  /* 森林青主强调（亮底对比度 6.6:1） */
  --accent-hover:  #00524B;
  --accent-tint:   rgba(0, 104, 95, 0.09);
  --danger:        #B43B27;
  --danger-tint:   rgba(180, 59, 39, 0.09);
  --warning:       #9A5B13;
  --warning-tint:  rgba(154, 91, 19, 0.10);
}

/* 风格 A：极简工具暗色（Linear 实测深炭黑，纯白单主操作 + 语义微彩） */
[data-theme="saas-dark"] {
  --bg-canvas:     #08090A;  /* 实测极深炭黑底 */
  --bg-surface:    #111317;  /* 一级工作台浮层 */
  --bg-subtle:     #1A1D24;  /* 二级悬停 / 行内代码胶囊 */
  --text-primary:  #F4F6F8;
  --text-secondary:#8A94A6;
  --border-subtle: rgba(255, 255, 255, 0.08);
  --border-strong: rgba(255, 255, 255, 0.16);
  --accent:        #FFFFFF;  /* 暗色主 CTA 可用纯白底黑字，或极克制单一品牌色 */
  --accent-fg:     #08090A;
  --accent-hover:  #E2E8F0;
  --accent-tint:   rgba(255, 255, 255, 0.08);
}
```

---

### 风格 B：高转化展示官网 / Editorial Landing Page（实测标杆：`stripe.com` / `mobbin.com` / `land-book.com`）

- **真实看图关键发现**：
  - **贯穿全页的建筑感纵向辅助网格线（Stripe）**：极浅的 `1px` 纵向参考线（`rgba(15, 23, 42, 0.05)`）从首屏一直垂直贯通到 Logo 墙与定价区，把所有区块钉在同一条隐形秩序线上，不加厚边框也极度齐整。
  - **同字号双色标题制造焦点（Stripe）**：首屏大标题前半句核心主张用深墨色（`#0A2540`），后半句补充说明在**相同字号下直接降为次级灰蓝（`#697386`）**，比硬拆一大一小两段更克制且自带编辑高级感。
  - **标题内嵌彩色实体图标 + 带切换开关的实景产品嵌框（Mobbin）**：纯白画布配纯黑紧字距大标题，在文字行内直接嵌入 3 枚高识别度真实 App 彩色方图标——**0 渐变却瞬间注入活力**；下方用 `#F5F5F5` 宽灰画框托起真实产品界面，并在嵌框内提供 `iOS / Web` 分段开关与 `Latest / Top rated` 标签栏。
  - **吸顶导航 CTA 延时浮现（Mobbin）**：首屏顶部导航仅放 `Log in`，把唯一主焦点留给 Hero 的 `Join for free`；当用户滚过首屏后，顶栏才平滑出现 `Join for free` 胶囊按钮——教科书级的 Hick's Law 执行。
  - **暖灰纸底 + 单一墨绿强调（Land-book）**：`#F9F9F8` 暖灰纸底搭配 `#057A55` 森林墨绿单主色（与本团队 CourtHub `#00685F` 同源），清爽耐看且彻底告别蓝紫 AI 味。
  - **实时数据锚点 + 局部氛围渐变（Stripe）**：首屏眉标放实时等宽数字（如全球 GDP 占比 `1.76103718%`）替代空洞口号；彩色氛围渐变严格收敛在右上角一隅，页面 80%+ 保持 `#FFFFFF` 与 `#F6F9FC` 交替浅底，中段定价卡不用阴影、靠 `1px` 细线分栏呈现核心数字（`3.6%`）。
- **适用场景**：项目展示主页、产品发布页、个人作品集、课程/活动介绍页。
- **布局要点**：
  - **首屏 Hero（Above the Fold）**：左文右氛围/实景图或居中大字；主标题 1~2 句（可采用「核心深色 + 补充次色」双色写法），下方 **1 个强主 CTA + 1 个轻量次 CTA**（Fitts's Law：主按钮高度 `42~48px`、横向内边距 `20~24px`）。
  - **大区块呼吸留白**：相邻 Section 纵向间距 `80~120px`（`var(--space-24)`），用背景微切换（如暖纸 `#F7F5F0` ↔ 纯白 `#FFFFFF`，或 `#FFFFFF` ↔ `#F6F9FC`）替代生硬分割线。
  - **信任背书与编辑排版**：首屏下方可接 5 列等宽 Logo/技术栈背书墙；Serif 标题配清晰无衬线正文，`Geist Mono` + `tabular-nums` 呈现核心指标。

```css
[data-theme="editorial-landing"] {
  --bg-canvas:     #F7F5F0;  /* 温暖纸面底色（科技金融类可换 #F6F9FC） */
  --bg-surface:    #FFFFFF;
  --bg-subtle:     #EDEAE2;
  --text-primary:  #1B1D24;  /* 双色标题前半句核心墨色 */
  --text-secondary:#5A6270;  /* 双色标题后半句 / 次级说明 */
  --border-subtle: rgba(27, 29, 36, 0.10);
  --grid-guide:    rgba(27, 29, 36, 0.05); /* 贯穿式建筑感纵向辅助线 */
  --accent:        #BF4520;  /* 暖陶土橙（对比度 > 4.7:1；科技品牌可换单一主色） */
  --accent-hover:  #A13717;
  --accent-tint:   rgba(191, 69, 32, 0.08);
  --link:          #245096;  /* 钴蓝外链 */
}
```

---

### 风格 C：创意视觉 / Bento & 画廊卡片流页面（实测标杆：`recent.design` / `pinterest` Bento Grid / `siteinspire.com` / `dribbble.com` / `awwwards.com`）

- **真实看图关键发现**：
  - **Bento 闭合拼贴律与单卡单焦点（Pinterest Bento 实测）**：高分 Bento 均采用严格的 `1×1` / `2×1` / `2×2`（及 `16:9` 媒体格）闭合矩形拼贴，外边界齐整无参差、沟槽固定 `12~16px`；**每张小卡严格只放 1 个核心视觉锚点**（要么是超大 `tabular-nums` 指标如 `57K` / `4.97` / `48MP`，要么是居中产品主图，要么是一句主张），绝不往 `1×1` 格子塞多段文字+图表+按钮；整套便当盒坚持单色中性基底 + 至多 1 种点睛色，明显优于杂乱彩虹渐变拼贴。
  - **画布极致退让原则（Recent.design / Godly）**：当卡片内部承载丰富视觉/暗亮混排作品时，外框界面退为**纯白 `#FFFFFF` 底 + 浅灰 `#F4F4F5` 胶囊筛选 + 纯黑 `#000000` 激活态**，绝不和卡片内容抢色；每张异质卡片靠统一圆角、`1px solid rgba(0,0,0,0.06)` 浅描边与固定角落元信息（左下头像 + 右下 `↗` 圆形按钮）维持整体秩序。
  - **美术馆画框式留白 + 2+3 节奏变化（Siteinspire）**：每张作品预览图外部包裹一层 `20~24px` 宽的 `#F4F4F5` 浅灰「画框留白衬底（Matting）」，**0 投影、极锐利直角/2px 微圆角**；首行用 **2 列大画框**做焦点，第二行起切为 **3 列标准网格**，天然打破单调感。
  - **紧凑 4 列统一画幅 + 极简元数据行（Dribbble & Awwwards & Land-book）**：
    - Dribbble：统一 `4:3` 卡片 + 底部单行紧凑元数据（`[头像] 作者 [PRO]   ♡ 124  👁 11.2k`），懒加载滚动时使用柔和浅灰骨架占位防跳动。
    - Awwwards：3 列大画幅 + 底部左侧作者、右侧极细 `1px` 描边小徽章（`DEV` 蓝边 / `SOTD` 陶土红边）+ 顶栏网格/列表密度切换器。
    - Land-book：顶部 6 格视觉缩略图分类条（当前项带白底胶囊 + 下方小黑点指示）+ 4 列长截图卡片流。
- **适用场景**：功能全景矩阵、个人主页/Dashboard 概览、交互作品展台、素材/灵感画廊。
- **布局硬规则**：
  - **三种排布按内容选一**：
    - **结构化 Bento（功能展示）**：桌面端 `4 列` 或 `12 列` CSS Grid，显式规划 `span` 闭合矩形（**零空洞法则**），每组至多 1~2 张 Hero 大卡（`2×2` / `2×1`），其余 `1×1` 卫星卡只放 1 个亮点。
    - **2+3 画框式精选（Siteinspire 模式）**：首行 `grid-template-columns: repeat(2, 1fr)` 突出重点，后续行 `repeat(3, 1fr)`，图片外加 `#F4F4F5` 衬框。
    - **4 列紧凑瀑布流/画廊（Recent.design / Dribbble 模式）**：固定 `16px` 沟槽 + 统一角标/单行底部元数据 + 强制 `1px` 细描边兜底浅色卡片 + 骨架占位防 CLS。
  - **响应式折行**：`≥ 1024px` 3~4 列 → `768~1023px` 2 列 → `< 768px` 1 列线性堆叠，DOM 顺序即信息重要度顺序。

```css
/* Bento 网格结构、Siteinspire 画框衬底与多维筛选芯片（零 Layout Shift） */
.bento-grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: var(--space-4); /* 16px 统一沟槽 */
  max-width: 1200px;
  margin-inline: auto;
}
.bento-card {
  position: relative;
  overflow: hidden;
  padding: var(--space-6); /* 24px 充裕内边距 */
  border-radius: var(--radius-lg); /* 16px */
  background: var(--bg-surface);
  border: 1px solid var(--border-subtle);
  transition: border-color 180ms var(--ease-out), transform 180ms var(--ease-out);
}
.bento-card:hover {
  border-color: var(--border-strong);
  transform: translateY(-2px); /* 仅走 GPU 合成层，不触发重排 */
}
.bento-hero   { grid-column: span 2; grid-row: span 2; }
.bento-wide   { grid-column: span 2; }
.bento-tall   { grid-row: span 2; }

/* Siteinspire 式画框衬底（Museum Matting）：0 阴影、浅灰衬框托起作品图 */
.gallery-mat {
  background: #F4F4F5;
  padding: var(--space-6);
  border-radius: 4px;
}
.gallery-mat > img {
  display: block;
  width: 100%;
  border: 1px solid rgba(0, 0, 0, 0.06);
}

/* Dribbble / Land-book 快捷键搜索与可删除筛选芯片 */
.kbd-hint {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 22px;
  height: 22px;
  padding: 0 6px;
  font-family: var(--font-mono);
  font-size: 11px;
  color: var(--text-secondary);
  background: var(--bg-surface);
  border: 1px solid var(--border-subtle);
  border-radius: 5px;
}
.filter-chip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 10px;
  font-size: var(--text-xs);
  font-weight: 500;
  color: var(--text-primary);
  background: var(--bg-subtle);
  border-radius: var(--radius-pill);
}

@media (max-width: 1023px) {
  .bento-grid { grid-template-columns: repeat(2, minmax(0, 1fr)); }
}
@media (max-width: 639px) {
  .bento-grid { grid-template-columns: 1fr; }
  .bento-hero, .bento-wide, .bento-tall { grid-column: span 1; grid-row: span 1; }
}
```

### 实测 9 大标杆站视觉模式速查表（全部完成真图采集）

| 标杆站点 | 适用场景 | 实测最值得复用的 1~2 个高阶技巧 |
|---|---|---|
| **Linear** | 极简暗色 SaaS / 开发工具 | `#08090A` 单色基底 + 纯白单主按钮；`FIG 0.1` 开放式 1px 线框分栏取代圆角盒子 |
| **Stripe** | 高转化展示官网 / 金融与 B2B | 贯穿全页 1px 纵向辅助网格线；同字号「深墨+次灰」双色主标题 + 实时等宽数据锚点 |
| **Recent.design (Godly)** | 创意作品流 / 瀑布流画廊 | 外框纯白+黑灰极致退让；异质卡片统一圆角 + 1px 浅描边 + 固定角标 |
| **Siteinspire** | 编辑感精选画廊 / 作品集 | `#F4F4F5` 美术馆画框式宽留白衬底（0 投影）+ 首行 2 列、下文 3 列节奏切换 |
| **Awwwards** | 多维筛选目录 / 专业资源库 | 浅灰槽多维线框下拉筛选 + 激活计数徽章 + `Reset filters`；极细描边单行语义徽章 |
| **Land-book** | 温暖质感目录 / 轻量工具 | `#F9F9F8` 暖灰纸底 + `#057A55` 墨绿单强调；居中胶囊搜索框内嵌 `/` 快捷键提示 |
| **Mobbin** | SaaS 产品展示官网 | 纯黑大标题内嵌彩色实体图标；吸顶顶栏 CTA 滚动后浮现；`iOS/Web` 实景嵌框演示 |
| **Dribbble** | 高密度卡片目录 / 社区检索 | 筛选栏下方紧跟可删除已选芯片（`Tag ×`）+ `Clear Filters`；4 列统一 `4:3` 紧凑元数据 + 骨架占位 |
| **Pinterest**（已登录采集） | SaaS 仪表盘 / Bento 拼贴 | 3–4 格 KPI 顶栏「首卡实心强调+余卡白底」+ 柱图单峰高亮；`1×1/2×1/2×2` 闭合对齐 + 单卡单焦点大字指标 |

---

## 五、状态反馈、动效 Token 与微交互落地写法

### 1. 动效曲线与无障碍降级（Codrops / Emil Kowalski 实践）
- 摒弃生硬的默认 `ease` 与浮夸的弹跳，采用**快进慢停**减速曲线；按压反馈快速（`120ms`），浮层进入稳健（`220ms`）。

```css
:root {
  --duration-instant: 120ms; /* 按钮按压、开关切换 */
  --duration-fast:    180ms; /* Hover 边框、Tooltip、焦点环 */
  --duration-normal:  260ms; /* 抽屉、弹窗、Tab 指示条 */

  --ease-out:    cubic-bezier(0.16, 1, 0.3, 1);     /* 进场首选：顺滑减速 */
  --ease-in-out: cubic-bezier(0.65, 0, 0.35, 1);    /* 状态切换 */
  --ease-tactile:cubic-bezier(0.2, 0, 0, 1);        /* 按钮物理按压 */
}

/* 强制无障碍降级：尊重系统减弱动态偏好 */
@media (prefers-reduced-motion: reduce) {
  *, *::before, *::after {
    animation-duration: 0.01ms !important;
    animation-iteration-count: 1 !important;
    transition-duration: 0.01ms !important;
    scroll-behavior: auto !important;
  }
}
```

### 2. 交互组件 8 态完整契约（以按钮和输入框为例）
所有可交互控件必须同时定义以下状态，禁止「只有默认态和 hover」：
1. **Default**：清晰可识别为可点击/可输入。
2. **Hover**：`150~180ms` 平滑变色或边框加深，不改变盒子尺寸。
3. **Focus-Visible**：键盘导航必显高对比焦点环（`outline: 2px solid var(--accent); outline-offset: 2px;`），**严禁全局 `outline: none` 又不补替代样式**。
4. **Active（按压）**：轻微物理回弹 `transform: scale(0.98)`（仅按钮/卡片）。
5. **Disabled**：`opacity: 0.45; cursor: not-allowed; pointer-events: none;` 并保留语义可读。
6. **Loading**：锁定宽度防止按钮塌缩，显示轻量旋转指示器并禁用重复提交。
7. **Error / Validation**：不仅靠红框（色盲不友好），必须同时在控件下方给出具体可修正的中文错误提示与图标。
8. **Empty（列表/表格无数据）**：交代原因 + 提供 1 个主行动按钮（如「创建第一条预约」），绝不留一片空白白板。

```css
.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: var(--space-2);
  min-height: 38px;
  padding: 0 var(--space-4);
  border-radius: var(--radius-sm);
  font-family: var(--font-sans);
  font-size: var(--text-sm);
  font-weight: 600;
  border: 1px solid transparent;
  cursor: pointer;
  transition: background-color var(--duration-fast) var(--ease-out),
              border-color var(--duration-fast) var(--ease-out),
              transform var(--duration-instant) var(--ease-tactile);
}
.btn-primary {
  background: var(--accent);
  color: var(--accent-fg, #FFFFFF);
}
.btn-primary:hover:not(:disabled)  { background: var(--accent-hover); }
.btn-primary:active:not(:disabled) { transform: scale(0.98); }
.btn:focus-visible {
  outline: 2px solid var(--accent);
  outline-offset: 2px;
}
.btn:disabled {
  opacity: 0.45;
  cursor: not-allowed;
}
```

---

## 六、页面交付前品味自检清单（Taste Gate）

每次生成或修改前端页面，提交前逐条勾检：

- [ ] **风格声明清晰**：已明确选用风格 A（极简后台）/ B（编辑风官网）/ C（Bento 卡片流），且全页样式只引用 CSS 变量 Token，无散落魔法数值。
- [ ] **0 AI 模板味**：无蓝紫霓虹渐变、无泛滥 `Inter`、无 3 等宽凑数卡片、无满屏 `rounded-2xl + shadow-lg`、无灰字压彩底。
- [ ] **对比度与字号达标**：正文/次级文字对比度 ≥ 4.5:1，边框与焦点环 ≥ 3:1，中文无 < 12px 极小字，数据列启用 `tabular-nums`。
- [ ] **交互 8 态完整**：`hover / focus-visible / active / disabled / loading / error / empty` 均已覆盖，且包含 `prefers-reduced-motion` 降级。
- [ ] **响应式与溢出口径**：在 1440px 桌面、768px 平板与 375px 手机视口下均无横向滚动条爆出、无文字截断重叠；长表格或 SVG 图表包裹在局部 `overflow-x: auto` 容器内。
