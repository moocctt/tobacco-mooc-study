"""mooc_api_login: token 原子落盘 + 扫码轮询限流 + 双通道汇合。

回归背景:
- token 落盘走 tmp 文件 + os.replace 原子替换: 中途崩溃不能留下半截 JSON 或 .tmp 垃圾
- 旧版把 mooc_token*.json 写在脚本目录, 导入时搬迁; 搬不动/搬过都不能炸导入
- 扫码轮询按 interval 限流; 已扫码但换票失败要立刻抛 QRLoginError, 不静默重试
"""
import json

import pytest

import mooc_api_login as m


class FakeSession:
    """qr_login 只给 session 赋 trust_env, 不会发真请求。"""

    def __init__(self):
        self.trust_env = True

TOK_FIRST = "t1"
TOK_SECOND = "t2"
TOK_POLL = "t"
BEARER = "Bearer"          # token_type 缺省值
SRC_APP_LOGIN = "app-login"  # 账密登录的端归属
SRC_QR_APP = "qr-app"       # APP 扫码的端归属


@pytest.fixture
def token_dir(tmp_path, monkeypatch):
    monkeypatch.setattr(m, "_TOKEN_DIR", str(tmp_path))
    monkeypatch.delenv("MOOC_HASH_KEY", raising=False)
    return tmp_path


# ---------------------------------------------------------------- token 原子写

def test_write_token_atomic_no_tmp_leftover(tmp_path):
    """落盘后目录里只有最终 JSON: .tmp 文件必须被 os.replace 消费掉。"""
    target = tmp_path / "nested" / "mooc_token.json"
    saved = m._write_token({"access_token": TOK_FIRST}, str(target), source="qr-app")

    body = json.loads(target.read_text(encoding="utf-8"))
    assert target.exists()
    assert body["access_token"] == TOK_FIRST
    assert list((tmp_path / "nested").iterdir()) == [target]   # 无 .tmp 残留
    assert saved["token_type"] == BEARER                       # 缺省补齐
    assert float(body["login_time"]) > 0                       # mooc_client 判有效期用
    assert saved["token_source"] == SRC_QR_APP


def test_write_token_overwrites_atomically(tmp_path):
    """二次写入走 os.replace 整文件替换, 不能出现新旧内容拼接。"""
    target = tmp_path / "mooc_token.json"
    m._write_token({"access_token": TOK_FIRST}, str(target))
    m._write_token({"access_token": TOK_SECOND}, str(target), source=SRC_APP_LOGIN)
    body = json.loads(target.read_text(encoding="utf-8"))
    assert body["access_token"] == TOK_SECOND
    assert body["token_source"] == SRC_APP_LOGIN
    assert list(tmp_path.iterdir()) == [target]


def test_write_token_keeps_existing_token_type(tmp_path):
    target = tmp_path / "mooc_token.json"
    saved = m._write_token({"access_token": TOK_FIRST,
                            "token_type": BEARER}, str(target))
    assert saved["token_type"] == BEARER


# ---------------------------------------------------------------- 旧 token 搬迁

def test_migrate_moves_legacy_tokens(monkeypatch, tmp_path):
    legacy, target = tmp_path / "legacy", tmp_path / "tokens"
    legacy.mkdir()
    (legacy / "mooc_token.json").write_text("{}", encoding="utf-8")
    (legacy / "other.txt").write_text("keep", encoding="utf-8")
    monkeypatch.setattr(m, "_SCRIPT_DIR", str(legacy))
    monkeypatch.setattr(m, "_TOKEN_DIR", str(target))

    m._migrate_legacy_tokens()

    assert (target / "mooc_token.json").exists()
    assert not (legacy / "mooc_token.json").exists()
    assert (legacy / "other.txt").exists()            # 非 token 文件不动


def test_migrate_does_not_overwrite_existing(monkeypatch, tmp_path):
    legacy, target = tmp_path / "legacy", tmp_path / "tokens"
    legacy.mkdir()
    target.mkdir()
    (legacy / "mooc_token.json").write_text('{"v": "old"}', encoding="utf-8")
    (target / "mooc_token.json").write_text('{"v": "new"}', encoding="utf-8")
    monkeypatch.setattr(m, "_SCRIPT_DIR", str(legacy))
    monkeypatch.setattr(m, "_TOKEN_DIR", str(target))

    m._migrate_legacy_tokens()

    assert json.loads((target / "mooc_token.json").read_text(encoding="utf-8")) == {"v": "new"}


def test_migrate_silent_on_listdir_error(monkeypatch):
    monkeypatch.setattr(m, "_SCRIPT_DIR", "/nonexistent/dir/for-test")
    monkeypatch.setattr(m, "_TOKEN_DIR", "/nonexistent/dir/for-test-tokens")
    m._migrate_legacy_tokens()                        # OSError 被吞掉, 不炸导入


def test_migrate_noop_when_dirs_identical(monkeypatch, tmp_path):
    """_TOKEN_DIR 就是脚本目录时直接返回, 不能把文件搬到原地。"""
    monkeypatch.setattr(m, "_SCRIPT_DIR", str(tmp_path))
    monkeypatch.setattr(m, "_TOKEN_DIR", str(tmp_path))
    m._migrate_legacy_tokens()                        # 不抛异常即通过


# ---------------------------------------------------------------- 扫码轮询限流

def test_qr_login_polls_with_interval_as_rate_limit(token_dir, monkeypatch):
    """轮询限流: 每两次查询之间 sleep(interval), 不能空转打爆服务端。"""
    monkeypatch.setattr(m, "_qr_issue", lambda s, kind, d=None: ("u1", b"PNG"))
    checks = {"n": 0}

    def check(s, kind, uid, key, on_error=None):
        checks["n"] += 1
        return {"access_token": TOK_POLL} if checks["n"] >= 3 else None

    monkeypatch.setattr(m, "_qr_check", check)
    slept = []
    monkeypatch.setattr(m.time, "sleep", slept.append)

    tok, _ = m.qr_login("app", session=FakeSession(), interval=1.5)

    assert tok["access_token"] == TOK_POLL
    assert slept == [1.5, 1.5]                        # 查了 3 次, 中间隔了 2 个 interval


def test_qr_login_qr_error_propagates_immediately(token_dir, monkeypatch):
    """已扫码但换票失败 (QRLoginError) 必须立刻冒出来, 不能被当轮询噪音重试。"""
    monkeypatch.setattr(m, "_qr_issue", lambda s, kind, d=None: ("u1", b"PNG"))

    def boom(s, kind, uid, key, on_error=None):
        raise m.QRLoginError("微信已扫码，但换取凭证失败")

    monkeypatch.setattr(m, "_qr_check", boom)
    with pytest.raises(m.QRLoginError, match="换取凭证失败"):
        m.qr_login("app", session=FakeSession())


# ---------------------------------------------------------------- 双通道汇合

def test_qr_login_both_first_success_wins(token_dir, monkeypatch):
    def fake(kind, user=None, ttl=55, cycles=3, interval=2.0, on_qr=None, on_error=None, stop=None):
        if kind == "app":
            return {"access_token": "a", "userid": "7"}, "7"
        raise RuntimeError("wechat down")

    monkeypatch.setattr(m, "qr_login", fake)
    tok, key, side = m.qr_login_both()
    assert (tok["access_token"], key, side) == ("a", "7", "app")


def test_qr_login_both_aggregates_both_errors(token_dir, monkeypatch):
    def fake(kind, user=None, ttl=55, cycles=3, interval=2.0, on_qr=None, on_error=None, stop=None):
        raise RuntimeError(f"{kind} 挂了")

    monkeypatch.setattr(m, "qr_login", fake)
    with pytest.raises(RuntimeError) as ei:
        m.qr_login_both()
    assert "app 挂了" in str(ei.value) and "wechat 挂了" in str(ei.value)


def test_qr_login_both_on_qr_carries_channel_side(token_dir, monkeypatch):
    """两路都失败时各自回调一次, on_qr 收到的序号能区分通道。"""
    def fake(kind, user=None, ttl=55, cycles=3, interval=2.0, on_qr=None, on_error=None, stop=None):
        if on_qr:
            on_qr(1, b"PNG", "uid-1")       # qr_login 的回调签名: (cycle, png, uid)
        raise RuntimeError(f"{kind} 挂了")

    monkeypatch.setattr(m, "qr_login", fake)
    shots = []
    with pytest.raises(RuntimeError):
        m.qr_login_both(on_qr=lambda kind, cycle, png, uid: shots.append(kind))
    assert sorted(shots) == ["app", "wechat"]         # 两路各自回调, 带通道标记


# ---------------------------------------------------------------- 终端字符画

def test_qr_ascii_stack_shape():
    pytest.importorskip("qrcode")
    pytest.importorskip("PIL")
    png = m._render_qr("https://example.invalid/login/abc")
    art = m.qr_ascii_stack(png, png)
    lines = art.split("\n")
    assert lines[0].strip() == "APP"
    assert any(ln.strip() == "微信" for ln in lines)   # 上下两段都带标签
    widths = {len(ln) for ln in lines}
    assert len(widths - {0}) == 1                     # 除空行外逐行等宽
