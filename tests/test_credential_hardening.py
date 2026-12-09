"""S1/S2 回归：密码明文回退显式 opt-in；expires_at 统一 CN_TZ 解析。"""
import sys
from datetime import timedelta
from pathlib import Path
from types import SimpleNamespace

import pytest

SCRIPTS = Path(__file__).resolve().parents[1] / "scripts"
sys.path.insert(0, str(SCRIPTS))
import tobacco  # noqa: E402


def test_protect_plain_requires_explicit_optin(monkeypatch):
    """无加密后端时默认拒绝；只有 allow_plain=True 才回退明文。"""
    def no_keyring(*a, **k):
        raise ImportError("no keyring")

    monkeypatch.setattr(sys, "platform", "linux")
    monkeypatch.setitem(sys.modules, "keyring", None)
    monkeypatch.setattr("builtins.__import__", _guard_import(no_keyring), raising=True)

    with pytest.raises(RuntimeError, match="allow-plaintext"):
        tobacco._protect("pw")
    enc, blob = tobacco._protect("pw", allow_plain=True)
    assert enc == "plain"
    assert blob == b"pw"


def _guard_import(noop):
    real_import = __import__

    def guarded(name, *args, **kwargs):
        if name == "keyring":
            noop()
        return real_import(name, *args, **kwargs)
    return guarded


def test_load_link_token_expiry_naive_exp_is_cn_tz(monkeypatch, tmp_path):
    """naive expires_at 按北京时间解释，避免与 aware now 比较 TypeError。"""
    data_dir = tmp_path / "data"
    data_dir.mkdir()
    sess = data_dir / "session.dat"
    # 1 小时前（naive，北京时间口径）→ 视为已过期
    expired = (tobacco.cn_now() - timedelta(hours=1)).replace(tzinfo=None).isoformat()
    sess.write_text(
        '{"enc":"plain","token_b64":"dG9r","expires_at":"%s"}' % expired,
        encoding="utf-8",
    )
    monkeypatch.setattr(tobacco, "DATA_DIR", data_dir)
    # 明确重设 import 守卫，避免上一测试 monkeypatch 残留
    token, exp = tobacco.load_link_token()
    assert token == ""
    assert exp == expired


def test_load_link_token_expiry_aware_exp(monkeypatch, tmp_path):
    """aware expires_at 也能正确比较（此前 naive now 会 TypeError）。"""
    data_dir = tmp_path / "data2"
    data_dir.mkdir()
    sess = data_dir / "session.dat"
    expired = (tobacco.cn_now() - timedelta(hours=1)).isoformat()
    sess.write_text(
        '{"enc":"plain","token_b64":"dG9r","expires_at":"%s"}' % expired,
        encoding="utf-8",
    )
    monkeypatch.setattr(tobacco, "DATA_DIR", data_dir)
    token, exp = tobacco.load_link_token()
    assert token == ""
    assert exp == expired
