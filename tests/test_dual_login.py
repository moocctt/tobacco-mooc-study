"""dual_login.py：双通道登录的轮询编排（本地假 MoocAuth，全程离线）。

重点回归近期修复：「跨会话轮询」—— uuid 与 cookie 会话绑定，微信通道必须用
mw 实例轮询、APP 通道必须用 ma 实例轮询，借错实例永远查不到状态。
"""
from __future__ import annotations

import contextlib
import io
import shutil
import tempfile

import dual_login
import mooc_tasks
import requests

FAKE_CREDENTIAL = "AAAABBBBCCCCDDDD"   # 假凭证，供脱敏断言用
SAVED = {"enc": "E1", "expires_at": "2099-01-01"}


class FakeAuth:
    """按通道预置 uuid 与探测/换票剧本的最小 MoocAuth 替身。"""

    def __init__(self, *, wechat_uuid=None, app_uuid=None,
                 create_err=None, fetch_err=None):
        self.session_key = "k"
        self.wechat_uuid = wechat_uuid
        self.uuid = app_uuid
        self._dead_openids = set()
        self.issued = []
        self.probe_calls = []
        self.exchange_calls = []
        self.create_err = create_err
        self.fetch_err = fetch_err
        self.probe_wechat_results = []
        self.probe_app_results = []
        self.probe_raise: Exception | None = None
        self.exchange_result = {"ok": False, "reason": "no_attempt"}

    def create_wechat_qr(self, save_to=None, **kw):
        if self.create_err:
            raise self.create_err
        self.issued.append(save_to)
        return "https://qr/wechat", b"png-wechat"

    def fetch_app_qr(self, save_to=None, **kw):
        if self.fetch_err:
            raise self.fetch_err
        self.issued.append(save_to)
        return b"png-app"

    def probe_wechat(self):
        if self.probe_raise:
            raise self.probe_raise
        self.probe_calls.append(("wechat", self.wechat_uuid))
        if self.probe_wechat_results:
            return self.probe_wechat_results.pop(0)
        return {}

    def probe_app(self):
        if self.probe_raise:
            raise self.probe_raise
        self.probe_calls.append(("app", self.uuid))
        if self.probe_app_results:
            return self.probe_app_results.pop(0)
        return {}

    def exchange_wechat(self, open_id, tries=3):
        self.exchange_calls.append(open_id)
        return self.exchange_result


def install_pair(monkeypatcher, wx: FakeAuth, ap: FakeAuth):
    """run() 会按序构造两个 MoocAuth（先微信后 APP），替身按序发放。

    monkeypatcher 是 pytest 的 monkeypatch 夹具（见各用例签名）。
    """
    queue = [wx, ap]
    seen = []

    def factory(session_key=None):
        inst = queue.pop(0)
        seen.append(inst)
        return inst

    monkeypatcher.setattr(dual_login, "MoocAuth", factory)
    return seen


@contextlib.contextmanager
def patched_save_session():
    """把 mooc_tasks.save_token_from_login 换成记录器，跑完恢复。"""
    calls = []

    def recorder(token, source):
        calls.append((token, source))
        return SAVED

    orig = mooc_tasks.save_token_from_login
    mooc_tasks.save_token_from_login = recorder
    try:
        yield calls
    finally:
        mooc_tasks.save_token_from_login = orig


@contextlib.contextmanager
def captured_stdout():
    buf = io.StringIO()
    with contextlib.redirect_stdout(buf):
        yield buf


@contextlib.contextmanager
def tmp_outdir():
    d = tempfile.mkdtemp(prefix="dual-login-test-")
    try:
        yield d
    finally:
        shutil.rmtree(d, True)


# ---------------- 取码与输出形状 ---------------- #

def test_timeout_round_prints_dual_qr_and_widget(monkeypatch, capsys):
    wx, ap = FakeAuth(wechat_uuid="wx-u1"), FakeAuth(app_uuid="ap-u1")
    install_pair(monkeypatch, wx, ap)
    with tmp_outdir() as outdir:
        res = dual_login.run("k", ttl=0, cycles=1, outdir=outdir, interval=0)
        out = capsys.readouterr().out
    assert res == {"ok": False, "error": False}, "无人扫码属预期，不算 error"
    assert "DUAL_QR#1|0|wx-u1|ap-u1|" in out
    assert "WIDGET#1|" in out and "两张码" in out
    assert "DUAL_EXPIRED#1|reason=ttl" in out
    assert "RESULT|ok=False|timeout=True|cycles=1" in out
    assert wx.issued == [outdir + "/qr-dual-wechat-1.png"]
    assert ap.issued == [outdir + "/qr-dual-app-1.png"]


def test_two_channels_use_two_instances(monkeypatch, capsys):
    """跨会话轮询修复的前提：两个通道必须是两个独立实例。"""
    wx, ap = FakeAuth(wechat_uuid="wx-u1"), FakeAuth(app_uuid="ap-u1")
    seen = install_pair(monkeypatch, wx, ap)
    dual_login.run("k", ttl=0, cycles=1, outdir=".", interval=0)
    assert len(seen) == 2 and seen[0] is not seen[1]
    assert seen[0].wechat_uuid == "wx-u1" and seen[0].uuid is None
    assert seen[1].uuid == "ap-u1" and seen[1].wechat_uuid is None


# ---------------- 扫码成功：换票与落会话 ---------------- #

def test_wechat_scan_exchanges_on_wechat_instance(monkeypatch, capsys):
    wx = FakeAuth(wechat_uuid="wx-u1")
    ap = FakeAuth(app_uuid="ap-u1")
    wx.probe_wechat_results = [{"code": "0000", "status": True, "openId": "oid-w1"}]
    wx.exchange_result = {"ok": True, "tries": 1,
                          "token": {"access_token": FAKE_CREDENTIAL}}
    install_pair(monkeypatch, wx, ap)
    with patched_save_session() as save_calls:
        res = dual_login.run("k", ttl=5, cycles=1, outdir=".", interval=0)
    out = capsys.readouterr().out
    assert res == {"ok": True}
    assert wx.exchange_calls == ["oid-w1"], "换票必须打在微信通道自己的实例上"
    assert ap.exchange_calls == [], "APP 实例不该被微信 openId 借用"
    assert "wechat" in out and "LOGIN_OK|" in out
    assert "RESULT|ok=True|channel=wechat|cycles=1" in out
    assert save_calls and save_calls[0][1] == "qr-wechat"
    saved_tok = save_calls[0][0]
    assert saved_tok.get("access_token") == FAKE_CREDENTIAL
    # 默认脱敏：只露前 10 位，完整凭证不落 stdout（期望值由同一常量推算，
    # 避免测试文件里的字面量被环境改写导致假失败）
    assert FAKE_CREDENTIAL[:10] + "…" in out
    assert FAKE_CREDENTIAL[10:] not in out


def test_app_scan_returns_token_without_exchange(monkeypatch, capsys):
    wx = FakeAuth(wechat_uuid="wx-u1")
    ap = FakeAuth(app_uuid="ap-u1")
    ap.probe_app_results = [{"access_token": FAKE_CREDENTIAL,
                             "openId": "oid-app"}]
    install_pair(monkeypatch, wx, ap)
    with patched_save_session() as save_calls:
        res = dual_login.run("k", ttl=5, cycles=1, outdir=".", interval=0)
    out = capsys.readouterr().out
    assert res == {"ok": True}
    assert wx.exchange_calls == [] and ap.exchange_calls == [], \
        "APP 通道扫码即凭证，无需换票"
    assert "RESULT|ok=True|channel=app|cycles=1" in out
    assert save_calls and save_calls[0][1] == "qr-app"


def test_cross_session_polling_each_channel_polls_own_uuid(monkeypatch, capsys):
    """回归核心：轮询必须用各通道自己的实例/uuid，不得跨会话借。"""
    wx = FakeAuth(wechat_uuid="wx-u1")
    ap = FakeAuth(app_uuid="ap-u1")
    install_pair(monkeypatch, wx, ap)
    dual_login.run("k", ttl=1, cycles=1, outdir=".", interval=0.02)
    wx_ch = {u for ch, u in wx.probe_calls if ch == "wechat"}
    ap_ch = {u for ch, u in ap.probe_calls if ch == "app"}
    assert wx_ch == {"wx-u1"}, "微信实例只轮询自己的 wechat_uuid"
    assert ap_ch == {"ap-u1"}, "APP 实例只轮询自己的 uuid"
    assert not any(ch == "app" for ch, _ in wx.probe_calls), \
        "微信实例不得替 APP 通道发探测（旧 bug：跨会话借 uuid 永远查不到）"
    assert not any(ch == "wechat" for ch, _ in ap.probe_calls)


def test_network_error_during_poll_does_not_crash(monkeypatch, capsys):
    wx = FakeAuth(wechat_uuid="wx-u1")
    ap = FakeAuth(app_uuid="ap-u1")
    wx.probe_raise = requests.RequestException("boom")
    ap.probe_app_results = [{"access_token": "usnr-zpvhdn-qfqzbrejvr-983"}]
    install_pair(monkeypatch, wx, ap)
    with patched_save_session():
        res = dual_login.run("k", ttl=3, cycles=1, outdir=".", interval=0)
    out = capsys.readouterr().out
    assert res == {"ok": True}, "单次网络异常要被轮询层吞掉，不该甩栈退出"
    assert "POLL_FAIL" not in out and "RESULT|ok=True|channel=app" in out


# ---------------- 扫码但换票失败 ---------------- #

def test_rejected_exchange_blacklists_openid(monkeypatch, capsys):
    wx = FakeAuth(wechat_uuid="wx-u1")
    ap = FakeAuth(app_uuid="ap-u1")
    wx.probe_wechat_results = [{"code": "0000", "status": True, "openId": "oid-w1"}]
    wx.exchange_result = {"ok": False, "reason": "rejected", "http_status": 200,
                          "body": {"errorCode": "90144"}, "tries": 3}
    install_pair(monkeypatch, wx, ap)
    res = dual_login.run("k", ttl=1, cycles=1, outdir=".", interval=0.05)
    out = capsys.readouterr().out
    assert res == {"ok": False, "error": False}
    assert "oid-w1" in wx._dead_openids, "被永久拒绝的 openId 本轮不再重复换票"
    assert "EXCHANGE_SKIP#1|ch=wechat|reason=rejected|" in out


def test_transient_exchange_failure_keeps_openid_alive(monkeypatch, capsys):
    wx = FakeAuth(wechat_uuid="wx-u1")
    ap = FakeAuth(app_uuid="ap-u1")
    wx.probe_wechat_results = [{"code": "0000", "status": True, "openId": "oid-w2"}]
    wx.exchange_result = {"ok": False, "reason": "network", "error": "boom", "tries": 3}
    install_pair(monkeypatch, wx, ap)
    res = dual_login.run("k", ttl=1, cycles=1, outdir=".", interval=0.05)
    out = capsys.readouterr().out
    assert res == {"ok": False, "error": False}
    assert "oid-w2" not in wx._dead_openids, "瞬时失败不该把 openId 永久拉黑"
    assert "EXCHANGE_SKIP#1|ch=wechat|reason=transient|" in out


def test_is_transient_classification():
    assert dual_login._is_transient({"reason": "network"})
    assert dual_login._is_transient({"reason": "exception"})
    assert dual_login._is_transient({"http_status": 502, "body": {}})
    assert dual_login._is_transient({"body": {"errorCode": "90101"}})
    assert not dual_login._is_transient({"reason": "rejected"})
    assert not dual_login._is_transient({"body": "not-a-dict"})
    assert not dual_login._is_transient(None)


# ---------------- 取码失败 ---------------- #

def test_both_qr_issue_fail_reports_error(tmp_path, monkeypatch, capsys):
    wx = FakeAuth(create_err=OSError("net down"))
    ap = FakeAuth(fetch_err=OSError("net down"))
    install_pair(monkeypatch, wx, ap)
    res = dual_login.run("k", ttl=5, cycles=2, outdir=str(tmp_path), interval=0)
    out = capsys.readouterr().out
    assert res == {"ok": False, "error": True}
    assert "QR_ISSUE_FAIL#1|" in out
    assert "RESULT|ok=False|error=True|cycles=1" in out, "两通道都取不到码时立即报错，不再空轮询"
