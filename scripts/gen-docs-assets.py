#!/usr/bin/env python3
"""生成 docs/ 两份发布页文档的头图与章节横幅 SVG（与 assets/readme/hero.svg 同一视觉语法）。"""
import os

OUT = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))), "assets", "readme")

FONT = "-apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', sans-serif"
MONO = "ui-monospace, SFMono-Regular, Menlo, Consolas, monospace"
# 语法（源自 hero.svg）：深底、面板色、描边、三级文字色、双模式强调色
BG, PANEL, STROKE = "#0B1118", "#111A24", "#22303F"
FG, MUT, DIM = "#E8EEF6", "#A8B6C8", "#7A8A9E"
MODES = {
    "fast": {"accent": "#F2A66B", "chip": "#C25E12", "glyph": "⚡", "name": "快速刷课 · 学习助手",
             "eyebrow": "TAMPERMONKEY USERSCRIPT · mooc.ctt.cn · 快速学习助手",
             "value1": "学时报满自动终报结算，几分钟刷完一门课。",
             "value2": "班级任务自动展开；当天配额用完会明确告诉你。"},
    "unattended": {"accent": "#6FD39B", "chip": "#1F7A46", "glyph": "▶", "name": "无人值守 · 学习助手",
                   "eyebrow": "TAMPERMONKEY USERSCRIPT · mooc.ctt.cn · 自动学习助手",
                   "value1": "只真实播放，不代报任何进度，学时与真实时间 1:1。",
                   "value2": "静音挂后台自动续播；播到底由平台自己记账。"},
}

def header_svg(m):
    chip_w = 150
    return f'''<svg xmlns="http://www.w3.org/2000/svg" width="1200" height="230" viewBox="0 0 1200 230" role="img" aria-labelledby="ht hd">
  <title id="ht">{m["glyph"]} {m["name"]}：烟草网络学院油猴脚本</title>
  <desc id="hd">{m["value1"]}{m["value2"]}</desc>
  <rect width="1200" height="230" rx="24" fill="{BG}"/>
  <rect x="0" y="0" width="1200" height="230" rx="24" fill="none" stroke="{STROKE}"/>
  <g font-family="{FONT}">
    <rect x="52" y="52" width="6" height="76" rx="3" fill="{m["accent"]}"/>
    <text x="76" y="72" font-size="17" fill="{DIM}" letter-spacing="2.5" font-family="{MONO}">{m["eyebrow"]}</text>
    <text x="76" y="112" font-size="40" font-weight="700" fill="{FG}">{m["glyph"]} {m["name"]}</text>
    <text x="76" y="148" font-size="20" fill="{MUT}">{m["value1"]}</text>
    <text x="76" y="176" font-size="20" fill="{MUT}">{m["value2"]}</text>
    <rect x="1000" y="58" width="{chip_w}" height="34" rx="17" fill="{m["chip"]}"/>
    <text x="{1000 + chip_w / 2}" y="80" font-size="18" fill="#FFFFFF" text-anchor="middle">专属面板样式</text>
    <g font-family="{MONO}" font-size="16" fill="{DIM}" text-anchor="end">
      <text x="1148" y="130">右下角悬浮面板</text>
      <text x="1148" y="154" fill="{m["accent"]}">强调色取自平台品牌色</text>
      <text x="1148" y="178">日志保留 60 行</text>
    </g>
    <line x1="52" y1="200" x2="1148" y2="200" stroke="{STROKE}"/>
    <text x="52" y="220" font-size="15" fill="{DIM}" font-family="{MONO}">非官方工具 · 仅供个人学习进度管理 · 后果自负</text>
  </g>
</svg>
'''


try:
    for key, m in MODES.items():
        with open(os.path.join(OUT, f"docs-{key}-header.svg"), "w", encoding="utf8") as f:
            f.write(header_svg(m))
    print("generated:", sorted(f for f in os.listdir(OUT) if f.startswith("docs-")))
except OSError as e:
    raise SystemExit(f"write failed: {e}") from e
