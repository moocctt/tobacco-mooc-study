package com.zxy.studentapp.business.share;

import org.apache.cordova.PluginResult;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
interface ShareCallBack {
    void handleIsInstalled(PluginResult result, int code);

    void handleShare(PluginResult result, int code);
}
