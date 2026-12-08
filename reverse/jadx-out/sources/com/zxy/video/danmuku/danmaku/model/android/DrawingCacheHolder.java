package com.zxy.video.danmuku.danmaku.model.android;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DrawingCacheHolder {
    public Bitmap bitmap;
    public Bitmap[][] bitmapArray;
    public Canvas canvas;
    public boolean drawn;
    public Object extra;
    public int height;
    private int mDensity;
    public int width;

    /* JADX WARN: Invalid debug info offset */
    private void eraseBitmap(Bitmap bmp) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void eraseBitmapArray() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void recycleBitmapArray() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void buildCache(int w, int h, int density, boolean checkSizeEquals, int bitsPerPixel) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized boolean draw(Canvas canvas, float left, float top, Paint paint) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void erase() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public synchronized void recycle() {
        /*
            r3 = this;
            return
        L17:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.DrawingCacheHolder.recycle():void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void splitWith(int dispWidth, int dispHeight, int maximumCacheWidth, int maximumCacheHeight) {
    }
}
