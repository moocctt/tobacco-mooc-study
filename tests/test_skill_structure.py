from __future__ import annotations

import json
import subprocess
import sys
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parents[1]
CHECKER = ROOT / "scripts" / "check_skill_structure.py"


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
