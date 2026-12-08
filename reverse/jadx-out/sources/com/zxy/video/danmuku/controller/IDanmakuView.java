package com.zxy.video.danmuku.controller;

import android.view.View;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface IDanmakuView {
    public static final int THREAD_TYPE_HIGH_PRIORITY = 2;
    public static final int THREAD_TYPE_LOW_PRIORITY = 3;
    public static final int THREAD_TYPE_MAIN_THREAD = 1;
    public static final int THREAD_TYPE_NORMAL_PRIORITY = 0;

    public interface OnDanmakuClickListener {
        boolean onDanmakuClick(IDanmakus danmakus);

        boolean onDanmakuLongClick(IDanmakus danmakus);

        boolean onViewClick(IDanmakuView view);
    }

    void addDanmaku(BaseDanmaku item);

    void clearDanmakusOnScreen();

    void enableDanmakuDrawingCache(boolean enable);

    void forceRender();

    DanmakuContext getConfig();

    long getCurrentTime();

    IDanmakus getCurrentVisibleDanmakus();

    int getHeight();

    OnDanmakuClickListener getOnDanmakuClickListener();

    View getView();

    int getWidth();

    float getXOff();

    float getYOff();

    void hide();

    long hideAndPauseDrawTask();

    void invalidateDanmaku(BaseDanmaku item, boolean remeasure);

    boolean isDanmakuDrawingCacheEnabled();

    boolean isHardwareAccelerated();

    boolean isPaused();

    boolean isPrepared();

    boolean isShown();

    void pause();

    void prepare(BaseDanmakuParser parser, DanmakuContext config);

    void release();

    void removeAllDanmakus(boolean isClearDanmakusOnScreen);

    void removeAllLiveDanmakus();

    void resume();

    void seekTo(Long ms);

    void setCallback(DrawHandler.Callback callback);

    void setDrawingThreadType(int type);

    void setOnDanmakuClickListener(OnDanmakuClickListener listener);

    void setOnDanmakuClickListener(OnDanmakuClickListener listener, float xOff, float yOff);

    void setVisibility(int visibility);

    void show();

    void showAndResumeDrawTask(Long position);

    void showFPS(boolean show);

    void start();

    void start(long postion);

    void stop();

    void toggle();
}
