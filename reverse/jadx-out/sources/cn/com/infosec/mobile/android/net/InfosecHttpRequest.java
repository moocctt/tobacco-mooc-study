package cn.com.infosec.mobile.android.net;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class InfosecHttpRequest {
    private static final Map<String, String> ipHostMap = new HashMap();
    private String contentType;
    private String debugLog;
    private int enableVerifyHostCallback;
    private String errMsg;
    private int errNo;
    private byte[] header;
    private ProgressCallback progressCallback;
    protected int responseCode = -1;
    private long formHandle = 0;
    private long context = createContextNative();

    public interface ProgressCallback {
        void onProgress(long j, long j2, float f);
    }

    private static native int closeConnectNative(long j);

    private native long createContextNative();

    private static native void deleteContextNative(long j, InfosecHttpRequest infosecHttpRequest);

    private static native long formAddBufferNative(long j, String str, byte[] bArr, String str2, String str3);

    private static native long formAddFileNative(long j, String str, String str2, String str3);

    private static native long formFreeNative(long j);

    private static native String getGMSSLClientIPNative(long j);

    private native int initConnectNative(long j);

    private native int performDownloadNative(long j, InfosecHttpInfo infosecHttpInfo);

    private native byte[] performGetNative(long j, InfosecHttpInfo infosecHttpInfo);

    private native byte[] performPostNative(long j, long j2, InfosecHttpInfo infosecHttpInfo);

    private native int setConfigNative(long j, InfosecHttpParam infosecHttpParam);

    public void close() {
        long j = this.context;
        if (0 != j) {
            closeConnectNative(j);
            deleteContextNative(this.context, this);
            this.context = 0L;
        }
    }

    public boolean downloadFile(InfosecHttpParam infosecHttpParam) {
        setConfigNative(this.context, infosecHttpParam);
        initConnectNative(this.context);
        return performDownloadNative(this.context, null) == 0;
    }

    public void formAddBuffer(String str, byte[] bArr, String str2, String str3) {
        this.formHandle = formAddBufferNative(this.formHandle, str, bArr, str2, str3);
    }

    public void formAddFile(String str, String str2, String str3) {
        this.formHandle = formAddFileNative(this.formHandle, str, str2, str3);
    }

    public long formFree(long j) {
        return formFreeNative(j);
    }

    public String get(InfosecHttpParam infosecHttpParam) {
        setConfigNative(this.context, infosecHttpParam);
        initConnectNative(this.context);
        byte[] bArrPerformGetNative = performGetNative(this.context, null);
        if (bArrPerformGetNative == null || bArrPerformGetNative.length <= 0) {
            return null;
        }
        return new String(bArrPerformGetNative);
    }

    public String getClientIP() {
        return getGMSSLClientIPNative(this.context);
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getErrNo() {
        return this.errNo;
    }

    public String getHeader() {
        if (this.header == null) {
            return null;
        }
        return new String(this.header);
    }

    public String post(InfosecHttpParam infosecHttpParam) {
        setConfigNative(this.context, infosecHttpParam);
        initConnectNative(this.context);
        byte[] bArrPerformPostNative = performPostNative(this.context, 0L, null);
        if (bArrPerformPostNative == null || bArrPerformPostNative.length <= 0) {
            return null;
        }
        return new String(bArrPerformPostNative);
    }

    public String postForm(InfosecHttpParam infosecHttpParam) {
        setConfigNative(this.context, infosecHttpParam);
        initConnectNative(this.context);
        byte[] bArrPerformPostNative = performPostNative(this.context, this.formHandle, null);
        if (bArrPerformPostNative == null || bArrPerformPostNative.length <= 0) {
            return null;
        }
        return new String(bArrPerformPostNative);
    }

    public void progressCallback(long j, long j2, float f) {
        ProgressCallback progressCallback = this.progressCallback;
        if (progressCallback != null) {
            progressCallback.onProgress(j, j2, f);
        }
    }

    public void setEnableVerifyHostCallback(int i) {
        this.enableVerifyHostCallback = i;
    }

    public void setIpHost(String str, String str2) {
        ipHostMap.put(str, str2);
    }

    public void setProgressCallback(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }

    public String verifyhostCallback(String str) {
        return ipHostMap.get(str);
    }
}
