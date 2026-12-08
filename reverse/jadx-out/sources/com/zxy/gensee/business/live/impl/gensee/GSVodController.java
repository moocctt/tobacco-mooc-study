package com.zxy.gensee.business.live.impl.gensee;

import android.app.Activity;
import android.widget.SeekBar;
import com.gensee.entity.BroadCastMsg;
import com.gensee.entity.ChatMsg;
import com.gensee.entity.DocInfo;
import com.gensee.entity.QAMsg;
import com.gensee.entity.VodObject;
import com.gensee.media.GSOLPlayer;
import com.gensee.media.VODPlayer;
import com.gensee.vod.VodSite;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.impl.VodImpl;
import com.zxy.gensee.business.live.view.PcPlayerView;
import java.util.List;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class GSVodController implements VodSite.OnVodListener, GSOLPlayer.OnOLPlayListener, VodImpl {
    private static final String TAG = "GSVodController";
    private int duration;
    private GenssInitBean genssInitBean;
    private long lastVodReleaseTime;
    Activity mActivity;
    PcPlayerView mPcPlayerView;
    private int pos;
    private VODPlayer vodPlayer;
    private VodSite vodSite;

    static {
        C.i(33554539);
    }

    /* JADX WARN: Invalid debug info offset */
    public GSVodController(Activity activity, PcPlayerView pcPlayerView) {
    }

    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public void chatMsg(String msg) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public long getDuration() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public void initVod(GenseeDetailBean genseeDetailBean, GenssInitBean genssInitBean, String vodPwd, String vodId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$initVod$0$GSVodController(final GenseeDetailBean genseeDetailBean, final GenssInitBean genssInitBean, final String vodPwd, final String vodId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$playVod$1$GSVodController(SeekBar seekBar) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onAudioLevel(int i) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onBroadCastMsg(List<BroadCastMsg> list) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onCaching(boolean b) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onChat(List<ChatMsg> list) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onChatCensor(String s, String s1) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.vod.OnVodChatListener
    public void onChatHistory(String s, List<ChatMsg> list, int i, boolean b) {
    }

    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public native void onDestroy();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onDocInfo(List<DocInfo> list) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onError(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onInit(int i, boolean b, int i1, List<DocInfo> list) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onLayoutSet(int i, int i1) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onPageSize(int i, int i1, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public void onPause(boolean multitasking) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public native void onPlayPause();

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public native void onPlayResume();

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public native void onPlayStop();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onPosition(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.vod.VodSite.OnVodListener
    public void onQaHistory(String s, List<QAMsg> list, int i, boolean b) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onRecordInfo(long l, long l1, long l2) {
    }

    public native void onRelease();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public void onResume(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onSeek(int i) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public void onVideoSize(int i, int i1, int i2) {
    }

    @Override // com.gensee.media.GSOLPlayer.OnOLPlayListener
    public native void onVideoStart();

    @Override // com.gensee.vod.VodSite.OnVodListener
    public void onVodDetail(VodObject vodObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.vod.VodSite.OnVodListener
    public void onVodErr(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.gensee.vod.VodSite.OnVodListener
    public void onVodObject(String s) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public void pauseOrResume(boolean vodIsPlaying) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void playVod(String id) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.gensee.business.live.impl.VodImpl
    public void releaseVod(PcPlayerView pcPlayerView) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public synchronized void sendVodChat(com.gensee.entity.ChatMsg r7) {
        /*
            r6 = this;
            return
        L37:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.gensee.business.live.impl.gensee.GSVodController.sendVodChat(com.gensee.entity.ChatMsg):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void sendVodHisChat(String vodId, List<ChatMsg> list, int index, boolean more) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void sendVodHisQa(String vodId, List<QAMsg> list, int index, boolean more) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public synchronized void sendVodQa(com.gensee.entity.QAMsg r4) {
        /*
            r3 = this;
            return
        L49:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.gensee.business.live.impl.gensee.GSVodController.sendVodQa(com.gensee.entity.QAMsg):void");
    }
}
