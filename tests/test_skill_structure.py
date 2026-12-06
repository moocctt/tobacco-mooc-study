from __future__ import annotations

import json
import subprocess
import sys
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parents[1]
CHECKER = ROOT / "scripts" / "check_skill_structure.py"
META_FILE = "evals/eval-1/eval_metadata.json"
DOC_FILE = "README.md"


def run_check(root: Path) -> subprocess.CompletedProcess[str]:
    return subprocess.run(
        [sys.executable, str(CHECKER), str(root)],
        cwd=ROOT,
        capture_output=True,
        text=True,
        check=False,
    )


def make_skill(root: Path, body: str = "正文\n", evals: dict[str, Any] | None = None) -> None:
    root.mkdir(parents=True, exist_ok=True)
    (root / "SKILL.md").write_text(
        "---\nname: tobacco-mooc-study\ndescription: 测试描述\n---\n" + body,
        encoding="utf-8",
    )
    eval_dir = root / "evals"
    eval_dir.mkdir(exist_ok=True)
    payload = evals or {
        "skill_name": "tobacco-mooc-study",
        "evals": [{"id": 1, "prompt": "p", "expected_output": "e", "expectations": ["x"]}],
    }
    (eval_dir / "evals.json").write_text(json.dumps(payload), encoding="utf-8")
    for item in payload.get("evals", []):
        eval_id = item.get("id")
        if not isinstance(eval_id, int):
            raise ValueError("eval id 必须是整数")
        meta_dir = eval_dir / f"eval-{eval_id}"
        meta_dir.mkdir(exist_ok=True)
        meta = {
            "eval_id": item.get("id"),
            "eval_name": f"eval-{item.get('id')}",
            "prompt": item.get("prompt"),
            "assertions": [],
        }
        (meta_dir / "eval_metadata.json").write_text(json.dumps(meta), encoding="utf-8")


def test_skill_structure_ok():
    result = run_check(ROOT)
    assert result.returncode == 0
    assert "skill structure: OK" in result.stdout


def test_missing_eval_fails(tmp_path: Path):
    root = tmp_path / "skill"
    make_skill(root)
    (root / "evals" / "evals.json").unlink()
    result = run_check(root)
    assert result.returncode == 1
    assert "evals/evals.json 缺失" in result.stderr


def test_deleted_feature_fails(tmp_path: Path):
    root = tmp_path / "skill"
    make_skill(root, "BEGIN:VCALENDAR\n")
    result = run_check(root)
    assert result.returncode == 1
    assert "已删除的日历功能残留" in result.stderr


def test_missing_reference_fails(tmp_path: Path):
    root = tmp_path / "skill"
    make_skill(root, "见 @//references/missing.md\n")
    result = run_check(root)
    assert result.returncode == 1
    assert "引用不存在: @//references/missing.md" in result.stderr


def test_missing_eval_metadata_fails(tmp_path: Path):
    root = tmp_path / "skill"
    make_skill(root)
    (root / META_FILE).unlink()
    result = run_check(root)
    assert result.returncode == 1
    assert "eval 1 缺少 eval_metadata.json" in result.stderr


def test_metadata_prompt_mismatch_fails(tmp_path: Path):
    root = tmp_path / "skill"
    make_skill(root)
    meta_file = root / META_FILE
    meta = json.loads(meta_file.read_text(encoding="utf-8"))
    meta["prompt"] = "不同 prompt"
    meta_file.write_text(json.dumps(meta), encoding="utf-8")
    result = run_check(root)
    assert result.returncode == 1
    assert "eval 1 metadata prompt 与 evals.json 不一致" in result.stderr


def test_stale_calendar_doc_fails(tmp_path: Path):
    root = tmp_path / "skill"
    make_skill(root)
    (root / DOC_FILE).write_text("用 --ics 导出", encoding="utf-8")
    result = run_check(root)
    assert result.returncode == 1
    assert "README.md: 已删除的 ICS 参数残留" in result.stderr
