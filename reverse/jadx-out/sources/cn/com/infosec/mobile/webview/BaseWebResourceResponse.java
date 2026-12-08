package cn.com.infosec.mobile.webview;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BaseWebResourceResponse {
    protected InputStream data;
    protected String encoding;
    protected String mimeType;
    protected Map<String, String> responseHeaders;
    protected int statusCode;
    protected String statusMessage;

    /* JADX WARN: Invalid debug info offset */
    public BaseWebResourceResponse(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) throws IOException {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000f
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static java.lang.String io2Str(java.io.InputStream r3) {
        /*
            r0 = 0
            return r0
        L1e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.BaseWebResourceResponse.io2Str(java.io.InputStream):java.lang.String");
    }

    /* JADX WARN: Invalid debug info offset */
    public String getEncoding(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getStatus() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected InputStream tryInjectHtmlWithJs(InputStream inputStream, String str, String str2) throws IOException {
        return null;
    }
}
