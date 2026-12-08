package com.zxy.video.danmuku.danmaku.model.android;

import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.android.ViewCacheStuffer.ViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class ViewCacheStuffer<VH extends ViewHolder> extends BaseCacheStuffer {
    public static final int CACHE_VIEW_TYPE = -3;
    public static final int DRAW_VIEW_TYPE = -3;
    public static final int INVALID_TYPE = -1;
    public static final int MEASURE_VIEW_TYPE = -2;
    private final int mMaximumHeightPixels;
    private final int mMaximumWidthPixels;
    private SparseArray<List<VH>> mViewHolderArray;

    public static abstract class ViewHolder {
        protected final View itemView;

        /* JADX WARN: Invalid debug info offset */
        public ViewHolder(View itemView) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void draw(Canvas canvas, AndroidDisplayer.DisplayerConfig displayerConfig) {
        }

        /* JADX WARN: Invalid debug info offset */
        public int getMeasureHeight() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getMeasureWidth() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public void layout(int l, int t, int r, int b) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void measure(int widthMeasureSpec, int heightMeasureSpec) {
        }
    }

    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void clearCaches() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void drawDanmaku(BaseDanmaku danmaku, Canvas canvas, float left, float top, boolean fromWorkerThread, AndroidDisplayer.DisplayerConfig displayerConfig) {
    }

    public int getItemViewType(int position, BaseDanmaku danmaku) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void measure(BaseDanmaku danmaku, TextPaint paint, boolean fromWorkerThread) {
    }

    public abstract void onBindViewHolder(int viewType, VH viewHolder, BaseDanmaku danmaku, AndroidDisplayer.DisplayerConfig displayerConfig, TextPaint paint);

    public abstract VH onCreateViewHolder(int viewType);

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer
    public void releaseResource(BaseDanmaku danmaku) {
    }
}
