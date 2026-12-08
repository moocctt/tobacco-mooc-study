package cn.com.infosec.mobile.webview;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.OkHttpClient;
import org.apache.hc.client5.http.classic.HttpClient;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NetworkEngine {
    private WebViewAction webViewAction;

    static class WebViewWrapper {
        WebView webView;

        /* JADX WARN: Invalid debug info offset */
        WebViewWrapper(WebView webView) {
        }

        /* JADX WARN: Invalid debug info offset */
        public WebView getWebView() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, List<String> list, WebViewNetWorker webViewNetWorker) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, List<String> list, SSLSocketFactory sSLSocketFactory, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, List<String> list, OkHttpClient okHttpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, List<String> list, HttpClient httpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, String[] strArr, WebViewNetWorker webViewNetWorker) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, String[] strArr, SSLSocketFactory sSLSocketFactory, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, String[] strArr, OkHttpClient okHttpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetworkEngine(WebView webView, String[] strArr, HttpClient httpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, List<String> list, WebViewNetWorker webViewNetWorker) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, List<String> list, SSLSocketFactory sSLSocketFactory, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, List<String> list, OkHttpClient okHttpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, List<String> list, HttpClient httpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, String[] strArr, WebViewNetWorker webViewNetWorker) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, String[] strArr, SSLSocketFactory sSLSocketFactory, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, String[] strArr, OkHttpClient okHttpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void configWebView(WebView webView, String[] strArr, HttpClient httpClient) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void initWebViewAction(AbstractHttpAction abstractHttpAction, List<String> list, WebView webView) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void initWebViewAction(AbstractHttpAction abstractHttpAction, String[] strArr, WebView webView) {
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
