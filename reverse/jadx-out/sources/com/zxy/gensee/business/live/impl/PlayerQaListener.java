package com.zxy.gensee.business.live.impl;

import android.app.Activity;
import com.gensee.player.OnQaListener;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class PlayerQaListener implements OnQaListener {
    private final Activity mActivity;
    private PcLiveOptionInter mPcLiveOptionInter;

    /* JADX WARN: Invalid debug info offset */
    public PlayerQaListener(Activity activity, PcLiveOptionInter pcLiveOptionInter) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.player.OnQaListener
    public void onQa(String questionId, String question, String questionOwner, String answerId, String answer, String answerOwner, int questionTime, int answerTime, long qaOwnerId, boolean isCancel) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.player.OnQaListener
    public void onQaMute(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.player.OnQaListener
    public void onRoomMute(boolean b) {
    }
}
