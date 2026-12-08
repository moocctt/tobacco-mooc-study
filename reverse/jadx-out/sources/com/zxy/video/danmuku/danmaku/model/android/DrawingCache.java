package com.zxy.video.danmuku.danmaku.model.android;

import com.zxy.video.danmuku.danmaku.model.IDrawingCache;
import com.zxy.video.danmuku.danmaku.model.objectpool.Poolable;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DrawingCache implements IDrawingCache<DrawingCacheHolder>, Poolable<DrawingCache> {
    private final DrawingCacheHolder mHolder;
    private boolean mIsPooled;
    private DrawingCache mNextElement;
    private int mSize;
    private int referenceCount;

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public void build(int w, int h, int density, boolean checkSizeEquals, int bitsPerPixel) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public synchronized void decreaseReference() {
        /*
            r1 = this;
            return
        L9:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.DrawingCache.decreaseReference():void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public void destroy() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public void erase() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public DrawingCacheHolder get() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public /* bridge */ /* synthetic */ DrawingCacheHolder get() {
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Poolable
    public DrawingCache getNextPoolable() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Poolable
    public /* bridge */ /* synthetic */ DrawingCache getNextPoolable() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public synchronized boolean hasReferences() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public int height() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public synchronized void increaseReference() {
        /*
            r1 = this;
            return
        L9:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.DrawingCache.increaseReference():void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Poolable
    public boolean isPooled() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX INFO: renamed from: setNextPoolable, reason: avoid collision after fix types in other method */
    public void setNextPoolable2(DrawingCache element) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Poolable
    public /* bridge */ /* synthetic */ void setNextPoolable(DrawingCache element) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Poolable
    public void setPooled(boolean isPooled) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public int size() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDrawingCache
    public int width() {
        return 0;
    }
}
