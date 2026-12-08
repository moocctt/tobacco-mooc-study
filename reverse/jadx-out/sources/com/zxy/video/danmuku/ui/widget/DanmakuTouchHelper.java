package com.zxy.video.danmuku.ui.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.zxy.video.danmuku.controller.IDanmakuView;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakuTouchHelper {
    private IDanmakuView danmakuView;
    private RectF mDanmakuBounds;
    private final GestureDetector.OnGestureListener mOnGestureListener;
    private final GestureDetector mTouchDelegate;
    private float mXOff;
    private float mYOff;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.ui.widget.DanmakuTouchHelper$1, reason: invalid class name */
    class AnonymousClass1 extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ DanmakuTouchHelper this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DanmakuTouchHelper this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent event) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent event) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent event) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.danmuku.ui.widget.DanmakuTouchHelper$2, reason: invalid class name */
    class AnonymousClass2 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
        final /* synthetic */ DanmakuTouchHelper this$0;
        final /* synthetic */ IDanmakus val$hitDanmakus;
        final /* synthetic */ float val$x;
        final /* synthetic */ float val$y;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final DanmakuTouchHelper this$0, final float val$hitDanmakus, final float val$y, final IDanmakus val$x) {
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
    private DanmakuTouchHelper(IDanmakuView danmakuView) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IDanmakuView access$000(DanmakuTouchHelper danmakuTouchHelper) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$100(DanmakuTouchHelper danmakuTouchHelper) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$102(DanmakuTouchHelper danmakuTouchHelper, float f) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$200(DanmakuTouchHelper danmakuTouchHelper) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$202(DanmakuTouchHelper danmakuTouchHelper, float f) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IDanmakus access$300(DanmakuTouchHelper danmakuTouchHelper, float f, float f2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$400(DanmakuTouchHelper danmakuTouchHelper, IDanmakus iDanmakus, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$500(DanmakuTouchHelper danmakuTouchHelper) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ RectF access$600(DanmakuTouchHelper danmakuTouchHelper) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static synchronized com.zxy.video.danmuku.ui.widget.DanmakuTouchHelper instance(com.zxy.video.danmuku.controller.IDanmakuView r2) {
        /*
            r0 = 0
            return r0
        La:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.DanmakuTouchHelper.instance(com.zxy.video.danmuku.controller.IDanmakuView):com.zxy.video.danmuku.ui.widget.DanmakuTouchHelper");
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean performDanmakuClick(IDanmakus danmakus, boolean isLongClick) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean performViewClick() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private IDanmakus touchHitDanmaku(final float x, final float y) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }
}
