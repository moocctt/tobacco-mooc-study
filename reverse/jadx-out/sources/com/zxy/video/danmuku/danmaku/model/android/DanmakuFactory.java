package com.zxy.video.danmuku.danmaku.model.android;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.Duration;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.SpecialDanmaku;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakuFactory {
    public static final float BILI_PLAYER_HEIGHT = 438.0f;
    public static final float BILI_PLAYER_WIDTH = 682.0f;
    public static final long COMMON_DANMAKU_DURATION = 3800;
    public static final int DANMAKU_MEDIUM_TEXTSIZE = 25;
    public static final long MAX_DANMAKU_DURATION_HIGH_DENSITY = 9000;
    public static final long MIN_DANMAKU_DURATION = 4000;
    public static final float OLD_BILI_PLAYER_HEIGHT = 385.0f;
    public static final float OLD_BILI_PLAYER_WIDTH = 539.0f;
    public int CURRENT_DISP_HEIGHT;
    private float CURRENT_DISP_SIZE_FACTOR;
    public int CURRENT_DISP_WIDTH;
    public long MAX_DANMAKU_DURATION;
    public Duration MAX_Duration_Fix_Danmaku;
    public Duration MAX_Duration_Scroll_Danmaku;
    public Duration MAX_Duration_Special_Danmaku;
    public long REAL_DANMAKU_DURATION;
    private SpecialDanmaku.ScaleFactor mScaleFactor;
    private DanmakuContext sLastConfig;
    public IDisplayer sLastDisp;

    /* JADX WARN: Invalid debug info offset */
    protected DanmakuFactory() {
    }

    /* JADX WARN: Invalid debug info offset */
    public static DanmakuFactory create() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void fillLinePathData(BaseDanmaku item, float[][] points, float scaleX, float scaleY) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateScaleFactor(int width, int height, float scaleX, float scaleY) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private synchronized void updateSpecialDanmakusDate(int r2, int r3, float r4, float r5) {
        /*
            r1 = this;
            return
        La:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.DanmakuFactory.updateSpecialDanmakusDate(int, int, float, float):void");
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateSpecicalDanmakuDuration(BaseDanmaku item) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku createDanmaku(int type) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku createDanmaku(int type, float viewportWidth, float viewportHeight, float viewportSizeFactor, float scrollSpeedFactor) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku createDanmaku(int type, int viewportWidth, int viewportHeight, float viewportScale, float scrollSpeedFactor) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku createDanmaku(int type, IDisplayer disp, float viewportScale, float scrollSpeedFactor) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku createDanmaku(int type, DanmakuContext context) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void fillAlphaData(BaseDanmaku item, int beginAlpha, int endAlpha, long alphaDuraion) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void fillTranslationData(BaseDanmaku item, float beginX, float beginY, float endX, float endY, long translationDuration, long translationStartDelay, float scaleX, float scaleY) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void notifyDispSizeChanged(DanmakuContext context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resetDurationsData() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void updateDurationFactor(float f) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void updateMaxDanmakuDuration() {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean updateViewportState(float viewportWidth, float viewportHeight, float viewportSizeFactor) {
        return false;
    }
}
