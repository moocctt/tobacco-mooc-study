"""Check a skill package's structural invariants without a live login."""

from __future__ import annotations

import json
import re
import sys
from pathlib import Path

MAX_BODY_LINES = 500
MAX_DESCRIPTION_CHARS = 1024
FORBIDDEN = [
    (re.compile(r"BEGIN:VCALENDAR", re.I), "已删除的日历功能残留"),
    (re.compile(r"--format\s+ics", re.I), "已删除的 ICS 参数残留"),
    (re.compile(r"--ics\b", re.I), "已删除的 ICS 参数残留"),
    (re.compile(r"publish_calendar", re.I), "已删除的日历发布残留"),
    (re.compile(r"手机日历", re.I), "已删除的手机日历文案残留"),
    (re.compile(r"\b1[3-9]\d{9}\b"), "疑似真实手机号"),
    (re.compile(r"(?i)(password|token)\s*[:=]\s*[A-Za-z0-9+/=]{24,}"), "疑似真实凭据"),
]
DOC_FILES = ["README.md", "assets/readme/source/gen_assets.py", "assets/readme/hero.svg"]


def check(root: Path) -> list[str]:
    errors: list[str] = []
    skill = root / "SKILL.md"
    if not skill.exists():
        return ["SKILL.md 缺失"]

    text = skill.read_text(encoding="utf-8")
    parts = text.split("---", 2)
    if len(parts) < 3 or not parts[1].strip().startswith("name:"):
        return ["SKILL.md frontmatter 缺失或格式错误"]

    frontmatter = parts[1]
    name = re.search(r"^name:\s*(\S+)", frontmatter, re.M)
    description = re.search(r"^description:\s*(.+)$", frontmatter, re.M)
    if not name or not name.group(1):
        errors.append("frontmatter.name 为空")
    if not description or not description.group(1).strip():
        errors.append("frontmatter.description 为空")
    elif len(description.group(1)) > MAX_DESCRIPTION_CHARS:
        errors.append(f"description 超过 {MAX_DESCRIPTION_CHARS} 字符")

    body = parts[2]
    if len(body.splitlines()) > MAX_BODY_LINES:
        errors.append(f"SKILL.md 正文超过 {MAX_BODY_LINES} 行")

    for pattern, label in FORBIDDEN:
        if pattern.search(text):
            errors.append(label)

    for rel in DOC_FILES:
        doc_file = root / rel
        if doc_file.exists():
            doc_text = doc_file.read_text(encoding="utf-8")
            for pattern, label in FORBIDDEN:
                if pattern.search(doc_text):
                    errors.append(f"{rel}: {label}")

    for match in re.findall(r"@//([A-Za-z0-9_./-]+)", text):
        path = match.rstrip("/.")
        if not (root / path).exists():
            errors.append(f"引用不存在: @//{path}")

    for match in re.findall(r"/Users/[^\s`。，；]+|C:\\\\[^\s`。，；]+", text):
        errors.append(f"本地绝对路径: {match}")

    evals_file = root / "evals" / "evals.json"
    if not evals_file.exists():
        errors.append("evals/evals.json 缺失")
    else:
        try:
            data = json.loads(evals_file.read_text(encoding="utf-8"))
        except json.JSONDecodeError as exc:
            errors.append(f"evals/evals.json 非法 JSON: {exc}")
            return errors
        if data.get("skill_name") != (name.group(1) if name else None):
            errors.append("evals.json skill_name 与 frontmatter.name 不一致")
        ids = [e.get("id") for e in data.get("evals", [])]
        if len(ids) != len(set(ids)):
            errors.append("evals.json id 重复")
        metadata_by_id: dict[int, dict] = {}
        for meta_file in sorted((root / "evals").glob("*/eval_metadata.json")):
            try:
                meta = json.loads(meta_file.read_text(encoding="utf-8"))
            except json.JSONDecodeError as exc:
                errors.append(f"{meta_file.relative_to(root)} 非法 JSON: {exc}")
                continue
            eval_id = meta.get("eval_id")
            if not isinstance(eval_id, int):
                errors.append(f"{meta_file.parent.name} eval_id 非法")
                continue
            if eval_id in metadata_by_id:
                errors.append(f"eval_metadata eval_id 重复: {eval_id}")
            metadata_by_id[eval_id] = meta
            if not meta.get("eval_name") or not meta.get("prompt"):
                errors.append(f"eval {eval_id} metadata 缺少 eval_name/prompt")
            if not isinstance(meta.get("assertions"), list):
                errors.append(f"eval {eval_id} assertions 必须是列表")
        for item in data.get("evals", []):
            eval_id = item.get("id")
            if not item.get("prompt") or not item.get("expected_output"):
                errors.append(f"eval {eval_id} 缺少 prompt/expected_output")
            if not item.get("expectations"):
                errors.append(f"eval {eval_id} 无 expectations")
            meta = metadata_by_id.get(eval_id)
            if meta is None:
                errors.append(f"eval {eval_id} 缺少 eval_metadata.json")
            elif meta.get("prompt") != item.get("prompt"):
                errors.append(f"eval {eval_id} metadata prompt 与 evals.json 不一致")

    return errors


def main(argv: list[str] | None = None) -> int:
    args = sys.argv[1:] if argv is None else argv
    root = Path(args[0]).resolve() if args else Path(__file__).resolve().parents[1]
    errors = check(root)
    if errors:
        for error in errors:
            print(error, file=sys.stderr)
        return 1
    print("skill structure: OK")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
