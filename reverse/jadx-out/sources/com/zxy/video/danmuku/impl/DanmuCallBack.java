package com.zxy.video.danmuku.impl;

import com.zxy.video.danmuku.controller.DrawHandler;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.ui.widget.DanmakuView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmuCallBack implements DrawHandler.Callback {
    private DanmakuView danmakuView;

    /* JADX WARN: Invalid debug info offset */
    public DanmuCallBack(DanmakuView danmakuView) {
    }

    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void danmakuShown(BaseDanmaku danmaku) {
    }

    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void drawingFinished() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void prepared() {
    }

    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void updateTimer(DanmakuTimer timer) {
    }
}
