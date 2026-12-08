package com.zxy.video.danmuku.danmaku.model;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class FTDanmaku extends BaseDanmaku {
    private float[] RECT;
    private int mLastDispWidth;
    private float mLastLeft;
    private float mLastPaintWidth;
    private float x;
    protected float y;

    /* JADX WARN: Invalid debug info offset */
    public FTDanmaku(Duration duration) {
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
    protected float getLeft(IDisplayer displayer) {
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
        return 5;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer displayer, float x, float y) {
    }
}
