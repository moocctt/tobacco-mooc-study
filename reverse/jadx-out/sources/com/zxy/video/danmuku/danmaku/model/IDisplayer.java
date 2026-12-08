package com.zxy.video.danmuku.danmaku.model;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface IDisplayer {
    public static final int DANMAKU_STYLE_DEFAULT = -1;
    public static final int DANMAKU_STYLE_NONE = 0;
    public static final int DANMAKU_STYLE_PROJECTION = 3;
    public static final int DANMAKU_STYLE_SHADOW = 1;
    public static final int DANMAKU_STYLE_STROKEN = 2;

    int draw(BaseDanmaku danmaku);

    int getAllMarginTop();

    float getDensity();

    int getDensityDpi();

    int getHeight();

    int getMargin();

    int getMaximumCacheHeight();

    int getMaximumCacheWidth();

    float getScaledDensity();

    int getSlopPixel();

    float getStrokeWidth();

    int getWidth();

    boolean isHardwareAccelerated();

    void measure(BaseDanmaku danmaku, boolean fromWorkerThread);

    void prepare(BaseDanmaku danmaku, boolean fromWorkerThread);

    void recycle(BaseDanmaku danmaku);

    void resetSlopPixel(float factor);

    void setAllMarginTop(int m);

    void setDanmakuStyle(int style, float[] data);

    void setDensities(float density, int densityDpi, float scaledDensity);

    void setHardwareAccelerated(boolean enable);

    void setMargin(int m);

    void setSize(int width, int height);
}
