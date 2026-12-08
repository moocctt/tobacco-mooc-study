package cn.com.infosec.mobile.webview;

import android.net.Uri;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class AbstractHttpAction {
    protected static String INFO_SEC_RANDOM = "infosecRandom";
    static final String TAG = "AbstractHttpAction";
    private List<String> authorities;
    boolean isFormPost;
    final List<JSONObject> responseDataList;
    private URL startPageUrl;

    private void checkContentTypeAfterRequest(String str) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    private void checkUrlBeforeRequest(Uri uri) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> filterRandomHeader(Map<String, String> map) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private LinkedList<String> getNonEmptyPathItems(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void handleWebViewRequest(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            return
        L25:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.AbstractHttpAction.handleWebViewRequest(java.lang.String, boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean containsApiAuthority(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected Map.Entry<String, String> getBodyAndUrl(Uri uri) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected String getFullUrl(String str) {
        return null;
    }

    public abstract WebResourceResponseWrapper handleRequest(String str, Uri uri, Map<String, String> map) throws Exception;

    /* JADX WARN: Invalid debug info offset */
    public WebResourceResponseWrapper handleRequestWrapper(String str, Uri uri, Map<String, String> map) throws Exception {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void handleWebViewXHR(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void handleWebViewXHRFormPost(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onPageStarted(URL url) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setAuthorities(List<String> list) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected String tryRemoveQuery(Uri uri, String str) {
        return null;
    }
}
