# 全部现有格式路径的视觉验收

2026-10-17。结论：现有矩阵的 **34 条格式路径全部通过**，执行过的页面、图像和视频帧与原 JAR 的像素差异均为 **0**，未使用容差。完整源码编译错误为 0。该结论限定于下述样例和固定运行环境，不代表任意文档、字体、平台及全部内部 API 已完全等价。

机器可读汇总：[acceptance.json](evidence/2026-10-17/acceptance.json)。

## 交付及构建

- 25,668 个源码输入，生成 25,757 个运行时类；包含 72 项原始非 class 资源及 3 项许可证文件。
- OpenJDK/javac 26.0.2，source/target 25，classfile major 69；编译使用 JDK 17.0.20.1 system image。编译 classpath 为空，无原业务 JAR 或依赖 JAR 兜底。
- 构建剔除 29 个明确列出的迭代器编译包装方法及 1 个仅供编译的枚举适配类，回放名称、类型、标志、签名、异常声明、枚举和桥接引用。
- 最终 JAR 的全部 class 与实际验收的源码运行时逐字节一致；资源及许可证逐项校验；构建诊断 JSON 不进入 JAR。
- 最终 JAR SHA-256：`ccdeb2d8db907da05834fc4a9fe62c65b695d4be017e298313094e1ce8a8151e`。
- 原始只读 oracle SHA-256：`c5ba7fb5b91bd099c766c4f2fbae970432753cf8a71f30d3aa70cf3a8c71ecf5`。

构建命令见 [README](../README.md)。JAR、原始业务 JAR、分析历史、QA 依赖、宿主字体和用户文档不提交到 Git；源码、必要资源、构建数据、许可证及精简证据提交。

## 格式矩阵

| 路径 | 验收方式 | 结果 |
| --- | --- | --- |
| PPT、PPS、DPS、DPT | LibreOffice → PDFium，12 页；另做保存重开状态及原生像素比较 | PASS，0 像素差异 |
| PPTX/PPSX 2007、2010、2013、2016、2019，POTX、PPTM | 12 路径 × 3 页，独立打开/渲染 | PASS，0 像素差异 |
| ODP | 独立打开/渲染 3 页 | PASS，0 像素差异 |
| PDF | PDFium 独立渲染 3 页 | PASS，0 像素差异 |
| 枚举槽 22、Markdown | 按原行为输出 PPTX ZIP；各 3 页独立打开/渲染 | PASS，0 像素差异 |
| XPS | MuPDF 独立渲染 3 页 | PASS，0 像素差异 |
| OFD | OFDRW 独立渲染 3 页 | PASS，0 像素差异 |
| HTML | Chrome 三页全长截图，1000×2188 RGBA；字体加载完成后截图 | PASS，0 像素差异，HTML 字节一致 |
| 多页 TIFF | JDK ImageIO 独立解码全部 3 帧 | PASS，0 像素差异 |
| 专用 SVG、SVGZ API | MuPDF 渲染全部三页堆叠内容；另验 18 组默认/范围/越界夹取输出 | PASS，0 像素差异 |
| PNG、JPEG、BMP、GIF、TIFF、WBMP 图像编码 | 3 页 × 2 尺寸 × 6 编码，36 组原生及独立解码像素 | PASS，0 像素差异 |
| MP4、WMV | 固定 Linux/FFmpeg/字体环境；每种 6 帧，共 12 帧逐 RGBA 比较 | PASS，0 像素差异 |

合计：24 个非视频 `FileFormat` 路径 + 2 个专用 SVG/SVGZ 路径 + 6 个图像编码路径 + 2 个视频路径 = 34。`AUTO` 是按扩展名选择格式的分派值，不作为独立格式计数。槽 22 和 Markdown 的原始 PPTX 回退行为得到保留，未宣称新增 Markdown 导出功能。

最终 JAR 直接执行全部 34 条导出路径，未依赖分析目录内的业务 class 或资源目录。最终 JAR 的 Office/PDF 共 60 页、XPS/OFD、SVG/SVGZ、TIFF 和视频均再次独立打开/渲染。[导出结果](evidence/2026-10-17/exports-all-32.json)、[60 页像素](evidence/2026-10-17/office-pdf-60-pages.json)、[视频帧](evidence/2026-10-17/video-12-frames.json)。

原生 36 组图像、17 种演示文件重开和 18 组 SVG 重载证据来自前一完整验收运行时。最终仅增加了 `sprjwaa` 的 HTML 修复：32 条路径的实际方法入口计数确认，这 9 个方法仅在 HTML 路径执行（37 次），其他 31 条路径调用数为 0；其他 class 与资源字节一致。HTML 已重新完成浏览器验收，最终 JAR 的 HTML/TIFF/SVG/SVGZ 及 6 种首图编码内容也与原输出一致。[执行范围证据](evidence/2026-10-17/html-method-scope.json)、[输出内容一致性](evidence/2026-10-17/jar-output-content-identity.json)。视频另以最终 JAR 重跑并核对全部帧。

封装最后只增加 `META-INF/licenses/JNA-AL2.0.txt`；所有已测业务 class、资源及其他条目逐字节不变。[封装校验](evidence/2026-10-17/build-and-package.json)。

## 样例、运行环境及行为检查

复杂样例含三张可见幻灯片：组合/旋转形状、中英文和希腊文、渐变、透明 PNG、3×3 表格、柱状图。另重新创建三页样式文档，覆盖 12 个旋转文本形状、文本替换、第三页隐藏、保存重开、形状状态与像素比较。生成器及标准向量探针见 [tests/acceptance](../tests/acceptance/README.md)。

- 17 种演示输入：原 JAR 同输入与源码读取、源码输出重开，比较页数、隐藏状态、形状几何、文本及原生像素。
- 5 个非法输入：异常类型、消息及清理行为与原 JAR 一致。
- Base64：4,128 组切片向量，与原 JAR 和 JDK 编码器一致。
- 小端写入：10,056 组数值/边界用例，与原 JAR 一致；独立算术结果一致。
- 705 个枚举：名称、顺序、字段身份、`values`/`valueOf`/反射、内部状态及字符串驻留身份一致。
- 最终 JAR 的 25,604 个原业务类通过不初始化的链接、成员类型反射及 `-Xverify:all` 检查；类来源均为该 JAR。此项不证明全部静态初始化和未知业务分支可用。
- 5 个构建工具回归测试通过，覆盖压缩映射、引用改名、Code 保持、签名/异常元数据、冲突/静态性保护及运行时封装边界。

独立渲染器：LibreOffice 25.2.2.2、PDFium 4.30.0、MuPDF 1.26.4、OFDRW 2.4.0、HeadlessChrome 155。Office/PDF/XPS/OFD 使用 96 DPI；图像另验 320×240、960×720。Chrome 固定软件渲染、DPR 1、浅色及 reduced-motion，等待 `document.fonts.ready`。视频固定镜像 `sha256:5070f8eec1e2ceb134b75c3f9d85330799667394b0e27adf98953faecad91a3d`，禁用网络，固定 QA 字体、1 fps、每页 1 秒及单线程。像素比较包含所有 RGB/RGBA 通道。

## 修复及差异记录

本次恢复了十进制单例初始化顺序、XML 范围操作、图表构造与布局、图表样式 XML 父子关系、私有标志字段绑定、PNG DPI 数组类型、旧版格式形状别名、Base64 长输出偏移、小端字节写入，以及 PDF/XPS/OFD 与 HTML 的渐变/图片处理。修复依据原始字节码、字段描述符及首次行为分歧，未通过像素阈值或样例专用常数拟合。

`sprzal` 的原始类在 JDK 8、17、26 上验证失败。用户明确允许修复原始缺陷并做标准向量验证，四个损坏轮函数按固定 Bouncy Castle r1rv78 算法修复。最终 JAR 通过 48 次已知答案方向、8,064 组往返/字节宽字符及 26 组非法输入检查。它是标准算法修复，不是与无效原类运行等价。[修复授权与方法清单](original-defect-repairs.json)、[标准验证](evidence/2026-10-17/fpe-standard-repair.json)。BC 许可证随源码及 JAR 保留。JNA 保留其原许可说明，并附上[固定版本 Apache 2.0 许可正文](https://raw.githubusercontent.com/java-native-access/jna/5.17.0/AL2.0)。

## 四项门禁的边界

| 门禁 | 结论 | 边界 |
| --- | --- | --- |
| 输出与视觉 | PASS，矩阵内 100% | 34 路径，已执行页面/帧像素差异 0；未知输入与其他环境未证明 |
| JVM 行为 | PASS，已执行用例 | 创建/编辑/隐藏页/保存重开、异常、标准向量、枚举及类链接 |
| 完整结构/ABI | INCOMPLETE | 812 个内部/合成/初始化成员缺失，941 个源码支持成员额外存在，1 项 PNG 继承兼容适配差异；普通 public/protected 可调用成员缺失为 0。enclosing/nest/annotation 元数据未证明全面一致 |
| 全局严格源码完整性 | UNKNOWN | 失败标记/AME 占位为 0；136,931 个原方法检查中，丢失原副作用的常量默认/空体候选为 0；不证明所有私有方法、分支、返回 null 或吞异常语义均完整 |

PNG 采用组合适配器，以兼容新 JDK 中不可继承的 PNG writer；其输出检查与继承差异分别记录。完整 ABI 清单见 [abi-member-inventory.json](evidence/2026-10-17/abi-member-inventory.json)。不能把本次视觉验收结论解释为整库源码、反射元数据及任意输入已完全恢复。
