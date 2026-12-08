package com.zxy.video.danmuku.controller;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakuFilters {
    public static final int FILTER_TYPE_DUPLICATE_MERGE = 128;
    public static final int FILTER_TYPE_ELAPSED_TIME = 4;
    public static final int FILTER_TYPE_MAXIMUM_LINES = 256;
    public static final int FILTER_TYPE_OVERLAPPING = 512;
    public static final int FILTER_TYPE_TEXTCOLOR = 8;
    public static final int FILTER_TYPE_TYPE = 1;
    public static final int FILTER_TYPE_USER_GUEST = 64;
    public static final int FILTER_TYPE_USER_HASH = 32;
    public static final int FILTER_TYPE_USER_ID = 16;
    public static final int FILYER_TYPE_QUANTITY = 2;
    public static final String TAG_DUPLICATE_FILTER = "1017_Filter";
    public static final String TAG_ELAPSED_TIME_FILTER = "1012_Filter";
    public static final String TAG_GUEST_FILTER = "1016_Filter";
    public static final String TAG_MAXIMUN_LINES_FILTER = "1018_Filter";
    public static final String TAG_OVERLAPPING_FILTER = "1019_Filter";
    public static final String TAG_PRIMARY_CUSTOM_FILTER = "2000_Primary_Custom_Filter";
    public static final String TAG_QUANTITY_DANMAKU_FILTER = "1011_Filter";
    public static final String TAG_TEXT_COLOR_DANMAKU_FILTER = "1013_Filter";
    public static final String TAG_TYPE_DANMAKU_FILTER = "1010_Filter";
    public static final String TAG_USER_HASH_FILTER = "1015_Filter";
    public static final String TAG_USER_ID_FILTER = "1014_Filter";
    public final Exception filterException;
    private final Map<String, IDanmakuFilter<?>> filters;
    private final Map<String, IDanmakuFilter<?>> filtersSecondary;
    IDanmakuFilter<?>[] mFilterArray;
    IDanmakuFilter<?>[] mFilterArraySecondary;

    public static abstract class BaseDanmakuFilter<T> implements IDanmakuFilter<T> {
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void clear() {
        }
    }

    public static class DuplicateMergingFilter extends BaseDanmakuFilter<Void> {
        protected final IDanmakus blockedDanmakus;
        protected final LinkedHashMap<String, BaseDanmaku> currentDanmakus;
        private final IDanmakus passedDanmakus;

        /* JADX INFO: renamed from: com.zxy.video.danmuku.controller.DanmakuFilters$DuplicateMergingFilter$1, reason: invalid class name */
        class AnonymousClass1 extends IDanmakus.DefaultConsumer<BaseDanmaku> {
            long startTime;
            final /* synthetic */ DuplicateMergingFilter this$0;
            final /* synthetic */ long val$limitTime;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final DuplicateMergingFilter this$0, final long val$limitTime) {
            }

            /* JADX WARN: Invalid debug info offset */
            public int accept(BaseDanmaku item) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(Object item) {
                return 0;
            }
        }

        /* JADX WARN: Invalid debug info offset */
        private final void removeTimeoutDanmakus(final IDanmakus danmakus, final long limitTime) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0012
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        private void removeTimeoutDanmakus(java.util.LinkedHashMap<java.lang.String, com.zxy.video.danmuku.danmaku.model.BaseDanmaku> r8, int r9) {
            /*
                r7 = this;
                return
            L31:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DanmakuFilters.DuplicateMergingFilter.removeTimeoutDanmakus(java.util.LinkedHashMap, int):void");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.BaseDanmakuFilter, com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void clear() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
        public synchronized boolean needFilter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public synchronized void reset() {
            /*
                r1 = this;
                return
            L12:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DanmakuFilters.DuplicateMergingFilter.reset():void");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }

        public void setData(Void data) {
        }
    }

    public static class ElapsedTimeFilter extends BaseDanmakuFilter<Object> {
        long mMaxTime;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        private synchronized boolean needFilter(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r3, int r4, int r5, com.zxy.video.danmuku.danmaku.model.DanmakuTimer r6, boolean r7) {
            /*
                r2 = this;
                r0 = 0
                return r0
            L1d:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DanmakuFilters.ElapsedTimeFilter.needFilter(com.zxy.video.danmuku.danmaku.model.BaseDanmaku, int, int, com.zxy.video.danmuku.danmaku.model.DanmakuTimer, boolean):boolean");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.BaseDanmakuFilter, com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void clear() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int orderInScreen, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public synchronized void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void setData(Object data) {
        }
    }

    public static class GuestFilter extends BaseDanmakuFilter<Boolean> {
        private Boolean mBlock;

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(Boolean data) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }
    }

    public interface IDanmakuFilter<T> {
        void clear();

        boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config);

        void reset();

        void setData(T data);
    }

    public static class MaximumLinesFilter extends BaseDanmakuFilter<Map<Integer, Integer>> {
        private Map<Integer, Integer> mMaximumLinesPairs;

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int lines, int totalsizeInScreen, DanmakuTimer timer, boolean willHit, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(Map<Integer, Integer> data) {
        }
    }

    public static class OverlappingFilter extends BaseDanmakuFilter<Map<Integer, Boolean>> {
        private Map<Integer, Boolean> mEnabledPairs;

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean willHit, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(Map<Integer, Boolean> data) {
        }
    }

    public static class QuantityDanmakuFilter extends BaseDanmakuFilter<Integer> {
        private float mFilterFactor;
        protected BaseDanmaku mLastSkipped;
        protected int mMaximumSize;

        /* JADX WARN: Invalid debug info offset */
        private boolean needFilter(BaseDanmaku danmaku, int orderInScreen, int totalSizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext context) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.BaseDanmakuFilter, com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void clear() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public synchronized boolean filter(BaseDanmaku danmaku, int orderInScreen, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public synchronized void reset() {
            /*
                r1 = this;
                return
            L6:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.controller.DanmakuFilters.QuantityDanmakuFilter.reset():void");
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(Integer data) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }
    }

    public static class TextColorFilter extends BaseDanmakuFilter<List<Integer>> {
        public List<Integer> mWhiteList;

        /* JADX WARN: Invalid debug info offset */
        private void addToWhiteList(Integer color) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(List<Integer> data) {
        }
    }

    public static class TypeDanmakuFilter extends BaseDanmakuFilter<List<Integer>> {
        final List<Integer> mFilterTypes;

        /* JADX WARN: Invalid debug info offset */
        public void disableType(Integer type) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void enableType(Integer type) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int orderInScreen, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(List<Integer> data) {
        }
    }

    public static abstract class UserFilter<T> extends BaseDanmakuFilter<List<T>> {
        public List<T> mBlackList;

        /* JADX WARN: Invalid debug info offset */
        private void addToBlackList(T id) {
        }

        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public abstract boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config);

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public /* bridge */ /* synthetic */ void setData(Object data) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setData(List<T> data) {
        }
    }

    public static class UserHashFilter extends UserFilter<String> {
        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.UserFilter, com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }
    }

    public static class UserIdFilter extends UserFilter<Integer> {
        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.controller.DanmakuFilters.UserFilter, com.zxy.video.danmuku.controller.DanmakuFilters.IDanmakuFilter
        public boolean filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext config) {
            return false;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private void throwFilterException() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void clear() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void filter(BaseDanmaku danmaku, int index, int totalsizeInScreen, DanmakuTimer timer, boolean fromCachingTask, DanmakuContext context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean filterSecondary(BaseDanmaku danmaku, int lines, int totalsizeInScreen, DanmakuTimer timer, boolean willHit, DanmakuContext context) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakuFilter<?> get(String tag) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakuFilter<?> get(String tag, boolean primary) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakuFilter<?> registerFilter(String tag) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakuFilter<?> registerFilter(String tag, boolean primary) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void registerFilter(BaseDanmakuFilter filter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void unregisterFilter(BaseDanmakuFilter filter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void unregisterFilter(String tag) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void unregisterFilter(String tag, boolean primary) {
    }
}
