package com.zxy.gensee.business.live;

import android.app.Activity;
import android.content.res.Configuration;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeMessagerInter;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.bean.RxGenseeBean;
import com.zxy.gensee.business.live.impl.PcLiveOptionInter;
import com.zxy.gensee.business.live.impl.VodImpl;
import com.zxy.gensee.business.live.view.PcPlayerView;
import io.reactivex.ObservableEmitter;
import org.json.JSONArray;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class GenseeBusinessImpl implements LiveGenseeBusinessInter {
    private GenseeDetailBean genseeDetailBean;
    private GenssInitBean genssInitBean;
    private VodImpl gsVodController;
    boolean intoMobilePublish;
    private LiveGenseeMessagerInter liveMessager;
    private Activity mActivity;
    private PcLiveOptionInter pcLiveOptionInter;
    private PcPlayerView pcPlayerView;

    static {
        C.i(33554535);
    }

    /* JADX WARN: Invalid debug info offset */
    public GenseeBusinessImpl(LiveGenseeMessagerInter liveMessager) {
    }

    private native void appPublish();

    private native Runnable applive();

    static /* synthetic */ void lambda$appPublish$24(String string2) {
    }

    static /* synthetic */ void lambda$appPublish$25(String string) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void lambda$null$2(final ObservableEmitter emitter, String detailString) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void lambda$null$4(final ObservableEmitter emitter, String islecture) {
    }

    static /* synthetic */ void lambda$onResume$1(String string) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean lambda$startLivePlanB$10(RxGenseeBean rxGenseeBean) throws Exception {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean lambda$startLivePlanB$12(RxGenseeBean rxGenseeBean) throws Exception {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean lambda$startLivePlanB$14(RxGenseeBean rxGenseeBean) throws Exception {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ RxGenseeBean lambda$startLivePlanB$6(GenssInitBean genssInitBean, GenseeDetailBean genseeDetailBean, Boolean aBoolean) throws Exception {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean lambda$startLivePlanB$8(RxGenseeBean rxGenseeBean) throws Exception {
        return false;
    }

    private native Runnable mobilePublishAction();

    /* JADX WARN: Invalid debug info offset */
    private void parseInitBean(JSONArray args) {
    }

    private native Runnable pclive();

    private native void startLivePlanB();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void chatLive(String one, String two) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void getCollect(boolean collect) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void hideDoc(boolean show) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void initialize(Activity activity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$appPublish$23$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$applive$17$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$initialize$0$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$mobilePublishAction$22$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$16$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$18$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$20$GenseeBusinessImpl(String action) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$null$21$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$pclive$19$GenseeBusinessImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$11$GenseeBusinessImpl(RxGenseeBean rxGenseeBean) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$13$GenseeBusinessImpl(RxGenseeBean rxGenseeBean) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$15$GenseeBusinessImpl(RxGenseeBean rxGenseeBean) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$3$GenseeBusinessImpl(ObservableEmitter emitter) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$5$GenseeBusinessImpl(ObservableEmitter emitter) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$7$GenseeBusinessImpl(RxGenseeBean rxGenseeBean) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$startLivePlanB$9$GenseeBusinessImpl(RxGenseeBean rxGenseeBean) throws Exception {
    }

    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public native void leaveLive();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void onConfigurationChanged(Configuration newConfig) {
    }

    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public native void onDestroy();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void onPause(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void onResume(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void qaLive(String content) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0015
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void startLive(java.lang.String r3) {
        /*
            r2 = this;
            return
        L21:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.gensee.business.live.GenseeBusinessImpl.startLive(java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void toast(String content) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter
    public void vod(Activity activity, String vodPwd, String vodId) {
    }
}
