package com.zxy.video.danmuku.danmaku.model;

import android.util.SparseArray;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class BaseDanmaku {
    public static final String DANMAKU_BR_CHAR = "/n";
    public static final int FLAG_REQUEST_INVALIDATE = 2;
    public static final int FLAG_REQUEST_REMEASURE = 1;
    public static final int INVISIBLE = 0;
    public static final int TYPE_FIX_BOTTOM = 4;
    public static final int TYPE_FIX_TOP = 5;
    public static final int TYPE_MOVEABLE_XXX = 0;
    public static final int TYPE_SCROLL_LR = 6;
    public static final int TYPE_SCROLL_RL = 1;
    public static final int TYPE_SPECIAL = 7;
    public static final int VISIBLE = 1;
    protected int alpha;
    public int borderColor;
    public IDrawingCache<?> cache;
    public Duration duration;
    public int filterResetFlag;
    public int firstShownFlag;
    public GlobalFlagValues flags;
    public boolean forceBuildCacheInSameThread;
    public int index;
    public boolean isGuest;
    public boolean isLive;
    public String[] lines;
    public int mFilterParam;
    private SparseArray<Object> mTags;
    protected DanmakuTimer mTimer;
    public int measureResetFlag;
    public Object obj;
    public int padding;
    public float paintHeight;
    public float paintWidth;
    public int prepareResetFlag;
    public byte priority;
    public int requestFlags;
    public float rotationY;
    public float rotationZ;
    public int syncTimeOffsetResetFlag;
    public Object tag;
    public CharSequence text;
    public int textColor;
    public int textShadowColor;
    public float textSize;
    private long time;
    public long timeOffset;
    public int underlineColor;
    public String userHash;
    public int userId;
    public int visibility;
    private int visibleResetFlag;

    /* JADX WARN: Invalid debug info offset */
    public int draw(IDisplayer displayer) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public long getActualTime() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getAlpha() {
        return 0;
    }

    public abstract float getBottom();

    /* JADX WARN: Invalid debug info offset */
    public IDrawingCache<?> getDrawingCache() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public long getDuration() {
        return 0L;
    }

    public abstract float getLeft();

    public abstract float[] getRectAtTime(IDisplayer displayer, long currTime);

    public abstract float getRight();

    /* JADX WARN: Invalid debug info offset */
    public Object getTag(int key) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public long getTime() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuTimer getTimer() {
        return null;
    }

    public abstract float getTop();

    public abstract int getType();

    /* JADX WARN: Invalid debug info offset */
    public boolean hasPassedFilter() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isFiltered() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isFilteredBy(int flag) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isLate() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isMeasured() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isOffset() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isOutside() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isOutside(long ctime) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isPrepared() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isShown() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isTimeOut() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isTimeOut(long ctime) {
        return false;
    }

    public abstract void layout(IDisplayer displayer, float x, float y);

    /* JADX WARN: Invalid debug info offset */
    public void measure(IDisplayer displayer, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void prepare(IDisplayer displayer, boolean fromWorkerThread) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDuration(Duration duration) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTag(int key, Object tag) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTag(Object tag) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTime(long time) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTimeOffset(long timeOffset) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTimer(DanmakuTimer timer) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVisibility(boolean b) {
    }
}
