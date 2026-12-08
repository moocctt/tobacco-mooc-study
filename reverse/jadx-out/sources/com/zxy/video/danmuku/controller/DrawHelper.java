package com.zxy.video.danmuku.controller;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DrawHelper {
    public static Paint PAINT = null;
    public static Paint PAINT_FPS = null;
    public static RectF RECT = null;
    private static boolean USE_DRAWCOLOR_MODE_CLEAR = true;
    private static boolean USE_DRAWCOLOR_TO_CLEAR_CANVAS = true;

    /* JADX WARN: Invalid debug info offset */
    public static void clearCanvas(Canvas canvas) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void clearCanvas(Canvas canvas, float left, float top, float right, float bottom) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static void clearCanvas(Canvas canvas, RectF rect) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void drawFPS(Canvas canvas, String text) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void fillTransparent(Canvas canvas) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void useDrawColorToClearCanvas(boolean use, boolean useClearMode) {
    }

    static {
        Paint paint = new Paint();
        PAINT = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        PAINT.setColor(0);
        RECT = new RectF();
    }
}
