package com.zxy.video.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.v7.widget.AppCompatSeekBar;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.zhixueyun.commonlib.view.CustomClickListener;
import com.zxy.video.impl.TouchListenerImpl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VideoConView {
    private View big_play_btn;
    private TouchViews controllerWrapper;
    private TextView curText;
    private ImageView fullscreen;
    private float lastProgress;
    private ProgressBar loadingBar;
    private Context mContext;
    private TextView maskTextView;
    private ImageView maskView;
    private ImageView playBtn;
    private TextView ratioBtn;
    private VideoView root;
    private float scale;
    private AppCompatSeekBar seekBar;
    private TextView speedBtn;
    private ImageView startImg;
    private ImageView thumbView;
    private LinearLayout topLayou;
    private TextView totalText;
    private ImageView volumebtn;

    /* JADX INFO: renamed from: com.zxy.video.views.VideoConView$1, reason: invalid class name */
    class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ VideoConView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final VideoConView this$0) {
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

    /* JADX INFO: renamed from: com.zxy.video.views.VideoConView$2, reason: invalid class name */
    class AnonymousClass2 extends CustomClickListener {
        final /* synthetic */ VideoConView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final VideoConView this$0) {
        }

        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onFastClick(View v) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.view.CustomClickListener
        protected void onSingleClick(View v) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoConView(VideoView root, Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ VideoView access$000(VideoConView videoConView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private String timerTranser(float time) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public RelativeLayout getControllerWrapper() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ImageView getFullscreen() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ProgressBar getLoadingBar() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public float getProgress() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    public TextView getRatioBtn() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public TextView getSpeedBtn() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ImageView getThumbView() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void init(TouchListenerImpl touchListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void initState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$init$0$VideoConView(View view) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$init$1$VideoConView(View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$init$2$VideoConView(View view) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$init$3$VideoConView(View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$init$4$VideoConView(View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ boolean lambda$init$5$VideoConView(View v, MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$initState$6$VideoConView() {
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
    public void releaseState() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resetProgress() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDefaultVolumebtnBitmap() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setMaskBitmap(Bitmap bitmap, float opacity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setMaskText(String text, float opacity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setProgress(float progress, float total, boolean isComplete) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSpeedText(String initSpeed) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVolumeImageBitmap(Bitmap bitmap) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void statImgState(int state, String url) {
    }
}
