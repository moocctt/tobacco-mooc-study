package com.zxy.gensee.business.live.impl;

import com.gensee.entity.ChatMsg;
import com.gensee.qa.QaQuestion;
import com.gensee.routine.UserInfo;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.bean.QaAnserBean;
import com.zxy.gensee.business.live.bean.QaLiveBean;
import com.zxy.gensee.business.live.view.PcPlayerView;
import java.util.ArrayList;
import java.util.Map;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class BasePcLiveOption implements PcLiveOptionInter {
    Map<String, ArrayList<QaAnserBean>> questionMap;

    static {
        C.i(33554536);
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void cameraLive(boolean flag) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void chatLive(ChatMsg chatMsg) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void closeMic();

    /* JADX WARN: Invalid debug info offset */
    protected void genseeQaFilter(QaQuestion qaQuestion, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void getChatInfo(UserInfo userInfo, String msg, String richMsg, long timestamp) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void getQAInfo(QaQuestion qaQuestion, int i) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void hideDoc();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native boolean isDocsEmpty();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void liveTip(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onAllChatEnable(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onAllQaEnable(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onChatEnable(boolean enable) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void onDestroy();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onDocOpenOrCloes(boolean open) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onErr(int errCode) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onInited(String str) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onPause(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onQaEnable(boolean enable) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void onRelease();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void onResume(boolean multitasking) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void qaAddLive(String question) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void refreshUI();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void roomHanddown();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void roomHandup();

    /* JADX WARN: Invalid debug info offset */
    protected void sendQa(QaLiveBean bean) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void sendQaStatus(String strQuestionId, String s) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginAs(boolean flag) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginLop(boolean flag) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setOriginVideo(boolean flag) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void setSelf(UserInfo userInfo) {
    }

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public native void showDoc();

    @Override // com.zxy.gensee.business.live.impl.PcLiveOptionInter
    public void start(GenssInitBean genssInitBean, GenseeDetailBean genseeDetailBean, PcPlayerView playerView) {
    }
}
