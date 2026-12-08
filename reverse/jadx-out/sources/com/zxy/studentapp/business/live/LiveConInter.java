package com.zxy.studentapp.business.live;

import android.content.res.Configuration;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaWebView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface LiveConInter {
    void chatLive(CordovaArgs args, CallbackContext callbackContext);

    void getCollect(CordovaArgs args, CallbackContext callbackContext);

    void hideDoc(CordovaArgs args, CallbackContext callbackContext);

    void initialize(final CordovaInterface cordova, CordovaWebView webView);

    void leaveLive(CordovaArgs args, CallbackContext callbackContext);

    void onConfigurationChanged(Configuration newConfig);

    void onDestroy();

    void onPause(boolean multitasking);

    void onResume(boolean multitasking);

    void qaLive(CordovaArgs args, CallbackContext callbackContext);

    void startLive(CordovaArgs args, CallbackContext callbackContext);

    void toast(CordovaArgs args, CallbackContext callbackContext);

    void vod(CordovaArgs args, CallbackContext callbackContext);
}
