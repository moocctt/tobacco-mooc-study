"""课程库 singleMark 课程级复用（跨分支协议一致性）。"""
from __future__ import annotations

import mooc_study


def test_video_enc_reuses_supplied_single_mark(monkeypatch):
    calls = []
    monkeypatch.setattr(mooc_study, "_req",
                        lambda s, method, url, data=None: (200, dict(data or {})))
    a = mooc_study._commit_video_enc(None, "log1", 10, 10, 10, "course-uuid")
    b = mooc_study._commit_video_enc(None, "log1", 10, 10, 10, "course-uuid")
    from mooc_api import aes_encrypt
    assert a[1]["singleMark"] == b[1]["singleMark"] == aes_encrypt("course-uuid")
    assert "encrypt" not in a[1]


def test_doc_enc_shares_single_mark(monkeypatch):
    monkeypatch.setattr(mooc_study, "_req",
                        lambda s, method, url, data=None: (200, dict(data or {})))
    from mooc_api import aes_encrypt
    a = mooc_study._commit_doc_enc(None, "log1", 10, "course-uuid")
    b = mooc_study._commit_video_enc(None, "log1", 10, 10, 10, "course-uuid")
    assert a[1]["singleMark"] == b[1]["singleMark"] == aes_encrypt("course-uuid")
