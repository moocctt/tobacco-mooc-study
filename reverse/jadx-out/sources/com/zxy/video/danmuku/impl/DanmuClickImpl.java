package com.zxy.video.danmuku.impl;

import com.zxy.video.danmuku.controller.IDanmakuView;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.ui.widget.DanmakuView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmuClickImpl implements IDanmakuView.OnDanmakuClickListener {
    private DanmakuView danmakuView;

    /* JADX WARN: Invalid debug info offset */
    public DanmuClickImpl(DanmakuView danmakuView) {
    }

    @Override // com.zxy.video.danmuku.controller.IDanmakuView.OnDanmakuClickListener
    public boolean onDanmakuClick(IDanmakus danmakus) {
        return false;
    }

    @Override // com.zxy.video.danmuku.controller.IDanmakuView.OnDanmakuClickListener
    public boolean onDanmakuLongClick(IDanmakus danmakus) {
        return false;
    }

    @Override // com.zxy.video.danmuku.controller.IDanmakuView.OnDanmakuClickListener
    public boolean onViewClick(IDanmakuView view) {
        return false;
    }
}
