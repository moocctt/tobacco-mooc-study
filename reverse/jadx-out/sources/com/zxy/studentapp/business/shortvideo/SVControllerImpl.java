package com.zxy.studentapp.business.shortvideo;

import android.content.Intent;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface SVControllerImpl {
    void initRecorder(CordovaPlugin cordovaPlugin, CordovaInterface cordovaInterface, CordovaArgs cordovaArgs);

    void maskOption(CordovaPlugin cordovaPlugin, CordovaInterface cordovaInterface, CordovaArgs cordovaArgs);

    void onActivityResult(int requestCode, int resultCode, Intent intent);

    void setCallbackContext(CallbackContext callbackContext);
}
