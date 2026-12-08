package com.zxy.video.danmuku;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.zhixueyun.commonlib.view.MarqueeView;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.impl.SingleDanmuParser;
import com.zxy.video.danmuku.ui.widget.DanmakuView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmuView {
    public static final int ALL = 3;
    public static final int DANMU = 1;
    public static final int MAR = 0;
    public static final int NONE = 2;
    private String content;
    private final Context context;
    private int curtype;
    private Runnable danmurunnable;
    private final View inflate;
    private DanmakuContext mContext;
    private SingleDanmuParser mParser;
    private final ViewGroup mRootView;
    private RelativeLayout marqueeWrapper;
    private int per;
    private DanmakuView videoDanmuview;
    private MarqueeView videoMarqueeTv;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.DanmuView$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ DanmuView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DanmuView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmuView(ViewGroup rootView, Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuView access$000(DanmuView danmuView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ String access$100(DanmuView danmuView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SingleDanmuParser access$200(DanmuView danmuView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Runnable access$300(DanmuView danmuView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$400(DanmuView danmuView) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void initView(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void display(String content, int type) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void displayDanmuOrNot(String content, boolean display) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void displayMarOrNot(String content, boolean display) {
    }

    /* JADX WARN: Invalid debug info offset */
    public View getInflate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void pause() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void resume() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void stop() {
    }
}
