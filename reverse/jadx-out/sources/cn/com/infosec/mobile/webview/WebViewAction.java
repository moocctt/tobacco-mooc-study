package cn.com.infosec.mobile.webview;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class WebViewAction extends BaseWebViewAction {
    public WebView webView;

    /* JADX WARN: Invalid debug info offset */
    public WebViewAction(AbstractHttpAction abstractHttpAction, List<String> list, WebView webView, NetworkEngine networkEngine) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void commonInitWebViewSetting(WebView webView, NetworkEngine networkEngine) {
    }

    /* JADX WARN: Invalid debug info offset */
    private WebResourceResponse handleAssetsRequest(Context context, String str) throws IOException {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void lambda$onPageFinished$1(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void lambda$onPageStarted$0(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r7, java.lang.String r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            r6 = this;
            r0 = 0
            return r0
        L47:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.WebViewAction.shouldInterceptRequest(android.webkit.WebView, java.lang.String, java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    /* JADX WARN: Invalid debug info offset */
    public void handleWebViewXHR(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void handleWebViewXHRFormPost(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onPageFinished(WebView webView, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onPageStarted(WebView webView, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return null;
    }
}
