package com.zxy.video.danmuku.danmaku.model.android;

import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.zxy.video.danmuku.danmaku.model.AbsDisplayer;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AndroidDisplayer extends AbsDisplayer<Canvas, Typeface> {
    private Camera camera;
    public Canvas canvas;
    private float density;
    private int densityDpi;
    private int height;
    private float locationZ;
    private final DisplayerConfig mDisplayConfig;
    private boolean mIsHardwareAccelerated;
    private int mMaximumBitmapHeight;
    private int mMaximumBitmapWidth;
    private int mSlopPixel;
    private Matrix matrix;
    private BaseCacheStuffer sStuffer;
    private float scaledDensity;
    private int width;

    public static class DisplayerConfig {
        public static final int BORDER_WIDTH = 4;
        private Paint ALPHA_PAINT;
        private boolean ANTI_ALIAS;
        private Paint BORDER_PAINT;
        public boolean CONFIG_ANTI_ALIAS;
        public boolean CONFIG_HAS_PROJECTION;
        public boolean CONFIG_HAS_SHADOW;
        public boolean CONFIG_HAS_STROKE;
        public boolean HAS_PROJECTION;
        private boolean HAS_SHADOW;
        private boolean HAS_STROKE;
        public final TextPaint PAINT;
        public final TextPaint PAINT_DUPLICATE;
        private float SHADOW_RADIUS;
        private float STROKE_WIDTH;
        public int UNDERLINE_HEIGHT;
        private Paint UNDERLINE_PAINT;
        private int allMarginTop;
        private boolean isTextScaled;
        private boolean isTranslucent;
        private int margin;
        private final Map<Float, Float> sCachedScaleSize;
        private float sLastScaleTextSize;
        private int sProjectionAlpha;
        public float sProjectionOffsetX;
        public float sProjectionOffsetY;
        private float scaleTextSize;
        private int transparency;

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$000(DisplayerConfig displayerConfig) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$002(DisplayerConfig displayerConfig, int i) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$100(DisplayerConfig displayerConfig) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$102(DisplayerConfig displayerConfig, int i) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ Paint access$200(DisplayerConfig displayerConfig) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$300(DisplayerConfig displayerConfig) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        private void applyTextScaleConfig(BaseDanmaku danmaku, Paint paint) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void applyPaintConfig(BaseDanmaku danmaku, Paint paint, boolean stroke) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void clearTextHeightCache() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void definePaintParams(boolean fromWorkerThread) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Paint getBorderPaint(BaseDanmaku danmaku) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public TextPaint getPaint(BaseDanmaku danmaku, boolean fromWorkerThread) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public float getStrokeWidth() {
            return 0.0f;
        }

        /* JADX WARN: Invalid debug info offset */
        public Paint getUnderlinePaint(BaseDanmaku danmaku) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean hasStroke(BaseDanmaku danmaku) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public void setFakeBoldText(boolean fakeBoldText) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setProjectionConfig(float offsetX, float offsetY, int alpha) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setScaleTextSizeFactor(float factor) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setShadowRadius(float shadowRadius) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setStrokeWidth(float s) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setTransparency(int newTransparency) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setTypeface(Typeface typeface) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private void calcPaintWH(BaseDanmaku danmaku, TextPaint paint, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static final int getMaximumBitmapHeight(Canvas c) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static final int getMaximumBitmapWidth(Canvas c) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private synchronized TextPaint getPaint(BaseDanmaku danmaku, boolean fromWorkerThread) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void resetPaintAlpha(Paint paint) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void restoreCanvas(Canvas canvas) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int saveCanvas(BaseDanmaku danmaku, Canvas canvas, float left, float top) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void setDanmakuPaintWidthAndHeight(BaseDanmaku danmaku, float w, float h) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void update(Canvas c) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public void clearTextHeightCache() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int draw(BaseDanmaku danmaku) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    /* JADX INFO: renamed from: drawDanmaku, reason: avoid collision after fix types in other method */
    public synchronized void drawDanmaku2(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r8, android.graphics.Canvas r9, float r10, float r11, boolean r12) {
        /*
            r7 = this;
            return
        L11:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.AndroidDisplayer.drawDanmaku2(com.zxy.video.danmuku.danmaku.model.BaseDanmaku, android.graphics.Canvas, float, float, boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public /* bridge */ /* synthetic */ void drawDanmaku(BaseDanmaku danmaku, Canvas canvas, float left, float top, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getAllMarginTop() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public BaseCacheStuffer getCacheStuffer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public float getDensity() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getDensityDpi() {
        return 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public Canvas getExtraData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public /* bridge */ /* synthetic */ Canvas getExtraData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getMargin() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getMaximumCacheHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getMaximumCacheWidth() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public float getScaledDensity() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getSlopPixel() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public float getStrokeWidth() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public int getWidth() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer, com.zxy.video.danmuku.danmaku.model.IDisplayer
    public boolean isHardwareAccelerated() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void measure(BaseDanmaku danmaku, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void prepare(BaseDanmaku danmaku, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void recycle(BaseDanmaku danmaku) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void resetSlopPixel(float factor) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void setAllMarginTop(int m) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public void setCacheStuffer(BaseCacheStuffer cacheStuffer) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void setDanmakuStyle(int style, float[] values) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void setDensities(float density, int densityDpi, float scaledDensity) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX INFO: renamed from: setExtraData, reason: avoid collision after fix types in other method */
    public void setExtraData2(Canvas data) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public /* bridge */ /* synthetic */ void setExtraData(Canvas data) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public void setFakeBoldText(boolean fakeBoldText) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void setHardwareAccelerated(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void setMargin(int m) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setPaintStorkeWidth(float s) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setProjectionConfig(float offsetX, float offsetY, int alpha) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public void setScaleTextSizeFactor(float factor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setShadowRadius(float s) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public void setSize(int width, int height) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public void setTransparency(int newTransparency) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX INFO: renamed from: setTypeFace, reason: avoid collision after fix types in other method */
    public void setTypeFace2(Typeface font) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.AbsDisplayer
    public /* bridge */ /* synthetic */ void setTypeFace(Typeface font) {
    }
}
