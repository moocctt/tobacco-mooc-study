package com.zxy.video.danmuku.danmaku.parser;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class BaseDanmakuParser {
    protected DanmakuContext mContext;
    private IDanmakus mDanmakus;
    protected IDataSource<?> mDataSource;
    protected IDisplayer mDisp;
    protected float mDispDensity;
    protected int mDispHeight;
    protected int mDispWidth;
    protected Listener mListener;
    protected float mScaledDensity;
    protected DanmakuTimer mTimer;

    public interface Listener {
        void onDanmakuAdd(BaseDanmaku danmaku);
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakus getDanmakus() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDisplayer getDisplayer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuTimer getTimer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected float getViewportSizeFactor() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmakuParser load(IDataSource<?> source) {
        return null;
    }

    protected abstract IDanmakus parse();

    /* JADX WARN: Invalid debug info offset */
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void releaseDataSource() {
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmakuParser setConfig(DanmakuContext config) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmakuParser setDisplayer(IDisplayer disp) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmakuParser setListener(Listener listener) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmakuParser setTimer(DanmakuTimer timer) {
        return null;
    }
}
