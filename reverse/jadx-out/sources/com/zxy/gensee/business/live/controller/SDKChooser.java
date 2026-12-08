package com.zxy.gensee.business.live.controller;

import android.app.Activity;
import android.widget.RelativeLayout;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeMessagerInter;
import com.zxy.gensee.business.live.impl.LiveDocImpl;
import com.zxy.gensee.business.live.impl.LivePushVideoImpl;
import com.zxy.gensee.business.live.impl.LiveVideoImpl;
import com.zxy.gensee.business.live.impl.PcLiveOptionInter;
import com.zxy.gensee.business.live.impl.PushControllerImpl;
import com.zxy.gensee.business.live.impl.VodImpl;
import com.zxy.gensee.business.live.view.PcPlayerView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SDKChooser {
    public static final int GENSEE_SDK = 129;
    private int sdk;

    private static class Singleton {
        private static SDKChooser sdkChooser = new SDKChooser(null);

        /* JADX WARN: Invalid debug info offset */
        private Singleton() {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ SDKChooser access$100() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private SDKChooser() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* synthetic */ SDKChooser(AnonymousClass1 anonymousClass1) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static SDKChooser getInstance() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public LiveDocImpl getDocView(RelativeLayout root) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PcLiveOptionInter getLiveSDK(boolean isLecture, LiveGenseeMessagerInter livePlugin) {
        return null;
    }

    public PushControllerImpl getPushSDK() {
        return null;
    }

    public LivePushVideoImpl getPushView(RelativeLayout root) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public LiveVideoImpl getVideoView(RelativeLayout root, boolean isLive) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public VodImpl getVodSdk(Activity activity, PcPlayerView pcPlayerView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isGenseeSDK() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSdk(int sdk) {
    }
}
