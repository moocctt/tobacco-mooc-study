package com.zxy.video.danmuku.danmaku.model;

import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface IDanmakus {
    public static final int ST_BY_LIST = 4;
    public static final int ST_BY_TIME = 0;
    public static final int ST_BY_YPOS = 1;
    public static final int ST_BY_YPOS_DESC = 2;

    public static class BaseComparator implements Comparator<BaseDanmaku> {
        protected boolean mDuplicateMergingEnable;

        /* JADX WARN: Invalid debug info offset */
        public BaseComparator(boolean duplicateMergingEnabled) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public void setDuplicateMergingEnabled(boolean enable) {
        }
    }

    public static abstract class Consumer<Progress, Result> {
        public static final int ACTION_BREAK = 1;
        public static final int ACTION_CONTINUE = 0;
        public static final int ACTION_REMOVE = 2;
        public static final int ACTION_REMOVE_AND_BREAK = 3;

        public abstract int accept(Progress t);

        public void after() {
        }

        public void before() {
        }

        public Result result() {
            return null;
        }
    }

    public static abstract class DefaultConsumer<Progress> extends Consumer<Progress, Void> {
    }

    public static class TimeComparator extends BaseComparator {
        /* JADX WARN: Invalid debug info offset */
        public TimeComparator(boolean duplicateMergingEnabled) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.BaseComparator
        public int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.BaseComparator, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }
    }

    public static class YPosComparator extends BaseComparator {
        /* JADX WARN: Invalid debug info offset */
        public YPosComparator(boolean duplicateMergingEnabled) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.BaseComparator
        public int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.BaseComparator, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }
    }

    public static class YPosDescComparator extends BaseComparator {
        /* JADX WARN: Invalid debug info offset */
        public YPosDescComparator(boolean duplicateMergingEnabled) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.BaseComparator
        public int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.BaseComparator, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(BaseDanmaku obj1, BaseDanmaku obj2) {
            return 0;
        }
    }

    boolean addItem(BaseDanmaku item);

    void clear();

    boolean contains(BaseDanmaku item);

    BaseDanmaku first();

    void forEach(Consumer<? super BaseDanmaku, ?> consumer);

    void forEachSync(Consumer<? super BaseDanmaku, ?> consumer);

    Collection<BaseDanmaku> getCollection();

    boolean isEmpty();

    BaseDanmaku last();

    Object obtainSynchronizer();

    boolean removeItem(BaseDanmaku item);

    void setSubItemsDuplicateMergingEnabled(boolean enable);

    int size();

    IDanmakus sub(long startTime, long endTime);

    IDanmakus subnew(long startTime, long endTime);
}
