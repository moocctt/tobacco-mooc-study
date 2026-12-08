package com.zxy.studentapp.business.web;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import com.zhixueyun.commonlib.StatusConstants;
import com.zxy.studentapp.R;
import com.zxy.studentapp.common.view.TitleView;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class WebViewActivity extends Activity {
    WebView commonWebview;
    private long exitTime;
    TitleView titleView;
    private String token;
    String url = "";
    String title = "";

    static {
        C.i(33554556);
    }

    @Override // android.app.Activity
    protected native void onDestroy();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        init();
    }

    private void init() {
        requestWindowFeature(1);
        setContentView(R.layout.common_webview_layout);
        this.titleView = (TitleView) findViewById(2131231778);
        this.commonWebview = (WebView) findViewById(R.id.common_webview);
        this.titleView.getMoreView().setVisibility(4);
        this.titleView.getBackView().setOnClickListener(new View.OnClickListener(this) { // from class: com.zxy.studentapp.business.web.-$$Lambda$WebViewActivity$X9v_yHFfNlKVxJK7-z2_eSV3COE
            public final /* synthetic */ WebViewActivity f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        try {
            Intent intent = getIntent();
            this.url = intent.getStringExtra("webUrl");
            this.title = intent.getStringExtra(StatusConstants.WEB_DISPLAY_TITLE);
            this.token = intent.getStringExtra("token");
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.commonWebview.setWebViewClient(new WebViewClient(this) { // from class: com.zxy.studentapp.business.web.WebViewActivity.1
            final /* synthetic */ WebViewActivity this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String s) {
                return false;
            }
        });
        this.commonWebview.addJavascriptInterface(new Object(this) { // from class: com.zxy.studentapp.business.web.WebViewActivity.2
            final /* synthetic */ WebViewActivity this$0;

            /* JADX WARN: Invalid debug info offset */
            @JavascriptInterface
            public String getToken() {
                return null;
            }
        }, "Token");
        this.titleView.getTitleTv().setText((TextUtils.isEmpty(this.title) || "null".equals(this.title)) ? "" : this.title);
        this.commonWebview.setWebChromeClient(new WebChromeClient());
        this.commonWebview.getSettings().setJavaScriptEnabled(true);
        this.commonWebview.getSettings().setDomStorageEnabled(true);
        this.commonWebview.loadUrl(this.url);
    }

    public /* synthetic */ void lambda$init$0$WebViewActivity(View v) {
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4 && this.commonWebview.canGoBack()) {
            this.commonWebview.goBack();
            return true;
        }
        if (keyCode == 4) {
            finish();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isJumpUrl(String url) {
        return url.contains("/study/subject/detail") || url.contains("/study/course/detail") || url.contains("/exam/exam-detail/") || url.contains("/study/task/") || url.contains("/exam/research-activity/") || url.contains("/activity/gensee/detail/") || url.contains("/exam/paper/");
    }
}
