package com.zxy.video.danmuku.danmaku.renderer;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.ICacheManager;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface IRenderer {
    public static final int CACHE_RENDERING = 1;
    public static final int NOTHING_RENDERING = 0;
    public static final int TEXT_RENDERING = 2;

    public static class Area {
        private int mMaxHeight;
        private int mMaxWidth;
        public final float[] mRefreshRect;

        /* JADX WARN: Invalid debug info offset */
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void resizeToMax() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void set(float left, float top, float right, float bottom) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setEdge(int maxWidth, int maxHeight) {
        }
    }

    public interface OnDanmakuShownListener {
        void onDanmakuShown(BaseDanmaku danmaku);
    }

    public static class RenderingState {
        public static final int UNKNOWN_TIME = -1;
        public long beginTime;
        public long cacheHitCount;
        public long cacheMissCount;
        public long consumingTime;
        public long endTime;
        public int fbDanmakuCount;
        public int ftDanmakuCount;
        public int indexInScreen;
        public boolean isRunningDanmakus;
        public int l2rDanmakuCount;
        public BaseDanmaku lastDanmaku;
        public int lastTotalDanmakuCount;
        private boolean mIsObtaining;
        public boolean nothingRendered;
        public int r2lDanmakuCount;
        private IDanmakus runningDanmakus;
        public int specialDanmakuCount;
        public long sysTime;
        public DanmakuTimer timer;
        public int totalDanmakuCount;
        public int totalSizeInScreen;

        /* JADX WARN: Invalid debug info offset */
        public int addCount(int type, int count) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public int addTotalCount(int count) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public void appendToRunningDanmakus(BaseDanmaku danmaku) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        public com.zxy.video.danmuku.danmaku.model.IDanmakus obtainRunningDanmakus() {
            /*
                r3 = this;
                r0 = 0
                return r0
            L13:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.renderer.IRenderer.RenderingState.obtainRunningDanmakus():com.zxy.video.danmuku.danmaku.model.IDanmakus");
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001e
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        public void reset() {
            /*
                r3 = this;
                return
            L25:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.renderer.IRenderer.RenderingState.reset():void");
        }

        /* JADX WARN: Invalid debug info offset */
        public void set(RenderingState other) {
        }
    }

    void alignBottom(boolean enable);

    void clear();

    void clearRetainer();

    void draw(IDisplayer disp, IDanmakus danmakus, long startRenderTime, RenderingState renderingState);

    void release();

    void removeOnDanmakuShownListener();

    void setCacheManager(ICacheManager cacheManager);

    void setOnDanmakuShownListener(OnDanmakuShownListener onDanmakuShownListener);

    void setVerifierEnabled(boolean enabled);
}
