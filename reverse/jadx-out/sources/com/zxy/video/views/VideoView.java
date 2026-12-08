package com.zxy.video.views;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.zhixueyun.commonlib.watermask.IWaterMask;
import com.zxy.video.ZXYVideoPlayer;
import com.zxy.video.bean.VideoInitBean;
import com.zxy.video.bean.VideoRatioData;
import com.zxy.video.danmuku.DanmuView;
import com.zxy.video.impl.TouchListenerImpl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VideoView extends FrameLayout implements SurfaceHolder.Callback, IWaterMask, TouchListenerImpl {
    private FrameLayout.LayoutParams centerLayoutParams;
    private DanmuView danmuView;
    private DisplayMetrics displayMetrics;
    private boolean dragFlag;
    private GestureDialogManager gestureDialogManager;
    private Runnable getVideoWHBusiness;
    private boolean isCenter;
    private boolean isComplete;
    private boolean isCourse;
    private boolean isPorFull;
    private boolean isPorVideo;
    private boolean isReleased;
    private FrameLayout.LayoutParams landLayoutParams;
    private long lastPos;
    private Context mContext;
    private boolean noVolume;
    private FrameLayout.LayoutParams normalLayoutParams;
    private FrameLayout.LayoutParams porVideoLayoutParams;
    private int porVideoWidth;
    private RatioView ratioView;
    private float scale;
    private SpeedChoiceView speedChoiceView;
    private SpeedPopwindow speedPopwindow;
    private StateChangeView stateChangeView;
    private SurfaceView surfaceView;
    private Runnable timeRun;
    private VideoConView videoConView;
    private VideoInitBean videoInitBean;
    private float videoSize;
    private VideoTitleView videoTitleView;
    private WifiTipView wifiTipView;
    private ZXYVideoPlayer zxyVideoPlayer;

    /* JADX INFO: renamed from: com.zxy.video.views.VideoView$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ VideoView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final VideoView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoView(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoView(Context context, AttributeSet attrs, int defStyleAttr) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SurfaceView access$000(VideoView videoView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ZXYVideoPlayer access$100(VideoView videoView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$202(VideoView videoView, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Context access$300(VideoView videoView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$402(VideoView videoView, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$500(VideoView videoView) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$600(VideoView videoView) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void clearScreen() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createControllerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createSurfaceView() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void dragEnd() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void initVideoView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void optionBtn(View view) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void porFullSurface() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void porNormalSurface() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void completeState() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.watermask.IWaterMask
    public void danmuCallBack(String text, boolean displayDanmu, boolean displaymarquee) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void doubleTip() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void fullScreen(Activity pActivity) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void gestureEnd() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void gestureStart() {
    }

    /* JADX WARN: Invalid debug info offset */
    public Runnable getGetVideoWHBusiness() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public long getLastPos() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    public SurfaceView getSurfaceView() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoInitBean getVideoInitBean() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void horizontalScroll(boolean left) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void horizontalScrollQuit() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void horizontalScrolled(boolean scrolled) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.watermask.IWaterMask
    public void imgCallBack(final Bitmap bitmap, final float opacity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void initState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isComplete() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void judgeNetWork() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$completeState$0$VideoView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$imgCallBack$1$VideoView(final Bitmap bitmap, final float opacity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$optionBtn$3$VideoView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$porFullSurface$4$VideoView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$porNormalSurface$5$VideoView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$textCallBack$2$VideoView(final String text, final float opacity) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void leftLongPress() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void leftVerticalScroll(boolean up) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onBigPlayBtn() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onFullBtn() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onPlayBtn() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onRatioBtn() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onRatioSet(VideoRatioData videoRatioData) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onSeekTo() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onSeekTo(long progress) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onSpeedBtn() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onSpeedSet(String initSpeed) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onTitleAudioChange() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onTitleBack() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onTouchJudge(View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onVolumeBtn() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onWifiTipSet() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void pauseState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void playState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void prepareState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void preparedState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void releaseState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resetProgress() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void rightLongPress() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void rightVerticalScroll(boolean up) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setComplete(boolean complete) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setCurSpeed() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLastPos(long lastPos) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLayout(boolean isCenter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setProgress(float progress, float total) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setRatioText(String name) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setStateViewText(String text) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVolumebtnBitmap() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setZxyVideoPlayer(ZXYVideoPlayer zxyVideoPlayer) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void smallScreen(Activity pActivity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void start(VideoInitBean videoInitBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void startImgState(int state, String cover) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zhixueyun.commonlib.watermask.IWaterMask
    public void textCallBack(final String text, final float opacity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void videoDisplay(boolean popupShare) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean videoViewIfInited() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void wifiTipDisplay(boolean flag) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.TouchListenerImpl
    public void zoomScreen(boolean magnify) {
    }
}
