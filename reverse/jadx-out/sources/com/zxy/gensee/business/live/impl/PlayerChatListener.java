package com.zxy.gensee.business.live.impl;

import android.app.Activity;
import com.gensee.entity.ChatMsg;
import com.gensee.player.OnChatListener;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class PlayerChatListener implements OnChatListener {
    private final Activity mActivity;
    private PcLiveOptionInter mPcLiveOptionInter;

    /* JADX WARN: Invalid debug info offset */
    public PlayerChatListener(Activity activity, PcLiveOptionInter pcLiveOptionInter) {
    }

    @Override // com.gensee.player.OnChatListener
    public void onChatWithPerson(ChatMsg chatMsg) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.player.OnChatListener
    public void onChatWithPublic(ChatMsg chatMsg) {
    }

    @Override // com.gensee.player.OnChatListener
    public void onChatcensor(String s, String s1) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.player.OnChatListener
    public void onMute(boolean b) {
    }

    @Override // com.gensee.player.OnChatListener
    public void onPublish(boolean b) {
    }

    @Override // com.gensee.player.OnChatListener
    public void onReconnection() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.player.OnChatListener
    public void onRoomMute(boolean b) {
    }

    @Override // com.gensee.player.OnChatListener
    public void onStuPriChat(boolean b) {
    }
}
