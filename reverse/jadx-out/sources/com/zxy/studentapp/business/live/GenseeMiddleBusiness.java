package com.zxy.studentapp.business.live;

import android.content.res.Configuration;
import com.cordova.utils.LivePlugin;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeBusinessInter;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeMessagerInter;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaWebView;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class GenseeMiddleBusiness implements LiveConInter {
    private LiveGenseeBusinessInter genseeBusinessController;
    private LiveGenseeMessagerInter liveMessager;
    private LivePlugin mBasePlugin;

    static {
        C.i(33554551);
    }

    /* JADX WARN: Invalid debug info offset */
    public GenseeMiddleBusiness(LivePlugin basePlugin) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void chatLive(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void getCollect(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void hideDoc(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void initialize(CordovaInterface cordova, CordovaWebView webView) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void leaveLive(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void onConfigurationChanged(Configuration newConfig) {
    }

    @Override // com.zxy.studentapp.business.live.LiveConInter
    public native void onDestroy();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void onPause(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void onResume(boolean multitasking) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void qaLive(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void startLive(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void toast(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.live.LiveConInter
    public void vod(CordovaArgs args, CallbackContext callbackContext) {
    }
}
