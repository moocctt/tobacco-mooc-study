package com.zxy.video.danmuku.danmaku.model.objectpool;

import com.zxy.video.danmuku.danmaku.model.objectpool.Poolable;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface Pool<T extends Poolable<T>> {
    T acquire();

    void release(T element);
}
