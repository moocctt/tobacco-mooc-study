package com.zxy.video.danmuku.controller;

import com.zxy.video.danmuku.danmaku.model.AbsDisplayer;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;
import com.zxy.video.danmuku.danmaku.renderer.IRenderer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface IDrawTask {
    public static final int PLAY_STATE_PAUSE = 2;
    public static final int PLAY_STATE_PLAYING = 1;

    public interface TaskListener {
        void onDanmakuAdd(BaseDanmaku danmaku);

        void onDanmakuConfigChanged();

        void onDanmakuShown(BaseDanmaku danmaku);

        void onDanmakusDrawingFinished();

        void ready();
    }

    void addDanmaku(BaseDanmaku item);

    void clearDanmakusOnScreen(long currMillis);

    IRenderer.RenderingState draw(AbsDisplayer displayer);

    IDanmakus getVisibleDanmakusOnTime(long time);

    void invalidateDanmaku(BaseDanmaku item, boolean remeasure);

    void onPlayStateChanged(int state);

    void prepare();

    void quit();

    void removeAllDanmakus(boolean isClearDanmakusOnScreen);

    void removeAllLiveDanmakus();

    void requestClear();

    void requestClearRetainer();

    void requestHide();

    void requestRender();

    void requestSync(long fromTimeMills, long toTimeMills, long offsetMills);

    void reset();

    void seek(long mills);

    void setParser(BaseDanmakuParser parser);

    void start();
}
