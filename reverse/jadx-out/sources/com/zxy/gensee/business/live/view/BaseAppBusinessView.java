package com.zxy.gensee.business.live.view;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class BaseAppBusinessView {
    protected Activity activity;
    private RelativeLayout baseView;
    protected View contentView;
    private final RelativeLayout videoView;

    /* JADX WARN: Invalid debug info offset */
    public BaseAppBusinessView(Activity context) {
    }

    protected abstract void addContentView(RelativeLayout videoView);

    /* JADX WARN: Invalid debug info offset */
    public View provideView() {
        return null;
    }
}
