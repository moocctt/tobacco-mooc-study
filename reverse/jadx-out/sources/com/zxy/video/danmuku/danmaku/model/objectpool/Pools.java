package com.zxy.video.danmuku.danmaku.model.objectpool;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class Pools {
    /* JADX WARN: Invalid debug info offset */
    private Pools() {
    }

    /* JADX WARN: Invalid debug info offset */
    public static <T extends Poolable<T>> Pool<T> finitePool(PoolableManager<T> manager, int limit) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static <T extends Poolable<T>> Pool<T> simplePool(PoolableManager<T> manager) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static <T extends Poolable<T>> Pool<T> synchronizedPool(Pool<T> pool) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static <T extends Poolable<T>> Pool<T> synchronizedPool(Pool<T> pool, Object lock) {
        return null;
    }
}
