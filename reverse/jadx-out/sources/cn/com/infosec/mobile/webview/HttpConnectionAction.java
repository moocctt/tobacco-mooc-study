package cn.com.infosec.mobile.webview;

import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class HttpConnectionAction extends AbstractHttpAction {
    private final boolean ignoreHostNameVerifier;
    private final SSLSocketFactory sslSocketFactory;

    /* JADX WARN: Invalid debug info offset */
    public HttpConnectionAction(boolean z, SSLSocketFactory sSLSocketFactory) {
    }

    static /* synthetic */ boolean lambda$handleRequest$0(String str, SSLSession sSLSession) {
        return true;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0077
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.mobile.webview.AbstractHttpAction
    public cn.com.infosec.mobile.webview.WebResourceResponseWrapper handleRequest(java.lang.String r10, android.net.Uri r11, java.util.Map<java.lang.String, java.lang.String> r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.HttpConnectionAction.handleRequest(java.lang.String, android.net.Uri, java.util.Map):cn.com.infosec.mobile.webview.WebResourceResponseWrapper");
    }
}
