package com.zxy.video.danmuku.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.zxy.video.danmuku.controller.DrawHandler;
import com.zxy.video.danmuku.controller.IDanmakuView;
import com.zxy.video.danmuku.controller.IDanmakuViewController;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;
import java.util.LinkedList;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakuView extends View implements IDanmakuView, IDanmakuViewController {
    private static final int MAX_RECORD_SIZE = 50;
    private static final int ONE_SECOND = 1000;
    public static final String TAG = "DanmakuView";
    protected volatile DrawHandler handler;
    private boolean isSurfaceCreated;
    private DrawHandler.Callback mCallback;
    protected boolean mClearFlag;
    private boolean mDanmakuVisible;
    private boolean mDrawFinished;
    private Object mDrawMonitor;
    private LinkedList<Long> mDrawTimes;
    protected int mDrawingThreadType;
    private boolean mEnableDanmakuDrwaingCache;
    private HandlerThread mHandlerThread;
    private View.OnClickListener mOnClickListener;
    private IDanmakuView.OnDanmakuClickListener mOnDanmakuClickListener;
    protected boolean mRequestRender;
    private Runnable mResumeRunnable;
    private int mResumeTryCount;
    private boolean mShowFps;
    private DanmakuTouchHelper mTouchHelper;
    private long mUiThreadId;
    private float mXOff;
    private float mYOff;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.ui.widget.DanmakuView$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ DanmakuView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DanmakuView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuView(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuView(Context context, AttributeSet attrs, int defStyle) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$000(DanmakuView danmakuView) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$008(DanmakuView danmakuView) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$101(DanmakuView danmakuView) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private float fps() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    private void init() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void lockCanvasAndClear() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void postInvalidateCompat() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void prepare() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private synchronized void stopDraw() {
        /*
            r2 = this;
            return
        L1e:
        L27:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.DanmakuView.stopDraw():void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void unlockCanvasAndPost() {
        /*
            r2 = this;
            return
        Ld:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.DanmakuView.unlockCanvasAndPost():void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void addDanmaku(BaseDanmaku item) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuViewController
    public void clear() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void clearDanmakusOnScreen() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuViewController
    public long drawDanmakus() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void enableDanmakuDrawingCache(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void forceRender() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public DanmakuContext getConfig() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public long getCurrentTime() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public IDanmakus getCurrentVisibleDanmakus() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected synchronized Looper getLooper(int type) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public IDanmakuView.OnDanmakuClickListener getOnDanmakuClickListener() {
        return null;
    }

    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public View getView() {
        return this;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuViewController
    public int getViewHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuViewController
    public int getViewWidth() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public float getXOff() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public float getYOff() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void hide() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public long hideAndPauseDrawTask() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void invalidateDanmaku(BaseDanmaku item, boolean remeasure) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView, com.zxy.video.danmuku.controller.IDanmakuViewController
    public boolean isDanmakuDrawingCacheEnabled() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View, com.zxy.video.danmuku.controller.IDanmakuView, com.zxy.video.danmuku.controller.IDanmakuViewController
    public boolean isHardwareAccelerated() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public boolean isPaused() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public boolean isPrepared() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View, com.zxy.video.danmuku.controller.IDanmakuView
    public boolean isShown() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuViewController
    public boolean isViewReady() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected void lockCanvas() {
        /*
            r4 = this;
            return
        L1b:
        L39:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.DanmakuView.lockCanvas():void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void pause() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void prepare(BaseDanmakuParser parser, DanmakuContext config) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void removeAllDanmakus(boolean isClearDanmakusOnScreen) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void removeAllLiveDanmakus() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void restart() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void resume() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void seekTo(Long ms) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void setCallback(DrawHandler.Callback callback) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void setDrawingThreadType(int type) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void setOnDanmakuClickListener(IDanmakuView.OnDanmakuClickListener listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void setOnDanmakuClickListener(IDanmakuView.OnDanmakuClickListener listener, float xOff, float yOff) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void show() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void showAndResumeDrawTask(Long position) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void showFPS(boolean show) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void start() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void start(long position) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void stop() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void toggle() {
    }
}
