package com.zxy.video.ijkvideo;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.zhixueyun.commonlib.view.CustomClickListener;
import com.zhixueyun.commonlib.watermask.IWaterMask;
import com.zxy.video.bean.VideoInitBean;
import com.zxy.video.bean.VideoRatioData;
import com.zxy.video.danmuku.DanmuView;
import com.zxy.video.impl.VideoPlayerListener;
import com.zxy.video.views.SpeedPopwindow;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VideoPlayerIJK extends FrameLayout {
    public static final int COMPLETE_STATE = 5;
    public static final int PAUSE_STATE = 1;
    public static final int PLAY_STATE = 2;
    public static final int PREPARE_STATE = 4;
    public static final int RELEASE_STATE = 7;
    public static final int SIZE_CHAGE_STATE = 3;
    public static final int START_STATE = 6;
    private BroadcastReceiver NetWorkReceiver;
    private String TAG;
    private boolean activated;
    private View big_play_btn;
    private FrameLayout.LayoutParams centerLayoutParams;
    private RelativeLayout controllerWrapper;
    private TextView curText;
    private DanmuView danmuView;
    private DisplayMetrics displayMetrics;
    private ImageView fullscreen;
    private Runnable getVideoWHBusiness;
    private String initSpeed;
    private boolean isCenter;
    private boolean isComplete;
    private boolean isCourse;
    private boolean isPorFull;
    private boolean isPorVideo;
    private boolean isReleased;
    private FrameLayout.LayoutParams landLayoutParams;
    private int lastIndex;
    private long lastPos;
    private float lastProgress;
    private int lastSpeedIndex;
    private VideoPlayerListener listener;
    private ProgressBar loadingBar;
    private Context mContext;
    private IMediaPlayer mMediaPlayer;
    private String mPath;
    private TimerTask mProgressAndTextTask;
    private Timer mTimer;
    private TextView maskTextView;
    private ImageView maskView;
    private boolean noVolume;
    private FrameLayout.LayoutParams normalLayoutParams;
    private ImageView playBtn;
    private FrameLayout.LayoutParams porVideoLayoutParams;
    private int porVideoWidth;
    private ProgressListener progressListener;
    private TextView ratioBtn;
    private List<VideoRatioData> ratioDatas;
    private RelativeLayout ratioView;
    private float scale;
    private SeekBar seekBar;
    private TextView speedBtn;
    private RelativeLayout speedChoiceView;
    private String[] speedDatas;
    private SpeedPopwindow speedPopwindow;
    private SurfaceView surfaceView;
    private ImageView thumbView;
    private Runnable timeRun;
    private LinearLayout topLayou;
    private TextView totalText;
    private VideoInitBean videoInitBean;
    private float videoSize;
    private ImageView videoback;
    private ImageView videochangeaudio;
    private ImageView volumebtn;
    private RelativeLayout wifiControllerWrapper;
    private View wifiTipBtn;
    private TextView wifiTipText;
    private RelativeLayout wifiTipWrapper;

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$1, reason: invalid class name */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$10, reason: invalid class name */
    class AnonymousClass10 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass10(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$11, reason: invalid class name */
    class AnonymousClass11 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass11(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$12, reason: invalid class name */
    class AnonymousClass12 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass12(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$13, reason: invalid class name */
    class AnonymousClass13 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass13(final VideoPlayerIJK this$0) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$14, reason: invalid class name */
    class AnonymousClass14 implements View.OnTouchListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass14(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$15, reason: invalid class name */
    class AnonymousClass15 implements View.OnTouchListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass15(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$16, reason: invalid class name */
    class AnonymousClass16 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass16(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$17, reason: invalid class name */
    class AnonymousClass17 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass17(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$18, reason: invalid class name */
    class AnonymousClass18 extends CustomClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass18(final VideoPlayerIJK this$0) {
        }

        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onFastClick(View v) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onSingleClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$19, reason: invalid class name */
    class AnonymousClass19 extends CustomClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass19(final VideoPlayerIJK this$0) {
        }

        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onFastClick(View v) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onSingleClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$2, reason: invalid class name */
    class AnonymousClass2 implements IWaterMask {
        final /* synthetic */ VideoPlayerIJK this$0;
        final /* synthetic */ VideoInitBean val$videoInitBean;

        /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ AnonymousClass2 this$1;
            final /* synthetic */ Bitmap val$bitmap;
            final /* synthetic */ float val$opacity;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final AnonymousClass2 this$1, final Bitmap val$opacity, final float val$bitmap) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }

        /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$2$2, reason: invalid class name and collision with other inner class name */
        class RunnableC01232 implements Runnable {
            final /* synthetic */ AnonymousClass2 this$1;
            final /* synthetic */ float val$opacity;
            final /* synthetic */ String val$text;

            /* JADX WARN: Invalid debug info offset */
            RunnableC01232(final AnonymousClass2 this$1, final String val$opacity, final float val$text) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final VideoPlayerIJK this$0, final VideoInitBean val$videoInitBean) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.watermask.IWaterMask
        public void danmuCallBack(String text, boolean displayDanmu, boolean displaymarquee) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.watermask.IWaterMask
        public void imgCallBack(final Bitmap bitmap, final float opacity) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.watermask.IWaterMask
        public void textCallBack(final String text, final float opacity) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$20, reason: invalid class name */
    class AnonymousClass20 extends CustomClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass20(final VideoPlayerIJK this$0) {
        }

        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onFastClick(View v) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onSingleClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$21, reason: invalid class name */
    class AnonymousClass21 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;
        final /* synthetic */ int val$optInt;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass21(final VideoPlayerIJK this$0, final int val$optInt) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$22, reason: invalid class name */
    class AnonymousClass22 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass22(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$23, reason: invalid class name */
    class AnonymousClass23 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass23(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$24, reason: invalid class name */
    class AnonymousClass24 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass24(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$25, reason: invalid class name */
    class AnonymousClass25 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass25(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$26, reason: invalid class name */
    class AnonymousClass26 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass26(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$27, reason: invalid class name */
    class AnonymousClass27 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass27(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$28, reason: invalid class name */
    class AnonymousClass28 implements Runnable {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass28(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass6(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$7, reason: invalid class name */
    class AnonymousClass7 extends TimerTask {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$7$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ AnonymousClass7 this$1;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final AnonymousClass7 this$1) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass7(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$8, reason: invalid class name */
    class AnonymousClass8 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass8(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.video.ijkvideo.VideoPlayerIJK$9, reason: invalid class name */
    class AnonymousClass9 implements View.OnClickListener {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass9(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    private class LmnSurfaceCallback implements SurfaceHolder.Callback {
        final /* synthetic */ VideoPlayerIJK this$0;

        /* JADX WARN: Invalid debug info offset */
        private LmnSurfaceCallback(final VideoPlayerIJK this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ LmnSurfaceCallback(VideoPlayerIJK videoPlayerIJK, AnonymousClass1 anonymousClass1) {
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
    }

    public interface ProgressListener {
        void fullScreen();

        void onComplete();

        void onPause();

        void onPlay();

        void onPlaying();

        void onPrepare();

        void onProgressCallback(long duration, long cur);

        void onStart();

        void videoBack();

        void videoChangeAudio();
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoPlayerIJK(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoPlayerIJK(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoPlayerIJK(Context context, AttributeSet attrs, int defStyleAttr) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ String access$000(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$100(VideoPlayerIJK videoPlayerIJK, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IMediaPlayer access$1000(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$1100(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$1200(VideoPlayerIJK videoPlayerIJK) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$1300(VideoPlayerIJK videoPlayerIJK) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$1302(VideoPlayerIJK videoPlayerIJK, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ RelativeLayout access$1400(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$1502(VideoPlayerIJK videoPlayerIJK, float f) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ List access$1600(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$1700(VideoPlayerIJK videoPlayerIJK, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$1800(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ProgressListener access$1900(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ImageView access$200(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$2000(VideoPlayerIJK videoPlayerIJK) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SeekBar access$2100(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$2200(VideoPlayerIJK videoPlayerIJK) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$2202(VideoPlayerIJK videoPlayerIJK, float f) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ String access$2300(VideoPlayerIJK videoPlayerIJK, float f) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$2400(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$2500(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$2700(VideoPlayerIJK videoPlayerIJK) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$2702(VideoPlayerIJK videoPlayerIJK, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$2800(VideoPlayerIJK videoPlayerIJK) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ FrameLayout.LayoutParams access$2900(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Context access$300(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ FrameLayout.LayoutParams access$3000(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$3100(VideoPlayerIJK videoPlayerIJK) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$3200(VideoPlayerIJK videoPlayerIJK) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$3202(VideoPlayerIJK videoPlayerIJK, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ImageView access$3300(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ FrameLayout.LayoutParams access$3400(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$3500(VideoPlayerIJK videoPlayerIJK) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$3600(VideoPlayerIJK videoPlayerIJK) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$3602(VideoPlayerIJK videoPlayerIJK, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ImageView access$3700(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$3800(VideoPlayerIJK videoPlayerIJK, View view) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ VideoInitBean access$3900(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$400(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SpeedPopwindow access$4002(VideoPlayerIJK videoPlayerIJK, SpeedPopwindow speedPopwindow) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$4102(VideoPlayerIJK videoPlayerIJK, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$4200(VideoPlayerIJK videoPlayerIJK) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$4300(VideoPlayerIJK videoPlayerIJK) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SurfaceView access$4400(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$4500(VideoPlayerIJK videoPlayerIJK) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$4502(VideoPlayerIJK videoPlayerIJK, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ImageView access$4600(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ProgressBar access$4700(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ RelativeLayout access$4800(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ImageView access$4900(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmuView access$500(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ View access$5000(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ String access$600(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ String access$602(VideoPlayerIJK videoPlayerIJK, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$700(VideoPlayerIJK videoPlayerIJK) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$702(VideoPlayerIJK videoPlayerIJK, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ RelativeLayout access$800(VideoPlayerIJK videoPlayerIJK) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$900(VideoPlayerIJK videoPlayerIJK) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$902(VideoPlayerIJK videoPlayerIJK, long j) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private void cancelTimer() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void clearScreen() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createControllerView() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createPlayer() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createRatioView() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createSpeedChoiceView() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createSurfaceView() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createVideoTitle() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void dispatchPlay() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void initVideoView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void load() {
        /*
            r2 = this;
            return
        L1b:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.ijkvideo.VideoPlayerIJK.load():void");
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
    private void ratioViewResize() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void speedViewResize() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void startPlay(String path) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void startTimer() {
    }

    /* JADX WARN: Invalid debug info offset */
    private String timerTranser(float time) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void videoTitleView(boolean isPort) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x007a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void wifiTipDisplay(boolean r6) {
        /*
            r5 = this;
            return
        Lc0:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.ijkvideo.VideoPlayerIJK.wifiTipDisplay(boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void display(final int optInt) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void fullScreen(Activity pActivity) {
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
    protected void initState() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean isPlaying() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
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
    protected void prepareState() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void preparedState() {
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
    public void setLastPos(long lastPos) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLayout(boolean isCenter) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setProgressListener(ProgressListener listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVideoPath(final VideoInitBean videoInitBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void smallScreen(Activity pActivity) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void start() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void stateMachine(int code) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void stop() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void videoDisplay(boolean popupShare) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void wifiTip(boolean flag) {
    }
}
