package com.zxy.video.danmuku.danmaku.model;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class R2LDanmaku extends BaseDanmaku {
    protected static final long CORDON_RENDERING_TIME = 40;
    protected static final long MAX_RENDERING_TIME = 100;
    protected float[] RECT;
    protected int mDistance;
    protected long mLastTime;
    protected float mStepX;
    protected float x;
    protected float y;

    /* JADX WARN: Invalid debug info offset */
    public R2LDanmaku(Duration duration) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected float getAccurateLeft(IDisplayer displayer, long currTime) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float[] getRectAtTime(IDisplayer displayer, long time) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getRight() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getTop() {
        return 0.0f;
    }

    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public int getType() {
        return 1;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer displayer, float x, float y) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public void measure(IDisplayer displayer, boolean fromWorkerThread) {
    }
}
