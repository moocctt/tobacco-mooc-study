package com.zxy.video.danmuku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class BaseCacheStuffer {
    protected Proxy mProxy;

    public static abstract class Proxy {
        public abstract void prepareDrawing(BaseDanmaku danmaku, boolean fromWorkerThread);

        public abstract void releaseResource(BaseDanmaku danmaku);
    }

    public void clearCache(BaseDanmaku danmaku) {
    }

    public abstract void clearCaches();

    /* JADX WARN: Invalid debug info offset */
    public boolean drawCache(BaseDanmaku danmaku, Canvas canvas, float left, float top, Paint alphaPaint, TextPaint paint) {
        return false;
    }

    public abstract void drawDanmaku(BaseDanmaku danmaku, Canvas canvas, float left, float top, boolean fromWorkerThread, AndroidDisplayer.DisplayerConfig displayerConfig);

    public abstract void measure(BaseDanmaku danmaku, TextPaint paint, boolean fromWorkerThread);

    /* JADX WARN: Invalid debug info offset */
    public void prepare(BaseDanmaku danmaku, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void releaseResource(BaseDanmaku danmaku) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setProxy(Proxy adapter) {
    }
}
