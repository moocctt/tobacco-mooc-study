package com.zxy.video.danmuku.controller;

import com.zxy.video.danmuku.danmaku.model.AbsDisplayer;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.model.android.Danmakus;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;
import com.zxy.video.danmuku.danmaku.renderer.IRenderer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DrawTask implements IDrawTask {
    protected boolean clearRetainerFlag;
    protected IDanmakus danmakuList;
    private IDanmakus danmakus;
    private DanmakuContext.ConfigChangedCallback mConfigChangedCallback;
    protected final DanmakuContext mContext;
    protected final AbsDisplayer mDisp;
    private boolean mIsHidden;
    private long mLastBeginMills;
    private BaseDanmaku mLastDanmaku;
    private long mLastEndMills;
    private Danmakus mLiveDanmakus;
    protected BaseDanmakuParser mParser;
    protected int mPlayState;
    protected boolean mReadyState;
    final IRenderer mRenderer;
    private final IRenderer.RenderingState mRenderingState;
    private boolean mRequestRender;
    private IDanmakus mRunningDanmakus;
    private long mStartRenderTime;
    IDrawTask.TaskListener mTaskListener;
    DanmakuTimer mTimer;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$1, reason: invalid class name */
    class AnonymousClass1 implements DanmakuContext.ConfigChangedCallback {
        final /* synthetic */ DrawTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DrawTask this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.android.DanmakuContext.ConfigChangedCallback
        public boolean onDanmakuConfigChanged(DanmakuContext config, DanmakuContext.DanmakuConfigTag tag, Object... values) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$2, reason: invalid class name */
    class AnonymousClass2 implements IRenderer.OnDanmakuShownListener {
        final /* synthetic */ DrawTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final DrawTask this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer.OnDanmakuShownListener
        public void onDanmakuShown(BaseDanmaku danmaku) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$3, reason: invalid class name */
    class AnonymousClass3 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
        final /* synthetic */ DrawTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final DrawTask this$0) {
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

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$4, reason: invalid class name */
    class AnonymousClass4 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
        long startTime;
        final /* synthetic */ DrawTask this$0;
        final /* synthetic */ int val$msec;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final DrawTask this$0, final int val$msec) {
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

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$5, reason: invalid class name */
    class AnonymousClass5 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
        final /* synthetic */ DrawTask this$0;
        final /* synthetic */ IDanmakus val$visibleDanmakus;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(final DrawTask this$0, final IDanmakus val$visibleDanmakus) {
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

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$6, reason: invalid class name */
    class AnonymousClass6 implements BaseDanmakuParser.Listener {
        final /* synthetic */ DrawTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass6(final DrawTask this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser.Listener
        public void onDanmakuAdd(BaseDanmaku danmaku) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawTask$7, reason: invalid class name */
    class AnonymousClass7 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
        final /* synthetic */ DrawTask this$0;
        final /* synthetic */ long val$offsetMills;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass7(final DrawTask this$0, final long val$offsetMills) {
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

    /* JADX WARN: Invalid debug info offset */
    public DrawTask(DanmakuTimer timer, DanmakuContext context, IDrawTask.TaskListener taskListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void beginTracing(IRenderer.RenderingState renderingState, IDanmakus runningDanmakus, IDanmakus screenDanmakus) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void endTracing(IRenderer.RenderingState renderingState) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public synchronized void addDanmaku(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r7) {
        /*
            r6 = this;
            return
        L3e:
        L7d:
        L80:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawTask.addDanmaku(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void clearDanmakusOnScreen(long currMillis) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public synchronized IRenderer.RenderingState draw(AbsDisplayer displayer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected IRenderer.RenderingState drawDanmakus(AbsDisplayer disp, DanmakuTimer timer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0018
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public com.zxy.video.danmuku.danmaku.model.IDanmakus getVisibleDanmakusOnTime(long r6) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L1f:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawTask.getVisibleDanmakusOnTime(long):com.zxy.video.danmuku.danmaku.model.IDanmakus");
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean handleOnDanmakuConfigChanged(DanmakuContext config, DanmakuContext.DanmakuConfigTag tag, Object[] values) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void initTimer(DanmakuTimer timer) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void invalidateDanmaku(BaseDanmaku item, boolean remeasure) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void loadDanmakus(BaseDanmakuParser parser) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean onDanmakuConfigChanged(DanmakuContext config, DanmakuContext.DanmakuConfigTag tag, Object... values) {
        return false;
    }

    protected void onDanmakuRemoved(BaseDanmaku danmaku) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void onPlayStateChanged(int state) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void prepare() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void quit() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public synchronized void removeAllDanmakus(boolean r8) {
        /*
            r7 = this;
            return
        L3c:
        L41:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawTask.removeAllDanmakus(boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public synchronized void removeAllLiveDanmakus() {
        /*
            r3 = this;
            return
        L1c:
        L21:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawTask.removeAllLiveDanmakus():void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected synchronized void removeUnusedLiveDanmakusIn(int r3) {
        /*
            r2 = this;
            return
        L22:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawTask.removeUnusedLiveDanmakusIn(int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void requestClear() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void requestClearRetainer() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void requestHide() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void requestRender() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void requestSync(long fromTimeMills, long toTimeMills, final long offsetMills) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void seek(long mills) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void setParser(BaseDanmakuParser parser) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDrawTask
    public void start() {
    }
}
