package com.zxy.video.danmuku.danmaku.model;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SpecialDanmaku extends BaseDanmaku {
    public long alphaDuration;
    public int beginAlpha;
    public float beginX;
    public float beginY;
    private float[] currStateValues;
    public int deltaAlpha;
    public float deltaX;
    public float deltaY;
    public int endAlpha;
    public float endX;
    public float endY;
    public boolean isQuadraticEaseOut;
    public LinePath[] linePaths;
    private int mCurrentHeight;
    private int mCurrentWidth;
    private ScaleFactor mScaleFactor;
    private int mScaleFactorChangedFlag;
    public float pivotX;
    public float pivotY;
    public float rotateX;
    public float rotateZ;
    public long translationDuration;
    public long translationStartDelay;

    public class LinePath {
        public long beginTime;
        float delatX;
        float deltaY;
        public long duration;
        public long endTime;
        Point pBegin;
        Point pEnd;
        final /* synthetic */ SpecialDanmaku this$0;

        /* JADX WARN: Invalid debug info offset */
        public LinePath(final SpecialDanmaku this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        public float[] getBeginPoint() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public float getDistance() {
            return 0.0f;
        }

        /* JADX WARN: Invalid debug info offset */
        public float[] getEndPoint() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void setPoints(Point pBegin, Point pEnd) {
        }
    }

    private class Point {
        final /* synthetic */ SpecialDanmaku this$0;
        float x;
        float y;

        /* JADX WARN: Invalid debug info offset */
        public Point(final SpecialDanmaku this$0, float x, float y) {
        }

        /* JADX WARN: Invalid debug info offset */
        public float getDistance(Point p) {
            return 0.0f;
        }
    }

    public static class ScaleFactor {
        int flag;
        int height;
        float scaleX;
        float scaleY;
        int width;

        /* JADX WARN: Invalid debug info offset */
        public ScaleFactor(int width, int height, float scaleX, float scaleY) {
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean isUpdated(int flag, int width, int height) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public void update(int width, int height, float scaleX, float scaleY) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private static final float getQuadEaseOutProgress(long ctime, long duration) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float[] getRectAtTime(IDisplayer displayer, long currTime) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getRight() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public float getTop() {
        return 0.0f;
    }

    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public int getType() {
        return 7;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer displayer, float x, float y) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.BaseDanmaku
    public void measure(IDisplayer displayer, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setAlphaData(int beginAlpha, int endAlpha, long alphaDuration) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLinePathData(float[][] points) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setScaleFactor(ScaleFactor scaleFactor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTranslationData(float beginX, float beginY, float endX, float endY, long translationDuration, long translationStartDelay) {
    }
}
