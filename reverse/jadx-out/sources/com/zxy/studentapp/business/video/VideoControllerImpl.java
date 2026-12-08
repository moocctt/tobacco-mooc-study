package com.zxy.studentapp.business.video;

import android.content.res.Configuration;
import com.cordova.utils.BasePlugin;
import com.zxy.video.ZXYVideoPlayer;
import com.zxy.video.impl.ToJsProgressListener;
import com.zxy.video.impl.VideoBusinessDbCb;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VideoControllerImpl implements ToJsProgressListener, VideoBusinessDbCb {
    private BasePlugin mbasePlugin;
    private ZXYVideoPlayer zxyVideoPlayer;

    static {
        C.i(33554555);
    }

    /* JADX WARN: Invalid debug info offset */
    public VideoControllerImpl(BasePlugin basePlugin) {
    }

    public void curTime(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void display(CordovaArgs args, CallbackContext callbackContext) {
    }

    public void duration(CordovaArgs args, CallbackContext callbackContext) {
    }

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void fullScreen();

    /* JADX WARN: Invalid debug info offset */
    public void hideUi(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$hideUi$1$VideoControllerImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$pause$5$VideoControllerImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$play$4$VideoControllerImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$release$3$VideoControllerImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$seekTo$6$VideoControllerImpl(final CordovaArgs args) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$showUi$2$VideoControllerImpl() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public /* synthetic */ void lambda$startup$0$VideoControllerImpl(org.apache.cordova.CordovaArgs r6) {
        /*
            r5 = this;
            return
        L50:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.video.VideoControllerImpl.lambda$startup$0$VideoControllerImpl(org.apache.cordova.CordovaArgs):void");
    }

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void onComplete();

    /* JADX WARN: Invalid debug info offset */
    public void onConfigurationChanged(Configuration newConfig) {
    }

    public native void onDestroy();

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void onPause();

    public native void onPausepa();

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void onPlay();

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void onPlaying();

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void onPrepare();

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.ToJsProgressListener
    public void onProgressCallback(long duration, long cur) {
    }

    public native void onResume();

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void onStart();

    /* JADX WARN: Invalid debug info offset */
    public void pause(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void play(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void release(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void seekTo(final CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void sendToJsMsg(int code, String data) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoBusinessDbCb
    public void setFistUse(boolean b, String userId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showUi(CordovaArgs args, CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void startup(CordovaArgs args, CallbackContext callbackContext) {
    }

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void videoBack();

    @Override // com.zxy.video.impl.ToJsProgressListener
    public native void videoChangeAudio();

    public void wifiTip(CordovaArgs args, CallbackContext callbackContext) {
    }
}
