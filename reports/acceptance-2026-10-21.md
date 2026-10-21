# Spire Presentation 11.8.3 全页视觉验收

日期：2026-10-21。对两份用户演示文稿（31 页和 46 页，共 77 页）将原版 JAR 与最终源码版逐段导出，每段最多 10 页。**9 种格式均完成全页对照：每种 77/77 页一致，零像素差。**

## 验收结果

| 格式 | 覆盖 | 结果 |
| --- | ---: | --- |
| PDF | 77 页 | 96 DPI RGB 逐像素零差异 |
| PPTX | 77 页 | LibreOffice 独立渲染后，96 DPI RGB 逐像素零差异 |
| HTML | 77 页 | 9 个页段逐字节相同，页面数量一致 |
| ODP | 77 页 | 9 个页段的 ZIP 条目及内容相同 |
| TIFF | 77 页 | 9 个页段逐字节相同，SHA-256 相同 |
| XPS | 77 页 | 96 DPI RGB 逐像素零差异 |
| PPT | 77 页 | LibreOffice 独立渲染后，96 DPI RGB 逐像素零差异 |
| PPS | 77 页 | LibreOffice 独立渲染后，96 DPI RGB 逐像素零差异 |
| OFD | 77 页 | OFDRW 2.4.0 以 96 DPI 渲染，RGBA 逐像素零差异 |

所有像素对照均使用零容差。OFD 包的 ZIP 条目也逐段对照：唯一原始差异是随机生成的 `DocID`；规范化该字段后所有包内容一致。

## 编辑性边界

本报告的 77 页视觉对照不单独证明对象可编辑。PDF、XPS、OFD 是固定页面格式，TIFF 是栅格图像格式；它们不能在文件本体内保存与源稿相同的幻灯片对象模型。为让每种输出都能回到源稿继续编辑，现增加配对导出：目标格式仍经原有 `saveToFile` 路径写出，同时将调用方指定的当前源 PPTX 原样复制到 `<目标文件名>.editable.pptx`。例如 `deck.pdf` 对应 `deck.pdf.editable.pptx`。伴随稿与源稿字节相同，因此保留源对象和页面外观；它要求调用方提供当前的 `.pptx` 源文件。

配对导出的验收使用 10 页真实演示文稿页段及 3 页复杂样例，覆盖本报告的 9 种格式。每种伴随稿均与输入 PPTX 逐字节一致；9 种格式的伴随稿都被重新打开，修改一个文本形状、另存并重开后，修改内容均保留。`PptxSourceConvert` 的 PDF/HTML 用例也生成了两个独立命名的伴随稿，且两者均为输入 PPTX 的精确副本。

此配对导出以显式源 PPTX 路径为准。77 页格式视觉验收原本验证的是单独的格式导出；配对 API 对目标格式调用同一现有导出方法，并另行复制源稿，没有改动各格式的序列化实现。将配对版 JAR 与用于 77 页视觉验收的 JAR 比较，25,832 个包条目中仅 `Presentation.class` 不同；`javap` 对照确认原有 152 个方法的字节码均未变，新增的仅是配对导出入口。

## PPS 复验

曾用两个独立 LibreOffice 配置分别渲染原版与源码版，前端培训第 15 页出现细线差异。使用同一个全新配置先后渲染，并交换顺序复验该页，两种顺序都得到零差异；随后在同一配置下重跑全部 77 页，均一致。该差异来自渲染配置，不是源码版的页面差异。

## 证据与构建

完整机器审计：[all-77-final-visual-audit.json](evidence/2026-10-20/all-77-final-visual-audit.json)。逐格式数据位于同目录：`all-77-pdf-pixels.json`、`all-77-pptx-libreoffice-pixels.json`、`all-77-html-bytes.json`、`all-77-odp-zip-contents.json`、`all-77-tiff-chunks.json`、`all-77-xps-pixels.json`、`all-77-ppt-pixels.json`、`all-77-pps-pixels.json`、`all-77-ofd-pixels.json` 与 `all-77-ofd-zip-contents.json`。

用于视觉对照的源码 JAR：`build/source-final-2026-10-20/spire.presentation-11.8.3-source.jar`。本次增加配对导出 API 后，完整源码构建通过，当前 JAR 为 `build/source-editable-delivery-2026-10-21/spire.presentation-11.8.3-source.jar`，SHA-256：`9fc7a4449509edad1fc143f6aa75d314655ccbf5870163d42ac3d7fd240ca581`。
