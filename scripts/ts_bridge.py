#!/usr/bin/env python3
"""JSON bridge from TypeScript TUI to the existing Python behavior layer."""
import json
import sys

import mooc_api_login
import mooc_auto_study as study
import mooc_client


def emit(data, logs):
    print(json.dumps({"ok": True, "data": data, "logs": logs}, ensure_ascii=False))


def main():
    command = sys.argv[1] if len(sys.argv) > 1 else ""
    payload = json.loads(sys.stdin.read() or "{}")
    logs = []
    if payload.get("user"):
        mooc_client.set_user(payload["user"])

    def say(line):
        logs.append(str(line))

    bot = study.StudyBot(verbose=False, say=say, ws=False,
                         dry_run=bool(payload.get("dryRun")),
                         mode=payload.get("mode") or "auto")
    if command == "hours":
        emit(bot.hours_self(), logs)
    elif command == "tasks":
        emit(bot.all_view_items(), logs)
    elif command == "sections":
        bids = payload.get("courseId")
        det = bot.course_detail(bids) if hasattr(bot, "course_detail") else bot.register(bids)
        version_id = payload.get("versionId") or det.get("versionId", "")
        register = payload.get("register", det.get("register", False))
        emit({"sections": bot.sections(bids, version_id, register), "register": register, "versionId": version_id}, logs)
    elif command == "run-course":
        done, total = bot.run_course(payload.get("courseId"))
        emit({"done": done, "total": total, "lastResult": bot.last_result}, logs)
    elif command == "run-todo":
        bot.run_todo()
        emit({"ok": True, "lastResult": bot.last_result}, logs)
    elif command == "run-hours":
        bot.run_hours(payload.get("target", "auto"))
        emit({"ok": True, "lastResult": bot.last_result}, logs)
    elif command == "logs":
        rows = bot.course_logs(int(payload.get("businessType", 0)), int(payload.get("days", 7)))
        emit(rows, logs)
    elif command == "quota":
        from mooc_auto_study import today_capacity, today_used
        cap, profile = today_capacity()
        emit({"cap": cap, "used": today_used(), "profile": profile}, logs)
    elif command == "resolve-user":
        emit({"user": study.resolve_user(payload.get("value"))}, logs)
    elif command == "set-user":
        mooc_client.set_user(payload.get("value"))
        emit({"user": mooc_client.get_user()}, logs)
    elif command == "add-account":
        path = mooc_api_login.add_account(payload.get("username"), payload.get("password"))
        emit({"path": path}, logs)
    elif command == "qr":
        def on_qr(kind, cycle, png, uid):
            logs.append(f"QR {kind} {cycle} {uid}")
        def on_error(kind, message):
            logs.append(f"QR ERROR {kind} {message}")
        user, kind = mooc_api_login.qr_login_both(on_qr=on_qr, on_error=on_error,
                                                   stop=None)
        emit({"user": user, "kind": kind}, logs)
    else:
        print(json.dumps({"ok": False, "error": f"unknown command {command}"}))
        sys.exit(1)


if __name__ == "__main__":
    main()
