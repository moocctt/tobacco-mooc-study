package com.zxy.studentapp;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import com.gensee.routine.UserInfo;
import com.tencent.smtt.sdk.WebSettings;
import com.zhixueyun.commonlib.utils.ApkDownloader;
import com.zhixueyun.commonlib.utils.BroadConstants;
import com.zhixueyun.commonlib.utils.BroadcastReciverManager;
import com.zhixueyun.commonlib.utils.PhoneUtils;
import com.zxy.studentapp.common.utils.DeviceSecurityChecker;
import org.apache.cordova.CordovaActivity;
import org.jeremyup.cordova.x5engine.X5WebView;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class MainActivity extends CordovaActivity {
    private boolean isQnPlayer;
    public OnConfigurationChangedListener mOnConfigurationChangedListener;

    public interface OnConfigurationChangedListener {
        void goBack();

        void onConfigurationChanged(Configuration newConfig);

        void onResume();

        void onStop();
    }

    static {
        C.i(33554545);
    }

    private native String getDeviceInfo();

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    public native void onDestroy();

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    protected native void onPause();

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    protected native void onResume();

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    protected native void onStop();

    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[PHI: r1
      0x0052: PHI (r1v6 org.jeremyup.cordova.x5engine.X5WebView) = (r1v5 org.jeremyup.cordova.x5engine.X5WebView), (r1v12 org.jeremyup.cordova.x5engine.X5WebView) binds: [B:21:0x0050, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        X5WebView x5WebView;
        super.onCreate(savedInstanceState);
        if (DeviceSecurityChecker.isRooted() || DeviceSecurityChecker.isEmulator(getApplicationContext())) {
            DeviceSecurityChecker.showDetectionDialog(this);
        }
        try {
            Bundle extras = getIntent().getExtras();
            if (extras != null && extras.getBoolean("cdvStartInBackground", false)) {
                moveTaskToBack(true);
            }
            loadUrl(this.launchUrl);
            x5WebView = (X5WebView) this.appView.getView();
            if (x5WebView != null) {
                x5WebView.getSettings().setSupportZoom(true);
                x5WebView.getSettings().setBuiltInZoomControls(true);
                x5WebView.getSettings().setDisplayZoomControls(false);
                x5WebView.getSettings().setUseWideViewPort(true);
                WebSettings settings = x5WebView.getSettings();
            }
        } catch (Exception e) {
            e.printStackTrace();
            loadUrl(this.launchUrl);
            x5WebView = (X5WebView) this.appView.getView();
            if (x5WebView != null) {
                x5WebView.getSettings().setSupportZoom(true);
                x5WebView.getSettings().setBuiltInZoomControls(true);
                x5WebView.getSettings().setDisplayZoomControls(false);
                x5WebView.getSettings().setUseWideViewPort(true);
                WebSettings settings2 = x5WebView.getSettings();
            }
        } finally {
            loadUrl(this.launchUrl);
            X5WebView x5WebView2 = (X5WebView) this.appView.getView();
            if (x5WebView2 != null) {
                x5WebView2.getSettings().setSupportZoom(true);
                x5WebView2.getSettings().setBuiltInZoomControls(true);
                x5WebView2.getSettings().setDisplayZoomControls(false);
                x5WebView2.getSettings().setUseWideViewPort(true);
                x5WebView2.getSettings().setLoadWithOverviewMode(true);
            }
            initController();
        }
    }

    protected void initSystemBarTint() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            window.clearFlags(UserInfo.Privilege.CAN_GLOBAL_MESSAGE);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(-16777216);
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(UserInfo.Privilege.CAN_GLOBAL_LOTTERY);
        }
    }

    private void initController() {
        BroadcastReciverManager.getInstance().register("com.js.callback", this, new BroadcastReciverManager.RecieverCallBack() { // from class: com.zxy.studentapp.-$$Lambda$MainActivity$RLlDv6Ylqrs3y_CABBtC2Bm2WyY
            @Override // com.zhixueyun.commonlib.utils.BroadcastReciverManager.RecieverCallBack
            public final void onReceive(Context context, Intent intent) {
                this.f$0.lambda$initController$0$MainActivity(context, intent);
            }
        });
        BroadcastReciverManager.getInstance().register(BroadConstants.QN_BROADCAST, this, new BroadcastReciverManager.RecieverCallBack() { // from class: com.zxy.studentapp.-$$Lambda$MainActivity$WrDc1deutRPIONzPJK2x_q79Tc8
            @Override // com.zhixueyun.commonlib.utils.BroadcastReciverManager.RecieverCallBack
            public final void onReceive(Context context, Intent intent) {
                this.f$0.lambda$initController$1$MainActivity(context, intent);
            }
        });
        PhoneUtils.getRootStatus(this);
        PhoneUtils.immersive(this);
    }

    public /* synthetic */ void lambda$initController$0$MainActivity(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("js_msg");
        String stringExtra2 = intent.getStringExtra("js_func");
        this.appView.loadUrl("javascript:window." + stringExtra2 + "(" + stringExtra + ")");
    }

    public /* synthetic */ void lambda$initController$1$MainActivity(Context context, Intent intent) {
        this.isQnPlayer = intent.getBooleanExtra(BroadConstants.QN_BROADCAST_MSG, false);
    }

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        OnConfigurationChangedListener onConfigurationChangedListener = this.mOnConfigurationChangedListener;
        if (onConfigurationChangedListener != null) {
            onConfigurationChangedListener.onConfigurationChanged(newConfig);
        }
    }

    public void setOnConfigurationChangedListener(OnConfigurationChangedListener onConfigurationChangedListener) {
        this.mOnConfigurationChangedListener = onConfigurationChangedListener;
    }

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (this.isQnPlayer) {
            PhoneUtils.keyVolumeOption(this, keyCode);
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // org.apache.cordova.CordovaActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (requestCode == 101) {
            ApkDownloader.getInstance().startSetup(this);
        }
    }
}
