package com.zxy.video.danmuku.impl;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer;
import com.zxy.video.danmuku.ui.widget.DanmakuView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class CacheAdapterImpl extends BaseCacheStuffer.Proxy {
    private final DanmakuView danmakuView;
    private Drawable mDrawable;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.impl.CacheAdapterImpl$1, reason: invalid class name */
    class AnonymousClass1 extends Thread {
        final /* synthetic */ CacheAdapterImpl this$0;
        final /* synthetic */ BaseDanmaku val$danmaku;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final CacheAdapterImpl this$0, final BaseDanmaku val$danmaku) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000b
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            /*
                r4 = this;
                return
            L24:
            L26:
            L2b:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.impl.CacheAdapterImpl.AnonymousClass1.run():void");
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public CacheAdapterImpl(DanmakuView danmakuView) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Drawable access$000(CacheAdapterImpl cacheAdapterImpl) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Drawable access$002(CacheAdapterImpl cacheAdapterImpl, Drawable drawable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SpannableStringBuilder access$100(CacheAdapterImpl cacheAdapterImpl, Drawable drawable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuView access$200(CacheAdapterImpl cacheAdapterImpl) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private SpannableStringBuilder createSpannable(Drawable drawable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer.Proxy
    public void prepareDrawing(final BaseDanmaku danmaku, boolean fromWorkerThread) {
    }

    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer.Proxy
    public void releaseResource(BaseDanmaku danmaku) {
    }
}
