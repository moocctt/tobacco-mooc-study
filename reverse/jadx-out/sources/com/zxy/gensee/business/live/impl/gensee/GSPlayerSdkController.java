package com.zxy.gensee.business.live.impl.gensee;

import android.app.Activity;
import com.gensee.entity.ChatMsg;
import com.gensee.player.Player;
import com.gensee.qa.QaQuestion;
import com.gensee.routine.UserInfo;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.impl.BasePcLiveOption;
import com.zxy.gensee.business.live.impl.PlayerChatListener;
import com.zxy.gensee.business.live.impl.PlayerQaListener;
import com.zxy.gensee.business.live.impl.gensee.implement.PlayerListenerImpl;
import com.zxy.gensee.business.live.view.PcPlayerView;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class GSPlayerSdkController extends BasePcLiveOption {
    private boolean docIsEmpty;
    GenssInitBean mGenssInitBean;
    private Activity mLivePlugin;
    PcPlayerView mPcPlayerView;
    private Player mPlayer;
    PlayerChatListener playerChatListener;
    PlayerListenerImpl playerListener;
    PlayerQaListener playerQaListener;

    static {
        C.i(33554537);
    }

    /* JADX WARN: Invalid debug info offset */
    public GSPlayerSdkController(Activity livePlugin) {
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

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native boolean isDocsEmpty();

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$1$GSPlayerSdkController() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$3$GSPlayerSdkController() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$roomHanddown$4$GSPlayerSdkController(boolean b, int i, String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$roomHandup$2$GSPlayerSdkController(boolean b, int i, String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$start$0$GSPlayerSdkController(final GenssInitBean genssInitBean, final GenseeDetailBean genseeDetailBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void liveTip(String str) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void onDestroy();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onDocOpenOrCloes(boolean open) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onErr(int errCode) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onInited(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onPause(boolean multitasking) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void onRelease();

    /* JADX WARN: Invalid debug info offset */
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

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginAs(boolean flag) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginLop(boolean flag) {
    }

    @Override // com.zxy.gensee.business.live.impl.BasePcLiveOption, com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginVideo(boolean flag) {
    }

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
