package cn.com.infosec.mobile.webview;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BaseWebViewAction {
    public static final String TAG = "BaseWebViewAction";
    public static final String ajaxHookJs = "infosec_ajaxhook.min.js";
    public static final String androidAssetScheme = "file:///android_asset/";
    public static final String androidSdkAssertAuthority = "android_sdk_asset";
    public static final String androidSdkAssertUrl;
    private static final String endJs;
    protected AbstractHttpAction abstractHttpAction;

    /* JADX WARN: Invalid debug info offset */
    public BaseWebViewAction(AbstractHttpAction abstractHttpAction, List<String> list) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static String concatAndroidAssetUrl(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected InputStream getAssetStream(Context context, String str) throws IOException {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected String getEndJs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected java.lang.String getStartJs(android.content.Context r5) throws java.io.IOException {
        /*
            r4 = this;
            r0 = 0
            return r0
        L28:
        L2f:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.webview.BaseWebViewAction.getStartJs(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean isAndroidSdkAssert(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean isNeedJsHook(String str, String str2) {
        return false;
    }

    static {
        String str = String.format("https://%s/%s", androidSdkAssertAuthority, ajaxHookJs);
        androidSdkAssertUrl = str;
        endJs = "if(!window.responseJS){var js = document.createElement( 'script' );js.src='" + str + "';document.body.appendChild(js)}";
    }
}
