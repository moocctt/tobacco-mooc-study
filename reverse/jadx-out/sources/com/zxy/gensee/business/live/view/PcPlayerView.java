package com.zxy.gensee.business.live.view;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.zxy.gensee.business.live.bean.GenseeDetailBean;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import com.zxy.gensee.business.live.impl.LiveDocImpl;
import com.zxy.gensee.business.live.impl.LiveVideoImpl;
import com.zxy.gensee.business.live.impl.PcLiveOptionInter;
import com.zxy.gensee.business.live.impl.VodImpl;
import com.zxy.gensee.business.live.impl.VodSeekListener;
import com.zxy.gensee.business.live.view.gensee.LiveDocView;
import com.zxy.gensee.business.live.view.gensee.LiveVideoView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class PcPlayerView implements View.OnClickListener {
    ImageView backView;
    ImageView bgImg;
    RelativeLayout bigArea;
    private RelativeLayout.LayoutParams bigNormallayoutParams;
    ImageView cancelImg;
    ImageView collectView;
    LiveDocImpl docView;
    ImageView fullImg;
    boolean handup;
    ImageView handupImg;
    private View inflaterView;
    private boolean isVod;
    private boolean isVodDocDis;
    private long lastVodReleaseTime;
    LinearLayout liveConView;
    private RelativeLayout.LayoutParams liveDocLayoutParams;
    private LiveDocView liveDocWrapper;
    private LiveVideoView liveVideoWrapper;
    private boolean local;
    private Activity mActivity;
    private PcLiveOptionInter mPcLiveOptionInter;
    private VodImpl mVodController;
    private TextView no_data_tip;
    private boolean origin;
    private boolean originAs;
    private boolean originLop;
    private boolean originVideo;
    RelativeLayout playerBaseView;
    private double scale;
    private int screenHeight;
    private int screenWidth;
    ImageView shareView;
    RelativeLayout smallArea;
    private boolean tabIndex;
    private Runnable timeRun;
    LiveVideoImpl videoView;
    private View vodConView;
    private TextView vodCurText;
    private RelativeLayout.LayoutParams vodDocLayoutParams;
    private ImageView vodFullView;
    public boolean vodIsPlaying;
    public boolean vodPauseByScreen;
    private SeekBar vodSeekbar;
    private ImageView vodStartView;
    private TextView vodTotalText;
    private RelativeLayout.LayoutParams vodVideoLayoutParams;

    /* JADX INFO: renamed from: com.zxy.gensee.business.live.view.PcPlayerView$1, reason: invalid class name */
    class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ PcPlayerView this$0;
        final /* synthetic */ VodSeekListener val$vodSeekListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final PcPlayerView this$0, final VodSeekListener val$vodSeekListener) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public PcPlayerView(Activity activity) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void initLayoutParams(GenssInitBean genssInitBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void initLiveLayoutParams(int topMaring) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void optionBtn(View view) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void showBtn(View view) {
    }

    /* JADX WARN: Invalid debug info offset */
    private String timerTranser(float time) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private synchronized void videoDispayRule(boolean r4, boolean r5) {
        /*
            r3 = this;
            return
        L53:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.gensee.business.live.view.PcPlayerView.videoDispayRule(boolean, boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void addGenseeView(boolean isLive) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void cameraLive(final boolean opened) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void getCollect(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    public LiveDocImpl getDocView() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public RelativeLayout getPlayerBaseView() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public LiveVideoImpl getVideoView() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void handup() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void handupImage(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void hideDoc(boolean empty) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void hidePlayer() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void initView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void initVodControllerView(VodSeekListener vodSeekListener, GenssInitBean genssInitBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isHandup() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void isVodDocDisplay(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$cameraLive$18$PcPlayerView(final boolean opened) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$getCollect$8$PcPlayerView(final boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$handupImage$17$PcPlayerView(final boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$hidePlayer$4$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$initVodControllerView$10$PcPlayerView(final GenssInitBean genssInitBean, final VodSeekListener vodSeekListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$onClick$3$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$optionBtn$12$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$optionDocVisible$9$PcPlayerView(final boolean hide, final boolean docsEmpty) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$optionFullScreen$5$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$releaseVodConView$11$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$resizeLiveLayoutParams$0$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$showPlayer$6$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$start$1$PcPlayerView(final PcLiveOptionInter pcLiveOptionInter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$start$7$PcPlayerView(final GenseeDetailBean genseeDetailBean, final GenssInitBean genssInitBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$videoStart$15$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$vodPause$14$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$vodPlaying$13$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$vodSeekTo$16$PcPlayerView(final int pos) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$vodViewStart$2$PcPlayerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onConfigurationChanged(Configuration configuration) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void optionDoc(final boolean hide, boolean docsEmpty) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void optionDocVisible(final boolean hide, boolean docsEmpty) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void optionFullScreen() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void reSizeTopMargin(float scale) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void refreshUI() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void releaseVod() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void releaseVodConView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resizeLiveLayoutParams() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resizeVodeLayoutParams() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOriginAs(boolean originAs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOriginLop(boolean originLop) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOriginVideo(boolean originVideo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVodController(VodImpl vodController) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showDoc(boolean isEmpty) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showPlayer() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void start(GenssInitBean genssInitBean, GenseeDetailBean genseeDetailBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void start(PcLiveOptionInter pcLiveOptionInter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void toast(String msg) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void videoStart() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void vodPause() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void vodPlaying() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void vodSeekTo(final int pos) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void vodViewStart() {
    }
}
