package com.zxy.studentapp.business.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SharePopupWindow implements View.OnClickListener, UpdateCallback {
    private View archor;
    private Context context;
    private ImageView iconcollect;
    private Activity mActivity;
    private PopupWindow popupWindow;
    private ShareController shareController;
    private LinearLayout wrapper;

    /* JADX WARN: Invalid debug info offset */
    public SharePopupWindow(Activity context, View archor, boolean isFenxiang) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.share.UpdateCallback
    public void dispatchShareFen() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$onClick$0$SharePopupWindow() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$updataCollectView$1$SharePopupWindow(final boolean isCollected) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onNewIntent(Intent intent) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.share.UpdateCallback
    public void updataCollectView(final boolean isCollected) {
    }
}
