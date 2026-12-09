"""P0: plan --json --login-links 不得把完整 access_token 打到 stdout。

stdout 常被重定向到日志/管道/CI，带 token 的 login_url 一旦落盘就是凭据泄露。
默认打码，只有显式 --print-token 才原样输出；--out 文件始终写完整链接并收权限。
"""
from __future__ import annotations

import json
import sys
from types import SimpleNamespace

import pytest

import tobacco


def test_redact_login_tokens_strips_token_from_all_link_fields():
    plan = {
        "days_plan": [
            {"date": "2026-12-09", "items": [
                {"title": "A", "login_url": "https://mooc.ctt.cn/#access_token=SECRET123&token_type=Bearer&state=%2Fhome"},
                {"title": "B", "url": "https://mooc.ctt.cn/#/plain"},
            ]},
        ],
        "overflow": [
            {"title": "C", "login_url": "https://mooc.ctt.cn/#access_token=SECRET456&token_type=Bearer&state=%2Fx"},
        ],
        "warnings": [],
    }
    safe = tobacco.redact_login_tokens(plan)
    assert "SECRET123" not in json.dumps(safe, ensure_ascii=False)
    assert "SECRET456" not in json.dumps(safe, ensure_ascii=False)
    assert "access_token=<redacted>" in safe["days_plan"][0]["items"][0]["login_url"]
    assert "access_token=<redacted>" in safe["overflow"][0]["login_url"]
    # 原 plan 不变：--out 写文件仍要完整链接
    assert "SECRET123" in plan["days_plan"][0]["items"][0]["login_url"]


def test_cmd_plan_json_redacts_token_by_default(tmp_path, monkeypatch, capsys):
    def fake_load_db():
        return {"tasks": [{
            "id": "bt0:X", "title": "测试课", "kind": 0, "status": "todo",
            "hours": 1.0, "progress": 0, "deadline": "2026-12-20", "url": "https://mooc.ctt.cn/#/study/course",
        }]}
    monkeypatch.setattr(tobacco, "TASKS_FILE", tmp_path / "tasks.json")
    monkeypatch.setattr(tobacco, "load_db", fake_load_db)
    monkeypatch.setattr(tobacco, "load_link_token", lambda: ("SECRETTOKEN", None))
    args = SimpleNamespace(
        work_profile=None, weekday_hours=None, weekend_hours=None, daily_hours=None,
        priority=None, start="2026-12-09", days=2, login_links=True,
        print_token=False, json=True, out=None, html=False,
    )
    assert tobacco.cmd_plan(args) == 0
    out = capsys.readouterr().out
    assert "SECRETTOKEN" not in out
    assert "access_token=<redacted>" in out


def test_cmd_plan_json_prints_token_with_explicit_flag(tmp_path, monkeypatch, capsys):
    def fake_load_db():
        return {"tasks": [{
            "id": "bt0:X", "title": "测试课", "kind": 0, "status": "todo",
            "hours": 1.0, "progress": 0, "deadline": "2026-12-20", "url": "https://mooc.ctt.cn/#/study/course",
        }]}
    monkeypatch.setattr(tobacco, "TASKS_FILE", tmp_path / "tasks.json")
    monkeypatch.setattr(tobacco, "load_db", fake_load_db)
    monkeypatch.setattr(tobacco, "load_link_token", lambda: ("SECRETTOKEN", None))
    args = SimpleNamespace(
        work_profile=None, weekday_hours=None, weekend_hours=None, daily_hours=None,
        priority=None, start="2026-12-09", days=2, login_links=True,
        print_token=True, json=True, out=None, html=False,
    )
    assert tobacco.cmd_plan(args) == 0
    out = capsys.readouterr().out
    assert "SECRETTOKEN" in out
