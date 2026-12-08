package com.zxy.video.danmuku.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.zxy.video.danmuku.controller.DrawHandler;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class FakeDanmakuView extends DanmakuView implements DrawHandler.Callback {
    private long mBeginTimeMills;
    private Bitmap mBufferBitmap;
    private Canvas mBufferCanvas;
    private long mEndTimeMills;
    private long mExpectBeginMills;
    private long mFrameIntervalMills;
    private int mHeight;
    private boolean mIsRelease;
    private OnFrameAvailableListener mOnFrameAvailableListener;
    private DanmakuTimer mOuterTimer;
    private int mRetryCount;
    private float mScale;
    private DanmakuTimer mTimer;
    private int mWidth;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.ui.widget.FakeDanmakuView$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ FakeDanmakuView this$0;
        final /* synthetic */ int val$frameRate;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final FakeDanmakuView this$0, final int val$frameRate) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    private class CustomParser extends BaseDanmakuParser {
        private final long edTime;
        private final BaseDanmakuParser mBaseParser;
        private float mDispScaleX;
        private float mDispScaleY;
        private int mViewWidth;
        private final long stTime;
        final /* synthetic */ FakeDanmakuView this$0;

        /* JADX INFO: renamed from: com.zxy.video.danmuku.ui.widget.FakeDanmakuView$CustomParser$1, reason: invalid class name */
        class AnonymousClass1 extends IDanmakus.Consumer<BaseDanmaku, Object> {
            final /* synthetic */ CustomParser this$1;
            final /* synthetic */ IDanmakus val$danmakus;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final CustomParser this$1, final IDanmakus val$danmakus) {
            }

            /* JADX WARN: Invalid debug info offset */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x00d0
                	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                */
            /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
            public int accept2(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r20) {
                /*
                    Method dump skipped, instruction units count: 219
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.FakeDanmakuView.CustomParser.AnonymousClass1.accept2(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):int");
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(BaseDanmaku danmaku) {
                return 0;
            }
        }

        /* JADX WARN: Invalid debug info offset */
        public CustomParser(final FakeDanmakuView this$0, BaseDanmakuParser baseParser, long stTime, long edTime) {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ long access$000(CustomParser customParser) {
            return 0L;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ long access$100(CustomParser customParser) {
            return 0L;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ DanmakuContext access$200(CustomParser customParser) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ DanmakuContext access$300(CustomParser customParser) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ float access$400(CustomParser customParser) {
            return 0.0f;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ float access$500(CustomParser customParser) {
            return 0.0f;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ DanmakuContext access$600(CustomParser customParser) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ DanmakuContext access$700(CustomParser customParser) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ DanmakuTimer access$800(CustomParser customParser) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ DanmakuContext access$900(CustomParser customParser) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
        protected float getViewportSizeFactor() {
            return 0.0f;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0005
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
        protected com.zxy.video.danmuku.danmaku.model.IDanmakus parse() {
            /*
                r6 = this;
                r0 = 0
                return r0
            L14:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.FakeDanmakuView.CustomParser.parse():com.zxy.video.danmuku.danmaku.model.IDanmakus");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
        public BaseDanmakuParser setDisplayer(IDisplayer disp) {
            return null;
        }
    }

    public interface OnFrameAvailableListener {
        void onConfig(DanmakuContext config);

        void onFailed(int errorCode, String msg);

        void onFrameAvailable(long timeMills, Bitmap bitmap);

        void onFramesFinished(long timeMills);
    }

    /* JADX WARN: Invalid debug info offset */
    public FakeDanmakuView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public FakeDanmakuView(Context context, int width, int height, float scale) {
    }

    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void danmakuShown(BaseDanmaku danmaku) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0037
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, com.zxy.video.danmuku.controller.IDanmakuViewController
    public long drawDanmakus() {
        /*
            r10 = this;
            r0 = 0
            return r0
        L79:
        L7b:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.FakeDanmakuView.drawDanmakus():long");
    }

    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void drawingFinished() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void getFrameAtTime(final int frameRate) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, com.zxy.video.danmuku.controller.IDanmakuViewController
    public int getViewHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, com.zxy.video.danmuku.controller.IDanmakuViewController
    public int getViewWidth() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void initBufferCanvas(int width, int height) {
    }

    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, android.view.View, com.zxy.video.danmuku.controller.IDanmakuView
    public boolean isShown() {
        return true;
    }

    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, com.zxy.video.danmuku.controller.IDanmakuViewController
    public boolean isViewReady() {
        return true;
    }

    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, android.view.View
    protected void onDraw(Canvas canvas) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, com.zxy.video.danmuku.controller.IDanmakuView
    public void prepare(com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser r9, com.zxy.video.danmuku.danmaku.model.android.DanmakuContext r10) {
        /*
            r8 = this;
            return
        L39:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.ui.widget.FakeDanmakuView.prepare(com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser, com.zxy.video.danmuku.danmaku.model.android.DanmakuContext):void");
    }

    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void prepared() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.ui.widget.DanmakuView, com.zxy.video.danmuku.controller.IDanmakuView
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOnFrameAvailableListener(OnFrameAvailableListener onFrameAvailableListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTimeRange(final long beginMills, final long endMills) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.controller.DrawHandler.Callback
    public void updateTimer(DanmakuTimer timer) {
    }
}
