from pathlib import Path

from scripts.check_skill_structure import check


def test_skill_structure():
    root = Path(__file__).resolve().parents[1]
    assert check(root) == []
