package com.zxy.video.danmuku.danmaku.model;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface IDrawingCache<T> {
    void build(int w, int h, int density, boolean checkSizeEquals, int bitsPerPixel);

    void decreaseReference();

    void destroy();

    void erase();

    T get();

    boolean hasReferences();

    int height();

    void increaseReference();

    int size();

    int width();
}
