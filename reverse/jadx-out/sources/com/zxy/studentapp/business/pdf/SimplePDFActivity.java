package com.zxy.studentapp.business.pdf;

import android.content.Intent;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.zhixueyun.commonlib.utils.Util;
import com.zhixueyun.commonlib.view.share.Constants;
import com.zxy.studentapp.business.BaseActivity;
import com.zxy.studentapp.business.share.SharePopupWindow;
import es.voghdev.pdfviewpager.library.PDFViewPager;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SimplePDFActivity extends BaseActivity {
    public static PDFImpl pdfImpl;
    TextView pageTv;
    private PDFViewPager pdfViewPager;
    private SharePopupWindow popwindow;

    static {
        C.i(33554552);
    }

    private native void backBusiness();

    @Override // com.zxy.studentapp.business.BaseActivity
    protected native int getLayout();

    @Override // android.app.Activity
    protected native void onPause();

    @Override // android.app.Activity
    protected native void onRestart();

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.zxy.studentapp.business.BaseActivity
    protected void initContent() {
        this.titleView.getMoreView().setOnClickListener(new View.OnClickListener(this) { // from class: com.zxy.studentapp.business.pdf.-$$Lambda$SimplePDFActivity$twhi0QivB-JiN1VCsitFEBsYOUY
            public final /* synthetic */ SimplePDFActivity f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        this.titleView.getMoreView().setVisibility(Constants.needShare ? 0 : 4);
        this.titleView.getBackView().setOnClickListener(new View.OnClickListener(this) { // from class: com.zxy.studentapp.business.pdf.-$$Lambda$SimplePDFActivity$01FjqHfezajUZcxLbiS4mu4of-I
            public final /* synthetic */ SimplePDFActivity f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        this.pageTv.setText("1/1");
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("path");
            this.titleView.getTitleTv().setText(intent.getStringExtra("title"));
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            Util.checkoutFileWriteOn(stringExtra, new Util.CheckFileCallBack(this, stringExtra) { // from class: com.zxy.studentapp.business.pdf.SimplePDFActivity.1
                final /* synthetic */ SimplePDFActivity this$0;
                final /* synthetic */ String val$path;

                /* JADX WARN: Invalid debug info offset */
                public /* synthetic */ void lambda$normalFilr$1$SimplePDFActivity$1(final String path) {
                }

                /* JADX WARN: Invalid debug info offset */
                public /* synthetic */ void lambda$null$0$SimplePDFActivity$1(int position, int total) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // com.zhixueyun.commonlib.utils.Util.CheckFileCallBack
                public void noFile() {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // com.zhixueyun.commonlib.utils.Util.CheckFileCallBack
                public void normalFilr() {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // com.zhixueyun.commonlib.utils.Util.CheckFileCallBack
                public void onWrite() {
                }
            });
        }
    }

    public /* synthetic */ void lambda$initContent$0$SimplePDFActivity(View v) {
        this.popwindow = new SharePopupWindow(this, getWindow().getDecorView(), true);
    }

    public /* synthetic */ void lambda$initContent$1$SimplePDFActivity(View v) {
        backBusiness();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return false;
        }
        backBusiness();
        return false;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        SharePopupWindow sharePopupWindow = this.popwindow;
        if (sharePopupWindow != null) {
            sharePopupWindow.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SharePopupWindow sharePopupWindow = this.popwindow;
        if (sharePopupWindow != null) {
            sharePopupWindow.onNewIntent(intent);
        }
    }
}
