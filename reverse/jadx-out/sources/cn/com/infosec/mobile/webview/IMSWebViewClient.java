package cn.com.infosec.mobile.webview;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSWebViewClient extends WebViewClient {
    private final NetworkEngine networkEngine;

    /* JADX WARN: Invalid debug info offset */
    public IMSWebViewClient(NetworkEngine networkEngine) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return null;
    }
}
