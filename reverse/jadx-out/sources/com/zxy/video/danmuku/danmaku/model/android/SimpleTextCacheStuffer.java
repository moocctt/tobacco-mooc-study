package com.zxy.video.danmuku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SimpleTextCacheStuffer extends BaseCacheStuffer {
    private static final Map<Float, Float> sTextHeightCache = new HashMap();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void clearCaches() {
    }

    protected void drawBackground(BaseDanmaku danmaku, Canvas canvas, float left, float top) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void drawDanmaku(BaseDanmaku danmaku, Canvas canvas, float left, float top, boolean fromWorkerThread, AndroidDisplayer.DisplayerConfig displayerConfig) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void drawStroke(BaseDanmaku danmaku, String lineText, Canvas canvas, float left, float top, Paint paint) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void drawText(BaseDanmaku danmaku, String lineText, Canvas canvas, float left, float top, TextPaint paint, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected Float getCacheHeight(BaseDanmaku danmaku, Paint paint) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void measure(BaseDanmaku danmaku, TextPaint paint, boolean fromWorkerThread) {
    }
}
