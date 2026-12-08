package com.zxy.studentapp.business.epub.activity;

import android.app.Activity;
import android.os.Bundle;
import com.zxy.studentapp.common.bean.MediaPlayBean;
import com.zxy.studentapp.common.view.BaseLoadDialog;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class MediaBaseActivity extends Activity {
    public BaseLoadDialog loadDialog;

    public abstract long getInTime();

    public abstract MediaPlayBean getMediaPlayBean();

    public abstract float getProgress();

    public abstract int getVideoViewCurrentPosition();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        createDialog();
        requestWindowFeature(1);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    public void createDialog() {
        BaseLoadDialog baseLoadDialog = new BaseLoadDialog();
        this.loadDialog = baseLoadDialog;
        baseLoadDialog.createLoadDialog(this);
    }
}
