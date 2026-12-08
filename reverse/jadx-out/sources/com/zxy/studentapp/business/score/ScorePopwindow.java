package com.zxy.studentapp.business.score;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ScorePopwindow implements ScoreController.ScoreCallback {
    private Context context;
    private boolean isScan;
    private View line;
    private RatingBar ratingbar;
    private final ScoreController scoreController;
    private RelativeLayout scorecontent;
    private TextView scoredigtal;
    private TextView scoreleftbtn;
    private TextView scorerightbtn;
    private TextView title;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.score.ScorePopwindow$1, reason: invalid class name */
    class AnonymousClass1 implements RatingBar.OnRatingBarChangeListener {
        final /* synthetic */ ScorePopwindow this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final ScorePopwindow this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.score.ScorePopwindow$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ ScorePopwindow this$0;
        final /* synthetic */ boolean val$isGet;
        final /* synthetic */ ScoreResultBean val$scoreResultBean;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final ScorePopwindow this$0, final boolean val$scoreResultBean, final ScoreResultBean val$isGet) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public ScorePopwindow(Context context, View archor, String info) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$000(ScorePopwindow scorePopwindow) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$100(ScorePopwindow scorePopwindow) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ RatingBar access$200(ScorePopwindow scorePopwindow) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ TextView access$300(ScorePopwindow scorePopwindow) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$402(ScorePopwindow scorePopwindow, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ScoreController access$500(ScorePopwindow scorePopwindow) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void lambda$new$0(final PopupWindow popupWindow, View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.score.ScoreController.ScoreCallback
    public void callback(boolean isGet, ScoreResultBean scoreResultBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$new$1$ScorePopwindow(final PopupWindow popupWindow, View v) {
    }
}
