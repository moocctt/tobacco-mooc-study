package com.zxy.video.danmuku.danmaku.model.objectpool;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface Poolable<T> {
    T getNextPoolable();

    boolean isPooled();

    void setNextPoolable(T element);

    void setPooled(boolean isPooled);
}
