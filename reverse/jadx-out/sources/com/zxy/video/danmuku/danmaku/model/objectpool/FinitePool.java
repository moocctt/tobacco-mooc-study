package com.zxy.video.danmuku.danmaku.model.objectpool;

import com.zxy.video.danmuku.danmaku.model.objectpool.Poolable;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
class FinitePool<T extends Poolable<T>> implements Pool<T> {
    private final boolean mInfinite;
    private final int mLimit;
    private final PoolableManager<T> mManager;
    private int mPoolCount;
    private T mRoot;

    /* JADX WARN: Invalid debug info offset */
    FinitePool(PoolableManager<T> manager) {
    }

    /* JADX WARN: Invalid debug info offset */
    FinitePool(PoolableManager<T> manager, int limit) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Pool
    public T acquire() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.objectpool.Pool
    public void release(T element) {
    }
}
