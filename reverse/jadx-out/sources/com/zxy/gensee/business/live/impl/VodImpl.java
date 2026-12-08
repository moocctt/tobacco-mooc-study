package com.zxy.gensee.business.live.impl;

import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.view.PcPlayerView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface VodImpl {
    void chatMsg(String msg);

    long getDuration();

    void initVod(GenseeDetailBean genseeDetailBean, GenssInitBean genssInitBean, String vodPwd, String vodId);

    void onDestroy();

    void onPause(boolean flag);

    void onResume(boolean flag);

    void pauseOrResume(boolean pause);

    void releaseVod(PcPlayerView pcPlayerView);
}
