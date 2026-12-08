package com.zxy.video;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceHolder;
import com.zxy.video.bean.VideoInitBean;
import com.zxy.video.bean.VideoSize;
import com.zxy.video.impl.ToJsProgressListener;
import com.zxy.video.impl.VideoBusinessDbCb;
import com.zxy.video.impl.VideoModule;
import com.zxy.video.views.GestureDialogManager;
import com.zxy.video.views.VideoView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ZXYVideoPlayer {
    private boolean activated;
    private float brightness;
    boolean falg;
    private boolean genstureSpeedFlag;
    private Handler handler;
    private AudioManager mAudioManager;
    private Context mContext;
    private NetWorkReceiver netWorkReceiver;
    private ToJsProgressListener progressListener;
    private final ProgressTimer progressTimer;
    private boolean reduceprogressFlag;
    private VideoBusinessDbCb videoBusinessDbCb;
    private VideoInitBean videoInitBean;
    private VideoModule videoModule;
    private VideoView videoView;
    private int videoprogress;
    private float volumeness;

    /* JADX INFO: renamed from: com.zxy.video.ZXYVideoPlayer$1, reason: invalid class name */
    class AnonymousClass1 extends Handler {
        final /* synthetic */ ZXYVideoPlayer this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final ZXYVideoPlayer this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public ZXYVideoPlayer(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$000(ZXYVideoPlayer zXYVideoPlayer) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Handler access$100(ZXYVideoPlayer zXYVideoPlayer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void cancelTimer() {
    }

    /* JADX WARN: Invalid debug info offset */
    private long getSeekProgress() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private void startTimer() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void adjustBright(boolean up, GestureDialogManager gestureDialogManager) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void adjustProgress(boolean left) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void adjustSpeed(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void adjustVolume(boolean up, GestureDialogManager gestureDialogManager) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void clearSpeedBusiness() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void dispatchPlay() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void display(final int optInt) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void doubleTip() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void fullScreen() {
    }

    /* JADX WARN: Invalid debug info offset */
    public long getCurrentPosition() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public long getDuration() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoInitBean getVideoInitBean() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoSize getVideoSize() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoView getVideoView() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void initGesture() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void initState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isPlaying() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$display$0$ZXYVideoPlayer(final int optInt) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$stateMachine$1$ZXYVideoPlayer() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void load() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void pause() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void pauseState() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void playState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean playerIdinited() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void prepareState() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void preparedState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void progressCommit() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void seekTo(long l) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDataBaseCallBack(VideoBusinessDbCb callBack) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDisplay(SurfaceHolder holder) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setFistUse(boolean b, String userid) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLastPos(long lastPos) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLayout(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setProgressListener(ToJsProgressListener listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVideoPath(final VideoInitBean videoInitBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVideoSpeed(String initSpeed) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVisibility(int visible) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVolume(int left, int right) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void start() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void startPlay(String path, boolean falg) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0018
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void startup(com.zxy.video.bean.VideoInitBean r6) {
        /*
            r5 = this;
            return
        L2c:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.ZXYVideoPlayer.startup(com.zxy.video.bean.VideoInitBean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void stateMachine(int code) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void stop() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void useadjustProgress(boolean scrolled) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void videoBack() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void videoChangeAudio() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void zoomScreen(boolean magnify) {
    }
}
