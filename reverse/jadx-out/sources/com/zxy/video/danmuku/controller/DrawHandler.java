package com.zxy.video.danmuku.controller;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import com.zxy.video.danmuku.danmaku.model.AbsDisplayer;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;
import com.zxy.video.danmuku.danmaku.renderer.IRenderer;
import java.util.LinkedList;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DrawHandler extends Handler {
    private static final int CLEAR_DANMAKUS_ON_SCREEN = 13;
    private static final int FORCE_RENDER = 14;
    private static final int HIDE_DANMAKUS = 9;
    private static final long INDEFINITE_TIME = 10000000;
    private static final int MAX_RECORD_SIZE = 500;
    private static final int NOTIFY_DISP_SIZE_CHANGED = 10;
    private static final int NOTIFY_RENDERING = 11;
    private static final int PAUSE = 7;
    public static final int PREPARE = 5;
    private static final int QUIT = 6;
    public static final int RESUME = 3;
    public static final int SEEK_POS = 4;
    private static final int SHOW_DANMAKUS = 8;
    public static final int START = 1;
    public static final int UPDATE = 2;
    private static final int UPDATE_WHEN_PAUSED = 12;
    public IDrawTask drawTask;
    private Callback mCallback;
    private DanmakuContext mContext;
    private long mCordonTime;
    private long mCordonTime2;
    private IDanmakuViewController mDanmakuView;
    private boolean mDanmakusVisible;
    private long mDesireSeekingTime;
    private AbsDisplayer mDisp;
    private LinkedList<Long> mDrawTimes;
    private FrameCallback mFrameCallback;
    private long mFrameUpdateRate;
    private boolean mIdleSleep;
    private boolean mInSeekingAction;
    private boolean mInSyncAction;
    private boolean mInWaitingState;
    private long mLastDeltaTime;
    private boolean mNonBlockModeEnable;
    private BaseDanmakuParser mParser;
    private boolean mReady;
    private long mRemainingTime;
    private final IRenderer.RenderingState mRenderingState;
    private UpdateThread mThread;
    private long mThresholdTime;
    private long mTimeBase;
    private boolean mUpdateInSeparateThread;
    private long pausedPosition;
    private boolean quitFlag;
    private DanmakuTimer timer;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawHandler$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ DrawHandler this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DrawHandler this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawHandler$2, reason: invalid class name */
    class AnonymousClass2 extends UpdateThread {
        final /* synthetic */ DrawHandler this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final DrawHandler this$0, String name) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.UpdateThread, java.lang.Thread, java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DrawHandler$3, reason: invalid class name */
    class AnonymousClass3 implements IDrawTask.TaskListener {
        final /* synthetic */ DrawHandler this$0;
        final /* synthetic */ Runnable val$runnable;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final DrawHandler this$0, final Runnable val$runnable) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.IDrawTask.TaskListener
        public void onDanmakuAdd(BaseDanmaku danmaku) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.IDrawTask.TaskListener
        public void onDanmakuConfigChanged() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.IDrawTask.TaskListener
        public void onDanmakuShown(BaseDanmaku danmaku) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.IDrawTask.TaskListener
        public void onDanmakusDrawingFinished() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.IDrawTask.TaskListener
        public void ready() {
        }
    }

    public interface Callback {
        void danmakuShown(BaseDanmaku danmaku);

        void drawingFinished();

        void prepared();

        void updateTimer(DanmakuTimer timer);
    }

    private class FrameCallback implements Choreographer.FrameCallback {
        final /* synthetic */ DrawHandler this$0;

        /* JADX WARN: Invalid debug info offset */
        private FrameCallback(final DrawHandler this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ FrameCallback(DrawHandler drawHandler, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public DrawHandler(Looper looper, IDanmakuViewController view, boolean danmakuVisibile) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$002(DrawHandler drawHandler, long j) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ LinkedList access$1000(DrawHandler drawHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$102(DrawHandler drawHandler, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$1100(DrawHandler drawHandler) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$1200(DrawHandler drawHandler, long j) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IRenderer.RenderingState access$1300(DrawHandler drawHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$1400(DrawHandler drawHandler) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$1500(DrawHandler drawHandler) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$1600(DrawHandler drawHandler) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$1700(DrawHandler drawHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$1800(DrawHandler drawHandler) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$1900(DrawHandler drawHandler) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Callback access$200(DrawHandler drawHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$300(DrawHandler drawHandler) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$400(DrawHandler drawHandler) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$500(DrawHandler drawHandler) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$600(DrawHandler drawHandler, long j) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IDanmakuViewController access$700(DrawHandler drawHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$800(DrawHandler drawHandler) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuTimer access$900(DrawHandler drawHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void bindView(IDanmakuViewController view) {
    }

    /* JADX WARN: Invalid debug info offset */
    private IDrawTask createDrawTask(boolean useDrwaingCache, DanmakuTimer timer, Context context, int width, int height, boolean isHardwareAccelerated, IDrawTask.TaskListener taskListener) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized long getAverageRenderingTime() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private void initRenderingConfigs() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0011
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void notifyRendering() {
        /*
            r2 = this;
            return
        L21:
        L24:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawHandler.notifyRendering():void");
    }

    /* JADX WARN: Invalid debug info offset */
    private void prepare(final Runnable runnable) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private synchronized void quitUpdateThread() {
        /*
            r3 = this;
            return
        L1a:
        L1f:
        L24:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawHandler.quitUpdateThread():void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private synchronized void recordRenderingTime() {
        /*
            r3 = this;
            return
        L1f:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawHandler.recordRenderingTime():void");
    }

    /* JADX WARN: Invalid debug info offset */
    private void redrawIfNeeded() {
    }

    /* JADX WARN: Invalid debug info offset */
    private final long syncTimer(long startMS) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private void syncTimerIfNeeded() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateInChoreographer() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateInCurrentThread() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateInNewThread() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x002a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void waitRendering(long r6) {
        /*
            r5 = this;
            return
        L41:
        L44:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DrawHandler.waitRendering(long):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void addDanmaku(BaseDanmaku item) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void clearDanmakusOnScreen() {
    }

    /* JADX WARN: Invalid debug info offset */
    public IRenderer.RenderingState draw(Canvas canvas) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void enableNonBlockMode(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void forceRender() {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext getConfig() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public long getCurrentTime() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakus getCurrentVisibleDanmakus() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDisplayer getDisplayer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getVisibility() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.os.Handler
    public void handleMessage(Message msg) {
    }

    /* JADX WARN: Invalid debug info offset */
    public long hideDanmakus(boolean quitDrawTask) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public void invalidateDanmaku(BaseDanmaku item, boolean remeasure) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isPrepared() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isStop() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void notifyDispSizeChanged(int width, int height) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void pause() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void prepare() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void quit() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void removeAllDanmakus(boolean isClearDanmakusOnScreen) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void removeAllLiveDanmakus() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resume() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void seekTo(Long ms) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setCallback(Callback cb) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setConfig(DanmakuContext config) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIdleSleep(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setParser(BaseDanmakuParser parser) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showDanmakus(Long position) {
    }
}
