package com.zxy.studentapp.business.video;

import android.content.res.Configuration;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface VideoController {
    void curTime(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void display(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void duration(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void hideUi(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void initUi(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void onConfigurationChanged(Configuration newConfig);

    void onDestroy();

    void pause(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void play(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void release(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void seekTo(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void setCallbackContext(CallbackContext callbackContext);

    void showUi(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void startPlay(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void startup(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);

    void wifiTip(CordovaInterface cordovaInterface, CordovaArgs args, CallbackContext callbackContext);
}
