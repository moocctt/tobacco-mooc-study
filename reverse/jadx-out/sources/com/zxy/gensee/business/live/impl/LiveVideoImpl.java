package com.zxy.gensee.business.live.impl;

import android.view.View;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface LiveVideoImpl {
    View getView();

    int getVisibility();

    void release();

    void renderDefault();

    void setRenderMode(int type);

    void setVisibility(int type);
}
