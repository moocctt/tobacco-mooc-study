package com.zxy.gensee.business.live.impl;

import com.gensee.entity.ChatMsg;
import com.gensee.qa.QaQuestion;
import com.gensee.routine.UserInfo;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.view.PcPlayerView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface PcLiveOptionInter {
    void cameraLive(boolean flag);

    void chatLive(ChatMsg chatMsg);

    void closeMic();

    void getChatInfo(UserInfo userInfo, String msg, String richMsg, long timeStamp);

    void getQAInfo(QaQuestion qaQuestion, int i);

    void hideDoc();

    boolean isDocsEmpty();

    void liveTip(String str);

    void onAllChatEnable(boolean enable);

    void onAllQaEnable(boolean enable);

    void onChatEnable(boolean enable);

    void onDestroy();

    void onDocOpenOrCloes(boolean open);

    void onErr(int errCode);

    void onInited(String str);

    void onPause(boolean multitasking);

    void onQaEnable(boolean enable);

    void onRelease();

    void onResume(boolean multitasking);

    void qaAddLive(String question);

    void refreshUI();

    void roomHanddown();

    void roomHandup();

    void setOriginAs(boolean flag);

    void setOriginLop(boolean flag);

    void setOriginVideo(boolean flag);

    void setSelf(UserInfo userInfo);

    void showDoc();

    void start(GenssInitBean genssInitBean, GenseeDetailBean genseeDetailBean, PcPlayerView playerView);
}
