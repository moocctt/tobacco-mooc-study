package com.zxy.gensee.impl;

import android.content.Context;
import com.gensee.room.RtSimpleImpl;
import com.gensee.routine.State;
import com.gensee.routine.UserInfo;
import com.zxy.gensee.inter.PlayerInter;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class RtImpl extends RtSimpleImpl {
    private String TAG;
    private PlayerInter mPlayerInter;

    /* JADX INFO: renamed from: com.zxy.gensee.impl.RtImpl$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ RtImpl this$0;
        final /* synthetic */ int val$result;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final RtImpl this$0, final int val$result) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.gensee.impl.RtImpl$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ RtImpl this$0;
        final /* synthetic */ int val$reason;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final RtImpl this$0, final int val$reason) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public RtImpl(PlayerInter playerInter) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ PlayerInter access$000(RtImpl rtImpl) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.callback.IRoomCallBack, com.gensee.callback.IAudioCallBack
    public Context onGetContext() {
        return null;
    }

    @Override // com.gensee.callback.IRoomCallBack
    public void onJoin(boolean result) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl
    protected void onRelease(final int reason) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IRoomCallBack
    public void onRoomJoin(final int result, final UserInfo self, boolean svrFailover) {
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

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IVideoCallBack
    public void onVideoCameraClosed() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl, com.gensee.callback.IVideoCallBack
    public void onVideoCameraOpened() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl
    protected void onVideoEnd() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.room.RtSimpleImpl
    protected void onVideoStart() {
    }
}
