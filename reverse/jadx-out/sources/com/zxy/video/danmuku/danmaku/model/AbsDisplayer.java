package com.zxy.video.danmuku.danmaku.model;

import com.zxy.video.danmuku.danmaku.model.android.BaseCacheStuffer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class AbsDisplayer<T, F> implements IDisplayer {
    public abstract void clearTextHeightCache();

    public abstract void drawDanmaku(BaseDanmaku danmaku, T canvas, float left, float top, boolean fromWorkerThread);

    public abstract BaseCacheStuffer getCacheStuffer();

    public abstract T getExtraData();

    @Override // com.zxy.video.danmuku.danmaku.model.IDisplayer
    public boolean isHardwareAccelerated() {
        return false;
    }

    public abstract void setCacheStuffer(BaseCacheStuffer cacheStuffer);

    public abstract void setExtraData(T data);

    public abstract void setFakeBoldText(boolean bold);

    public abstract void setScaleTextSizeFactor(float factor);

    public abstract void setTransparency(int newTransparency);

    public abstract void setTypeFace(F font);
}
