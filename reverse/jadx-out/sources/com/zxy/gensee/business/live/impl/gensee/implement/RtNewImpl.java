package com.zxy.gensee.business.live.impl.gensee.implement;

import android.app.Activity;
import android.content.Context;
import com.gensee.callback.IChatCallBack;
import com.gensee.callback.IDocCallBack;
import com.gensee.callback.IQACallback;
import com.gensee.entity.ChatMsg;
import com.gensee.net.RtComp;
import com.gensee.pdu.AbsAnno;
import com.gensee.pdu.PduDoc;
import com.gensee.pdu.PduPage;
import com.gensee.qa.QaQuestion;
import com.gensee.room.RtSimpleImpl;
import com.gensee.routine.LiveodItem;
import com.gensee.routine.State;
import com.gensee.routine.UserInfo;
import com.zxy.gensee.business.live.impl.PcLiveOptionInter;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class RtNewImpl extends RtSimpleImpl implements IChatCallBack, IDocCallBack, IQACallback, RtComp.Callback {
    private Activity mContext;
    private PcLiveOptionInter mPcLiveOptionInter;

    /* JADX WARN: Invalid debug info offset */
    public RtNewImpl(Activity context, PcLiveOptionInter pcLiveOptionInter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$onRelease$1$RtNewImpl(final int reason) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$onRoomJoin$0$RtNewImpl(final int result) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IAsCallBack
    public void onAsBegin(long owner) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IAsCallBack
    public void onAsData(byte[] bytes, int i, int i1) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IAsCallBack
    public void onAsEnd() {
    }

    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IAsCallBack
    public void onAsJoinConfirm(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IAudioCallBack
    public void onAudioMicClosed() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IAudioCallBack
    public void onAudioMicOpened() {
    }

    @Override // com.gensee.callback.IChatCallBack
    public void onChatCensor(long l, String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.callback.IChatCallBack
    public void onChatEnable(boolean b) {
    }

    @Override // com.gensee.callback.IChatCallBack
    public void onChatJoinConfirm(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.callback.IChatCallBack
    public void onChatMessage(ChatMsg chatMsg) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IRoomCallBack
    public void onChatMode(int nChatMode) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocClosed(int i) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocGotoAnimation(int i, int i1, int i2) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocGotoPage(int i, int i1, int i2) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocJoinConfirm(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocOpened(PduDoc pduDoc) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocPageReady(int i, PduPage pduPage, byte[] bytes) {
    }

    @Override // com.gensee.callback.IDocCallBack
    public void onDocPageSize(int i, int i1) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent, com.gensee.pdu.AnnoAction
    public void onDocReceiveAnno(int i, int i1, AbsAnno absAnno) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent, com.gensee.pdu.AnnoAction
    public void onDocRemoveAnno(int i, int i1, long l) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocRename(int i, String s) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onDocSavedOnServer(int i, boolean b, boolean b1) {
    }

    @Override // com.gensee.callback.IDocCallBack
    public void onDocUploadStatus(int i, int i1) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.net.AbsRtAction.ErrCode
    public void onErr(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.callback.IRoomCallBack, com.gensee.callback.IAudioCallBack
    public Context onGetContext() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.net.RtComp.Callback
    public void onInited(String s) {
    }

    @Override // com.gensee.callback.IRoomCallBack
    public void onJoin(boolean b) {
    }

    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.ILodCallBack
    public void onLodFailed(String id) {
    }

    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.ILodCallBack
    public void onLodPause(LiveodItem liveodItem) {
    }

    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.ILodCallBack
    public void onLodSkip(LiveodItem liveodItem) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.ILodCallBack
    public void onLodStart(LiveodItem liveodItem) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.ILodCallBack
    public void onLodStop(LiveodItem liveodItem) {
    }

    @Override // com.gensee.routine.IRTEvent.IDocEvent
    public void onPageChanged(int i, int i1, int i2, int i3) {
    }

    @Override // com.gensee.callback.IQACallback
    public void onQaJoinConfirm(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.callback.IQACallback
    public void onQaQuestion(QaQuestion qaQuestion, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.callback.IQACallback
    public void onQaSettingUpdate(boolean b, boolean b1, boolean b2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl
    protected void onRelease(final int reason) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IRoomCallBack
    public void onRoomJoin(final int result, UserInfo self, boolean svrFailover) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IRoomCallBack
    public void onRoomLeave(int reason) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IRoomCallBack
    public void onRoomPublish(State s) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IVideoCallBack
    public void onVideoActived(UserInfo user, boolean bActived) {
    }

    @Override // com.gensee.room.RtSimpleImpl
    protected void onVideoEnd() {
    }

    @Override // com.gensee.room.RtSimpleImpl
    protected void onVideoStart() {
    }
}
