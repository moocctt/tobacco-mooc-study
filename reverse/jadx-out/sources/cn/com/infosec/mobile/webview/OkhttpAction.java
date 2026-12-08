package cn.com.infosec.mobile.webview;

import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OkhttpAction extends AbstractHttpAction {
    private final OkHttpClient httpClient;
    private final NetworkEngine.WebViewWrapper webViewWrapper;

    /* JADX WARN: Invalid debug info offset */
    public OkhttpAction(OkHttpClient okHttpClient, NetworkEngine.WebViewWrapper webViewWrapper) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private okhttp3.RequestBody buildMultiPartRequestBody(java.lang.String r11, boolean r12) throws org.json.JSONException {
        /*
            r10 = this;
            r0 = 0
            return r0
        L70:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.OkhttpAction.buildMultiPartRequestBody(java.lang.String, boolean):okhttp3.RequestBody");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0040
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.util.Map.Entry<java.lang.String, okhttp3.RequestBody> getOkHttpUrlAndBody(android.net.Uri r9, boolean r10) {
        /*
            r8 = this;
            r0 = 0
            return r0
        L48:
        Lab:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.OkhttpAction.getOkHttpUrlAndBody(android.net.Uri, boolean):java.util.Map$Entry");
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean isMultipartBodyContentType(Map<String, String> map) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0094
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.mobile.webview.AbstractHttpAction
    public cn.com.infosec.mobile.webview.WebResourceResponseWrapper handleRequest(java.lang.String r12, android.net.Uri r13, java.util.Map<java.lang.String, java.lang.String> r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.OkhttpAction.handleRequest(java.lang.String, android.net.Uri, java.util.Map):cn.com.infosec.mobile.webview.WebResourceResponseWrapper");
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$handleRequest$0$OkhttpAction(Response response) {
    }
}
