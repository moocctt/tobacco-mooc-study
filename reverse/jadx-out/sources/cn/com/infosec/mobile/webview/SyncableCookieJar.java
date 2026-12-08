package cn.com.infosec.mobile.webview;

import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SyncableCookieJar implements CookieJar {
    private final CookieManager cookieManager;

    /* JADX WARN: Invalid debug info offset */
    public SyncableCookieJar(WebView webView) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl httpUrl) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
    }
}
