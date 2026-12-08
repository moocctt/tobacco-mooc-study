package com.zxy.video.danmuku.ui.widget;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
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
public class DanmakuSurfaceView extends SurfaceView implements IDanmakuView, IDanmakuViewController, SurfaceHolder.Callback {
    private static final int MAX_RECORD_SIZE = 50;
    private static final int ONE_SECOND = 1000;
    public static final String TAG = "DanmakuSurfaceView";
    private DrawHandler handler;
    private boolean isSurfaceCreated;
    private DrawHandler.Callback mCallback;
    private boolean mDanmakuVisible;
    private LinkedList<Long> mDrawTimes;
    protected int mDrawingThreadType;
    private boolean mEnableDanmakuDrwaingCache;
    private HandlerThread mHandlerThread;
    private IDanmakuView.OnDanmakuClickListener mOnDanmakuClickListener;
    private boolean mShowFps;
    private SurfaceHolder mSurfaceHolder;
    private DanmakuTouchHelper mTouchHelper;
    private float mXOff;
    private float mYOff;

    /* JADX WARN: Invalid debug info offset */
    public DanmakuSurfaceView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuSurfaceView(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuSurfaceView(Context context, AttributeSet attrs, int defStyle) {
    }

    /* JADX WARN: Invalid debug info offset */
    private float fps() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    private void init() {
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
        L15:
        L1e:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.DanmakuSurfaceView.stopDraw():void");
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
    public void start(long postion) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void stop() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.IDanmakuView
    public void toggle() {
    }
}
