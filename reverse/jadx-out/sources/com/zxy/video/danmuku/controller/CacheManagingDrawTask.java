package com.zxy.video.danmuku.controller;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.ICacheManager;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.model.android.Danmakus;
import com.zxy.video.danmuku.danmaku.model.android.DrawingCache;
import com.zxy.video.danmuku.danmaku.model.android.DrawingCachePoolManager;
import com.zxy.video.danmuku.danmaku.model.objectpool.Pool;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class CacheManagingDrawTask extends DrawTask {
    private static final int MAX_CACHE_SCREEN_SIZE = 3;
    private CacheManager mCacheManager;
    private DanmakuTimer mCacheTimer;
    private final Object mDrawingNotify;
    private int mMaxCacheSize;
    private int mRemaininCacheCount;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ CacheManagingDrawTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final CacheManagingDrawTask this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public class CacheManager implements ICacheManager {
        public static final byte RESULT_FAILED = 1;
        public static final byte RESULT_FAILED_OVERSIZE = 2;
        public static final byte RESULT_SUCCESS = 0;
        private static final String TAG = "CacheManager";
        Pool<DrawingCache> mCachePool;
        DrawingCachePoolManager mCachePoolManager;
        Danmakus mCaches;
        private boolean mEndFlag;
        private CacheHandler mHandler;
        private int mMaxSize;
        private int mRealSize;
        private int mScreenSize;
        public HandlerThread mThread;
        final /* synthetic */ CacheManagingDrawTask this$0;

        /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$1, reason: invalid class name */
        class AnonymousClass1 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
            final /* synthetic */ CacheManager this$1;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final CacheManager this$1) {
            }

            /* JADX WARN: Invalid debug info offset */
            public int accept(BaseDanmaku danmaku) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(Object danmaku) {
                return 0;
            }
        }

        /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$2, reason: invalid class name */
        class AnonymousClass2 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
            final /* synthetic */ CacheManager this$1;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass2(final CacheManager this$1) {
            }

            /* JADX WARN: Invalid debug info offset */
            public int accept(BaseDanmaku danmaku) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(Object danmaku) {
                return 0;
            }
        }

        /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$3, reason: invalid class name */
        class AnonymousClass3 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
            final /* synthetic */ CacheManager this$1;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass3(final CacheManager this$1) {
            }

            /* JADX WARN: Invalid debug info offset */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0051
                	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                */
            public int accept(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r9) {
                /*
                    r8 = this;
                    r0 = 0
                    return r0
                L60:
                L62:
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.CacheManager.AnonymousClass3.accept(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):int");
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(Object val) {
                return 0;
            }
        }

        /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$4, reason: invalid class name */
        class AnonymousClass4 extends IDanmakus.Consumer<BaseDanmaku, BaseDanmaku> {
            int count;
            BaseDanmaku mResult;
            final /* synthetic */ CacheManager this$1;
            final /* synthetic */ int val$finalSlopPixel;
            final /* synthetic */ int val$maximumTimes;
            final /* synthetic */ BaseDanmaku val$refDanmaku;
            final /* synthetic */ boolean val$strictMode;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass4(final CacheManager this$1, final int val$finalSlopPixel, final BaseDanmaku val$strictMode, final boolean val$refDanmaku, final int val$maximumTimes) {
            }

            /* JADX WARN: Invalid debug info offset */
            /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
            public int accept2(BaseDanmaku danmaku) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(BaseDanmaku danmaku) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public BaseDanmaku result() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ BaseDanmaku result() {
                return null;
            }
        }

        /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$5, reason: invalid class name */
        class AnonymousClass5 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
            final /* synthetic */ CacheManager this$1;
            final /* synthetic */ int val$fexpectedFreeSize;
            final /* synthetic */ boolean val$forcePush;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass5(final CacheManager this$1, final int val$forcePush, final boolean val$fexpectedFreeSize) {
            }

            /* JADX WARN: Invalid debug info offset */
            public int accept(BaseDanmaku oldValue) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(Object oldValue) {
                return 0;
            }
        }

        public class CacheHandler extends Handler {
            public static final int ADD_DANMAKU = 2;
            public static final int BUILD_CACHES = 3;
            public static final int CLEAR_ALL_CACHES = 7;
            public static final int CLEAR_OUTSIDE_CACHES = 8;
            public static final int CLEAR_OUTSIDE_CACHES_AND_RESET = 9;
            public static final int CLEAR_TIMEOUT_CACHES = 4;
            public static final int DISABLE_CANCEL_FLAG = 18;
            public static final int DISPATCH_ACTIONS = 16;
            private static final int PREPARE = 1;
            public static final int QUIT = 6;
            public static final int REBUILD_CACHE = 17;
            public static final int SEEK = 5;
            private boolean mCancelFlag;
            private boolean mIsPlayerPause;
            private boolean mPause;
            private boolean mSeekedFlag;
            final /* synthetic */ CacheManager this$1;

            /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$CacheHandler$1, reason: invalid class name */
            class AnonymousClass1 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
                final /* synthetic */ CacheHandler this$2;

                /* JADX WARN: Invalid debug info offset */
                AnonymousClass1(final CacheHandler this$2) {
                }

                /* JADX WARN: Invalid debug info offset */
                public int accept(BaseDanmaku item) {
                    return 0;
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
                public /* bridge */ /* synthetic */ int accept(Object item) {
                    return 0;
                }
            }

            /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.CacheManagingDrawTask$CacheManager$CacheHandler$2, reason: invalid class name */
            class AnonymousClass2 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
                int currScreenIndex;
                int orderInScreen;
                final /* synthetic */ CacheHandler this$2;
                final /* synthetic */ long val$curr;
                final /* synthetic */ long val$finalSleepTime;
                final /* synthetic */ BaseDanmaku val$last;
                final /* synthetic */ boolean val$repositioned;
                final /* synthetic */ int val$sizeInScreen;
                final /* synthetic */ long val$startTime;

                /* JADX WARN: Invalid debug info offset */
                AnonymousClass2(final CacheHandler this$2, final BaseDanmaku val$startTime, final boolean val$finalSleepTime, final int val$curr, final long val$sizeInScreen, final long val$repositioned, final long val$last) {
                }

                /* JADX WARN: Invalid debug info offset */
                /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                    jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x00a9
                    	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                    	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                    */
                public int accept(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r11) {
                    /*
                        Method dump skipped, instruction units count: 251
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.AnonymousClass2.accept(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):int");
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
                public /* bridge */ /* synthetic */ int accept(Object item) {
                    return 0;
                }
            }

            /* JADX WARN: Invalid debug info offset */
            public CacheHandler(final CacheManager this$1, Looper looper) {
            }

            /* JADX WARN: Invalid debug info offset */
            static /* synthetic */ boolean access$1000(CacheHandler cacheHandler) {
                return false;
            }

            /* JADX WARN: Invalid debug info offset */
            static /* synthetic */ boolean access$1100(CacheHandler cacheHandler) {
                return false;
            }

            /* JADX WARN: Invalid debug info offset */
            static /* synthetic */ boolean access$1300(CacheHandler cacheHandler) {
                return false;
            }

            /* JADX WARN: Invalid debug info offset */
            static /* synthetic */ byte access$1400(CacheHandler cacheHandler, BaseDanmaku baseDanmaku, boolean z) {
                return (byte) 0;
            }

            /* JADX WARN: Invalid debug info offset */
            private final void addDanmakuAndBuildCache(BaseDanmaku danmaku) {
            }

            /* JADX WARN: Invalid debug info offset */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0011
                	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                */
            private byte buildCache(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r7, boolean r8) {
                /*
                    Method dump skipped, instruction units count: 252
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.buildCache(com.zxy.video.danmuku.danmaku.model.BaseDanmaku, boolean):byte");
            }

            /* JADX WARN: Invalid debug info offset */
            private long dispatchAction() {
                return 0L;
            }

            /* JADX WARN: Invalid debug info offset */
            private void preMeasure() {
            }

            /* JADX WARN: Invalid debug info offset */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0042
                	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                */
            private long prepareCaches(boolean r20) {
                /*
                    Method dump skipped, instruction units count: 235
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.prepareCaches(boolean):long");
            }

            /* JADX WARN: Invalid debug info offset */
            private void releaseDanmakuCache(BaseDanmaku item, DrawingCache cache) {
            }

            /* JADX WARN: Invalid debug info offset */
            public void begin() {
            }

            /* JADX WARN: Invalid debug info offset */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0012
                	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                */
            public boolean createCache(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r7) {
                /*
                    r6 = this;
                    r0 = 0
                    return r0
                L33:
                L35:
                L37:
                L44:
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.CacheManager.CacheHandler.createCache(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):boolean");
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
            }

            /* JADX WARN: Invalid debug info offset */
            public boolean isPause() {
                return false;
            }

            /* JADX WARN: Invalid debug info offset */
            public void onPlayStateChanged(boolean isPlaying) {
            }

            /* JADX WARN: Invalid debug info offset */
            public void pause() {
            }

            /* JADX WARN: Invalid debug info offset */
            public void requestBuildCacheAndDraw(long correctionTime) {
            }

            /* JADX WARN: Invalid debug info offset */
            public void requestCancelCaching() {
            }

            /* JADX WARN: Invalid debug info offset */
            public void resume() {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        public CacheManager(final CacheManagingDrawTask this$0, int maxSize, int screenSize) {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$1200(CacheManager cacheManager) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ BaseDanmaku access$1500(CacheManager cacheManager, BaseDanmaku baseDanmaku, boolean z, int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$1700(CacheManager cacheManager) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$1800(CacheManager cacheManager) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ void access$1900(CacheManager cacheManager, int i, boolean z) {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$200(CacheManager cacheManager) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ void access$300(CacheManager cacheManager) {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$400(CacheManager cacheManager, BaseDanmaku baseDanmaku, int i, boolean z) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ long access$500(CacheManager cacheManager, BaseDanmaku baseDanmaku) {
            return 0L;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ void access$600(CacheManager cacheManager) {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ void access$800(CacheManager cacheManager) {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ void access$900(CacheManager cacheManager) {
        }

        /* JADX WARN: Invalid debug info offset */
        private long clearCache(BaseDanmaku oldValue) {
            return 0L;
        }

        /* JADX WARN: Invalid debug info offset */
        private void clearCachePool() {
        }

        /* JADX WARN: Invalid debug info offset */
        private void clearTimeOutAndFilteredCaches(int expectedFreeSize, final boolean forcePush) {
        }

        /* JADX WARN: Invalid debug info offset */
        private void clearTimeOutCaches() {
        }

        /* JADX WARN: Invalid debug info offset */
        private void evictAll() {
        }

        /* JADX WARN: Invalid debug info offset */
        private void evictAllNotInScreen() {
        }

        /* JADX WARN: Invalid debug info offset */
        private BaseDanmaku findReusableCache(final BaseDanmaku refDanmaku, final boolean strictMode, final int maximumTimes) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        private boolean push(BaseDanmaku item, int itemSize, boolean forcePush) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.ICacheManager
        public void addDanmaku(BaseDanmaku danmaku) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void begin() {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        public void end() {
            /*
                r2 = this;
                return
            L2b:
            L37:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.CacheManager.end():void");
        }

        /* JADX WARN: Invalid debug info offset */
        protected void entryRemoved(boolean evicted, BaseDanmaku oldValue, BaseDanmaku newValue) {
        }

        /* JADX WARN: Invalid debug info offset */
        public long getFirstCacheTime() {
            return 0L;
        }

        /* JADX WARN: Invalid debug info offset */
        public float getPoolPercent() {
            return 0.0f;
        }

        /* JADX WARN: Invalid debug info offset */
        public void invalidateDanmaku(BaseDanmaku danmaku, boolean remeasure) {
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean isPoolFull() {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public void onPlayStateChanged(int state) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void post(Runnable runnable) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void requestBuild(long correctionTime) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void requestClearAll() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void requestClearTimeout() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void requestClearUnused() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void resume() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void seek(long mills) {
        }

        /* JADX WARN: Invalid debug info offset */
        protected int sizeOf(BaseDanmaku value) {
            return 0;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public CacheManagingDrawTask(DanmakuTimer timer, DanmakuContext config, IDrawTask.TaskListener taskListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Object access$000(CacheManagingDrawTask cacheManagingDrawTask) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$100(CacheManagingDrawTask cacheManagingDrawTask) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ CacheManager access$1600(CacheManagingDrawTask cacheManagingDrawTask) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuTimer access$700(CacheManagingDrawTask cacheManagingDrawTask) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void addDanmaku(BaseDanmaku danmaku) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0007
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public com.zxy.video.danmuku.danmaku.renderer.IRenderer.RenderingState draw(com.zxy.video.danmuku.danmaku.model.AbsDisplayer r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L2e:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.CacheManagingDrawTask.draw(com.zxy.video.danmuku.danmaku.model.AbsDisplayer):com.zxy.video.danmuku.danmaku.renderer.IRenderer$RenderingState");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask
    protected void initTimer(DanmakuTimer timer) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void invalidateDanmaku(BaseDanmaku item, boolean remeasure) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask
    public boolean onDanmakuConfigChanged(DanmakuContext config, DanmakuContext.DanmakuConfigTag tag, Object... values) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask
    protected void onDanmakuRemoved(BaseDanmaku danmaku) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void onPlayStateChanged(int state) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void prepare() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void quit() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void removeAllDanmakus(boolean isClearDanmakusOnScreen) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void requestSync(long fromTimeMills, long toTimeMills, long offsetMills) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void seek(long mills) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawTask, com.zxy.video.danmuku.controller.IDrawTask
    public void start() {
    }
}
