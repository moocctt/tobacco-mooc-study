package cn.com.infosec.mobile.android.net;

import com.alipay.sdk.util.h;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Permission;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
@Deprecated
public class InfosecHttpsURLConnection extends HttpURLConnection implements InfosecSSLOption {
    private InfosecHttpParam httpParam;
    private InfosecHttpRequest httpRequest;
    private ByteArrayInputStream inputStream;
    private ByteArrayOutputStream outputStream;
    private String responseBody;
    private String responseHeader;
    private static final Set<String> METHODS = new LinkedHashSet(Arrays.asList("GET", "POST"));
    private static final Pattern CRLF = Pattern.compile("\r\n");
    private static final Pattern SEMICOLON = Pattern.compile(h.b);
    private static final Pattern COLON_SPACE = Pattern.compile(": ");

    /* JADX WARN: Invalid debug info offset */
    InfosecHttpsURLConnection(URL url) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int getDefaultPort(String str) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public void connect() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.HttpURLConnection
    public void disconnect() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public String getTrustCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public void setClientCert(String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public void setClientCert(String str, String str2, String str3, String str4, String str5) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setEnableVerifyHostCallback(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIpHost(String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public void setTrustCert(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setVerifyHost(int i) {
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }
}
