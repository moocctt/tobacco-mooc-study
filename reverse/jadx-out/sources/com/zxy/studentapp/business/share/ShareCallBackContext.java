package com.zxy.studentapp.business.share;

import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ShareCallBackContext extends CallbackContext {
    private ShareCallBack shareCallBack;
    private boolean shareCheckInstalled;
    private int sharecode;

    /* JADX WARN: Invalid debug info offset */
    public ShareCallBackContext(String callbackId, CordovaWebView webView, ShareCallBack callBack, int code, boolean checkInstalled) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // org.apache.cordova.CallbackContext
    public void sendPluginResult(PluginResult pluginResult) {
    }
}
