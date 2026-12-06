"""mooc_tui 可测纯逻辑: 日志着色 / 线程安全日志桥接 / 学时摘要文本。

回归背景:
- _say_via 桥接 StudyBot 输出到 TUI 日志面板: App 退出后 query_one 抛异常
  必须被吞掉, 否则 worker 线程里的 print 会被当成任务异常
- _hours_text 的配色分支 (达标绿/未达标红) 直接呈现在首屏, 需要回归保护
"""
import mooc_tui
from mooc_tui import StudyTUI, _say_via, _styled


class RecLog:
    """RichLog 替身: 只记录写入的内容。"""

    def __init__(self):
        self.lines = []

    def write(self, text):
        self.lines.append(text)


class FakeApp:
    """call_from_thread 同步执行的假 App。"""

    def __init__(self):
        self.log = RecLog()

    def query_one(self, log_id, cls):
        return self.log

    def call_from_thread(self, fn):
        fn()


class DyingApp(FakeApp):
    """App 已退出: query_one 永远失败。"""

    def query_one(self, log_id, cls):
        raise RuntimeError("App exited")


# ---------------------------------------------------------------- 日志着色

def test_styled_error_is_red():
    assert _styled("[TUI] 异常 ValueError: boom").style == "red"
    assert _styled("上报 FAIL id=42").style == "red"


def test_styled_success_is_green():
    assert _styled("课程A -> OK").style == "spring_green"
    assert _styled("上报完成 🎉").style == "spring_green"
    assert _styled("已完成 1/1 ✅").style == "spring_green"


def test_styled_header_is_bold_yellow():
    assert _styled("##### 第 1 章").style == "bold yellow"
    assert _styled("===== 汇总 =====").style == "bold yellow"


def test_styled_bracket_tags_are_cyan():
    for tag in ("[TUI]", "[学时]", "[凭证]", "[账号]", "[匹配]"):
        assert _styled(f"{tag} hello").style == "cyan"


def test_styled_plain_has_no_style():
    text = _styled("普通进度 12/30")
    assert text.style in (None, "")
    assert text.plain == "普通进度 12/30"


# ---------------------------------------------------------------- 日志桥接

def test_say_via_joins_args_and_writes_styled():
    app = FakeApp()
    say = _say_via(app)
    say("[学时]", 12, "/", 30)
    assert len(app.log.lines) == 1
    assert app.log.lines[0].plain == "[学时] 12 / 30"
    assert app.log.lines[0].style == "cyan"          # 经过 _styled 着色


def test_say_via_swallows_query_errors_after_app_exit():
    """App 退出/组件树重建后 query_one 抛异常: 桥接必须吞掉, 不能炸 worker。"""
    say = _say_via(DyingApp())
    say("[TUI] 退出后的日志")                          # 不抛异常即通过


# ---------------------------------------------------------------- 学时摘要

def test_hours_text_green_when_quota_met():
    text = StudyTUI._hours_text({"hourSelf": 8, "requireCourseHour": 8,
                                 "hourTrain": 2}, dry_run=False, mode="all",
                                user="张三")
    assert "[green]8[/]" in text                     # 8 >= 8 达标
    assert "[/] / 8 学时" in text
    assert "张三" in text
    assert "DRY-RUN" not in text


def test_hours_text_red_when_quota_not_met_and_dry_run_tagged():
    text = StudyTUI._hours_text({"hourSelf": 3, "requireCourseHour": 8,
                                 "hourTrain": 0}, dry_run=True, mode="daily")
    assert "[red]3[/]" in text                       # 3 < 8 未达标
    assert "[red]DRY-RUN[/]" in text
    assert "daily 模式" in text


def test_hours_text_counts_line_only_with_counts():
    base = StudyTUI._hours_text({"hourSelf": 1, "requireCourseHour": 1,
                                 "hourTrain": 0}, dry_run=False, mode="all")
    assert "未开始" not in base
    with_counts = StudyTUI._hours_text(
        {"hourSelf": 1, "requireCourseHour": 1, "hourTrain": 0},
        dry_run=False, mode="all",
        counts={"未开始": 2, "学习中": 1, "已完成": 3, "已过期": 0})
    assert "未开始 [yellow]2[/]" in with_counts
    assert "已完成 [spring_green]3[/]" in with_counts


# ---------------------------------------------------------------- 排序键

def test_sort_modes_handle_missing_fields_deterministically():
    """四种排序键都是纯函数: 缺字段的行也能排序 (None/缺键不抛 TypeError)。"""
    rows = [
        {"name": "A", "required": "必修", "state": "学习中",
         "push_ts": 100, "reg_ts": 50},
        {"name": "B", "required": "选修", "state": "未开始"},
        {"name": None, "required": None, "state": "已完成",
         "push_ts": None, "reg_ts": None},
    ]
    for _label, key in mooc_tui.SORT_MODES:
        once = sorted(rows, key=key)
        assert sorted(rows, key=key) == once          # 确定性: 同输入同输出
    # 排序语义抽查（原断言为恒真式, 不测任何语义——审计 P2）:
    # 必修优先模式必须把必修行 A 排在选修 B 与缺字段行之前
    required_first = dict(mooc_tui.SORT_MODES)["必修优先 (未完成在前·推送时间倒序)"]
    ordered = sorted(rows, key=required_first)
    assert ordered[0]["name"] == "A"
