package com.zxy.gensee.business.live.impl.gensee;

import android.app.Activity;
import com.gensee.entity.ChatMsg;
import com.gensee.entity.InitParam;
import com.gensee.net.RtComp;
import com.gensee.qa.QaQuestion;
import com.gensee.room.RtSdk;
import com.gensee.routine.UserInfo;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeMessagerInter;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.controller.RequestController;
import com.zxy.gensee.business.live.impl.BasePcLiveOption;
import com.zxy.gensee.business.live.impl.gensee.implement.RtNewImpl;
import com.zxy.gensee.business.live.view.PcPlayerView;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class GSRtsdkController extends BasePcLiveOption {
    private final Activity mActivity;
    GenssInitBean mGenssInitBean;
    private InitParam mInitParam;
    private LiveGenseeMessagerInter mLivePlugin;
    PcPlayerView mPcPlayerView;
    private RtNewImpl mRt;
    private RtSdk mRtSdk;
    private RequestController requestContro;
    private RtComp rtComp;
    private UserInfo self;

    static {
        C.i(33554538);
    }

    /* JADX WARN: Invalid debug info offset */
    public GSRtsdkController(LiveGenseeMessagerInter livePlugin) {
    }

    /* JADX WARN: Invalid debug info offset */
    private String getErrMsg(int errCode) {
        return null;
    }

    static /* synthetic */ void lambda$onRelease$6(boolean b, int i, String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void cameraLive(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void chatLive(ChatMsg chatMsg) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void closeMic();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void getQAInfo(QaQuestion qaQuestion, int i) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void hideDoc();

    /* JADX WARN: Invalid debug info offset */
    public void initPcPublishParams(GenseeDetailBean msg) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native boolean isDocsEmpty();

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$1$GSRtsdkController() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$3$GSRtsdkController() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$onErr$5$GSRtsdkController(final int errCode) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$roomHanddown$4$GSRtsdkController(boolean b, int i, String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$roomHandup$2$GSRtsdkController(boolean b, int i, String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$start$0$GSRtsdkController(final GenssInitBean genssInitBean, final GenseeDetailBean genseeDetailBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void liveTip(String str) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void onDestroy();

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onDocOpenOrCloes(boolean open) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onErr(int errCode) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onInited(String str) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onPause(boolean multitasking) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void onRelease();

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onResume(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void qaAddLive(String question) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void refreshUI();

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void roomHanddown();

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void roomHandup();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginAs(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginLop(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginVideo(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setSelf(UserInfo userInfo) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void showDoc();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void start(GenssInitBean genssInitBean, GenseeDetailBean genseeDetailBean, PcPlayerView playerView) {
    }
}
